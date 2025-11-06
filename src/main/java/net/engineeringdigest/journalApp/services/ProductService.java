package net.engineeringdigest.journalApp.services;

import net.engineeringdigest.journalApp.entity.Category;
import net.engineeringdigest.journalApp.entity.Inventory;
import net.engineeringdigest.journalApp.entity.Product;
import net.engineeringdigest.journalApp.repository.CategoryRepository;
import net.engineeringdigest.journalApp.repository.ProductRepository;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Optional;

@Component
public class ProductService{
    @Autowired
    ProductRepository productRepository;
    @Autowired
    Inventoryservice inventoryservice;
    public void saveAll(Product product){

        productRepository.save(product);
        Boolean exists =inventoryservice.findByProductId(product.getId()).isPresent();
        if(!exists){

            Inventory inventory = new Inventory() ;
            inventory.setProduct(product);
            inventory.setQuantity(0);
            inventoryservice.save(inventory);
        }
    }

    public List<Product> findAll(){
        return productRepository.findAll();
    }

    public Optional<Product> find(Long id){
        return productRepository.findById(id);
    }
    public void  deletebyid(Long id){
         productRepository.deleteById(id);

    }

}
