package net.engineeringdigest.journalApp.controller;

import net.engineeringdigest.journalApp.entity.Product;
import net.engineeringdigest.journalApp.services.ProductService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.List;

@RestController

@RequestMapping("/products")
public class ProductController {
    @Autowired
    ProductService productService;

    @GetMapping
    public List<Product> getAll(){
        return productService.findAll();
    }
    @PostMapping
    public ResponseEntity<Product> createProduct(@RequestBody Product product) {
        productService.saveAll(product);
        return ResponseEntity.ok(product);
    }
    @GetMapping("id/{id}")
    public Product getById(@PathVariable Long id){
        return productService.find(id).orElse(null);
    }


    @PutMapping("id/{id}")
    public Product update(@PathVariable Long id,@RequestBody Product newentry){
        Product oldentry =productService.find(id).orElse(null);
        if(oldentry!=null){
            oldentry.setName(newentry.getName()!=null&&!newentry.getName().equals("")? newentry.getName() : oldentry.getName());
            oldentry.setDescription(newentry.getDescription()!=null&&!newentry.getDescription().equals("")? newentry.getDescription() : oldentry.getDescription());
            oldentry.setUnitPrice(newentry.getUnitPrice()!=null?newentry.getUnitPrice():oldentry.getUnitPrice());
            oldentry.setCostPrice(newentry.getCostPrice()!=null?newentry.getCostPrice():oldentry.getCostPrice());
            oldentry.setSku(newentry.getSku()!=null&&!newentry.getSku().equals("")? newentry.getSku() : oldentry.getSku());
            oldentry.setReorderLevel(newentry.getReorderLevel()!=null? newentry.getReorderLevel() : oldentry.getReorderLevel() );
            productService.saveAll(oldentry);
        }
        return oldentry;
    }


@DeleteMapping("id/{id}")
public Boolean deleteById(@PathVariable Long id){
    productService.deletebyid(id);
    return true;
}

}
