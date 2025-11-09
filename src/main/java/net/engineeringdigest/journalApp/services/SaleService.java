package net.engineeringdigest.journalApp.services;

import net.engineeringdigest.journalApp.entity.SaleDTO;
import net.engineeringdigest.journalApp.entity.SaleItemDTO;
import net.engineeringdigest.journalApp.entity.StockMovement;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Transactional
public class SaleService {
    @Autowired
    StockMovementService stockMovementService;
    @Autowired
    ProductService productService;

    @Transactional
    public void processSale(SaleDTO dto){
        for(SaleItemDTO item: dto.getItems()){
            StockMovement sm= new StockMovement();
            sm.setProduct(productService.find(item.getProductId()).orElseThrow(() -> new RuntimeException("Product not found!")));
            sm.setType("SALE");
            sm.setRemark(dto.getRemark());
            sm.setQuantity(item.getQuantity());
            stockMovementService.save(sm);
        }
    }

}
