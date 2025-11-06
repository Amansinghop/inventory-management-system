package net.engineeringdigest.journalApp.services;

import net.engineeringdigest.journalApp.entity.Inventory;
import net.engineeringdigest.journalApp.repository.InventoryRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class Inventoryservice {
    @Autowired
    InventoryRepository inventoryRepository;

    public void save(Inventory inventory){
        inventoryRepository.save(inventory);

    }
    public List<Inventory> findAll(){
        return inventoryRepository.findAll();
    }
    public Inventory findById(Long id){
        return inventoryRepository.findById(id).orElse(null);
    }
    public Optional<Inventory> findByProductId(Long id){
        return inventoryRepository.findByProductId(id);
    }
    public void deleteById(Long id){
        inventoryRepository.deleteById(id);

    }

}
