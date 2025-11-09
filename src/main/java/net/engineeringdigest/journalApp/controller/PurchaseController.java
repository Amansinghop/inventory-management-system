package net.engineeringdigest.journalApp.controller;

import net.engineeringdigest.journalApp.entity.PurchaseDTO;
import net.engineeringdigest.journalApp.services.PurchaseServise;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/purchase")
public class PurchaseController {

    @Autowired
    PurchaseServise purchaseServise;

    @PostMapping
    public Boolean  processPurchase(@RequestBody PurchaseDTO dto){
    purchaseServise.processPurchase(dto);
    return true;
    }
}
