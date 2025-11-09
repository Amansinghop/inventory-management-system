package net.engineeringdigest.journalApp.services;

import net.engineeringdigest.journalApp.entity.PurchaseDTO;
import net.engineeringdigest.journalApp.entity.PurchaseItemDTO;
import net.engineeringdigest.journalApp.entity.StockMovement;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Transactional
public class PurchaseServise {
    @Autowired
    StockMovementService stockMovementService;
    @Autowired
    ProductService productService;
    @Transactional
    public void processPurchase(PurchaseDTO dto){
        for(PurchaseItemDTO item:dto.getItems()){
            StockMovement sm = new StockMovement();
            sm.setProduct(productService.find(item.getProductId()).orElseThrow( ()-> new RuntimeException("Product not found!")));
            sm.setRemark(dto.getRemark());
            sm.setQuantity(item.getQuantity());
            sm.setType("PURCHASE");
            stockMovementService.save(sm);

        }

    }
}
