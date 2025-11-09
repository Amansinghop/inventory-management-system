package net.engineeringdigest.journalApp.controller;

import net.engineeringdigest.journalApp.services.ReportService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;
import java.util.Objects;

@RestController
@RequestMapping("/reports")
public class ReportController {
    @Autowired
    ReportService reportService;
    @GetMapping
    public String healthCheck(){
        return "Ok Controller is working";
    }

    @GetMapping("inventory-summery")
    public Map<String, Object> getInventorySummery(){
        return reportService.getInventorySummary();
    }
    @GetMapping("/stockmovement-summary")
    public Map<String,Object> getStockMovementSummary(){
        return reportService.getStockMovementSummary();
    }
}
