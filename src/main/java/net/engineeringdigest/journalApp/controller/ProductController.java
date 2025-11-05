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

/*
    @PutMapping("id/{id}")
    public Product update(@PathVariable String id,@RequestBody Product newproduct){
        Product oldProduct =productService.find(id).orElse(null);
        if(oldProduct!=null){
        oldProduct.setTitle(newproduct.getTitle()!=null && !newproduct.getTitle().equals("")? newproduct.getTitle() : oldProduct.getTitle());
        oldProduct.setDiscription(newproduct.getDiscription()!=null&& !newproduct.getDiscription().equals("")? newproduct.getDiscription() : oldProduct.getDiscription());
        productService.save(oldProduct);
        }
        return oldProduct;
    }

 */
@DeleteMapping("id/{id}")
public Boolean deleteById(@PathVariable Long id){
    productService.deletebyid(id);
    return true;
}

}
