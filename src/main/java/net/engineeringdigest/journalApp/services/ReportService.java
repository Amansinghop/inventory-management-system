package net.engineeringdigest.journalApp.services;

import net.engineeringdigest.journalApp.entity.Inventory;
import net.engineeringdigest.journalApp.entity.StockMovement;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Service
public class ReportService {
    @Autowired
    Inventoryservice inventoryservice;
    @Autowired
    StockMovementService stockMovementService;

    public Map<String, Object> getInventorySummary() {
        List<Inventory> inventories = inventoryservice.findAll();

        int totalProducts = inventories.size();
        int totalQuantity = inventories.stream()
                .mapToInt(Inventory::getQuantity)
                .sum();


        List<Map<String, Object>> lowStockItems = inventories.stream()
                .filter(inv -> inv.getQuantity() < inv.getProduct().getReorderLevel())
                .map(inv -> {
                    Map<String, Object> item = new HashMap<>();
                    item.put("productName", inv.getProduct().getName());
                    item.put("quantity", inv.getQuantity());
                    item.put("reorderLevel", inv.getProduct().getReorderLevel());
                    return item;
                })
                .collect(Collectors.toList());  // ✅ terminal operation added

        Map<String, Object> result = new HashMap<>();
        result.put("totalProducts", totalProducts);
        result.put("totalQuantity", totalQuantity);
        result.put("lowStockItems", lowStockItems);

        return result;
    }

    public Map<String, Object> getStockMovementSummary() {
        List<StockMovement> movements = stockMovementService.getAll();

        long totalPurchases = movements.stream()
                .filter(m -> m.getType().equalsIgnoreCase("PURCHASE"))
                .count();

        long totalSales = movements.stream()
                .filter(m -> m.getType().equalsIgnoreCase("SALE"))
                .count();

        int totalPurchasedQty = movements.stream()
                .filter(m -> m.getType().equalsIgnoreCase("PURCHASE"))
                .mapToInt(StockMovement::getQuantity)
                .sum();

        int totalSoldQty = movements.stream()
                .filter(m -> m.getType().equalsIgnoreCase("SALE"))
                .mapToInt(StockMovement::getQuantity)
                .sum();

        // ✅ Java 8 compatible map creation
        Map<String, Object> summary = new HashMap<>();
        summary.put("totalPurchases", totalPurchases);
        summary.put("totalSales", totalSales);
        summary.put("totalPurchasedQty", totalPurchasedQty);
        summary.put("totalSoldQty", totalSoldQty);

        return summary;
    }


}
