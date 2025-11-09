package net.engineeringdigest.journalApp.controller;

import net.engineeringdigest.journalApp.entity.SaleDTO;
import net.engineeringdigest.journalApp.services.SaleService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/sale")
public class SaleController {

    @Autowired
    SaleService saleService;
    @PostMapping
    public Boolean processSale(@RequestBody SaleDTO dto){
        saleService.processSale(dto);
        return true;
    }
}
