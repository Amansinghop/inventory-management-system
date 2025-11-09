package net.engineeringdigest.journalApp.controller;

import net.engineeringdigest.journalApp.entity.StockMovement;
import net.engineeringdigest.journalApp.services.StockMovementService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("stockmovement")
public class StockMovementController {
    @Autowired
    StockMovementService stockMovementService;
    @GetMapping
    public List<StockMovement> getAll(){
        return stockMovementService.getAll();
    }
    @GetMapping("productid/{id}")
    public List<StockMovement> getByProductId(@PathVariable Long id){
        return stockMovementService.getByProductId(id);
    }
    @PostMapping
    public Boolean save(@RequestBody StockMovement stockMovement){
        stockMovementService.save(stockMovement);
        return true;
    }

}
