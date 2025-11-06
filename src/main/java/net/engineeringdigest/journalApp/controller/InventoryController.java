package net.engineeringdigest.journalApp.controller;

import net.engineeringdigest.journalApp.entity.Inventory;
import net.engineeringdigest.journalApp.services.Inventoryservice;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/inventory")
public class InventoryController {
    @Autowired
    Inventoryservice inventoryservice;

    @GetMapping
    public List<Inventory> getAll(){
        return inventoryservice.findAll();

    }
    @GetMapping("id/{id}")
    public Inventory getById(@PathVariable Long id){
        return inventoryservice.findById(id);
    }
    @GetMapping("productid/{id}")
    public Optional<Inventory> getByProductId(@PathVariable Long id){
        return inventoryservice.findByProductId(id);
    }
    @PostMapping
    public Boolean creatInventory(@RequestBody Inventory inventory){
        inventoryservice.save(inventory);
        return true;
    }
    @PutMapping("id/{id}")
    public Inventory updateInventory(@PathVariable Long id,@RequestBody Inventory newInventory){
        Inventory oldInventory = inventoryservice.findById(id);
        if(oldInventory != null){
            oldInventory.setQuantity(newInventory.getQuantity()!=null? newInventory.getQuantity() : oldInventory.getQuantity());
            inventoryservice.save(oldInventory);
        }
        return oldInventory;
    }

    @DeleteMapping("id/{id}")
    public Boolean delete(@PathVariable Long id){
        inventoryservice.deleteById(id);
        return true;
    }


}
