package net.engineeringdigest.journalApp.entity;

import lombok.Data;

@Data
public class PurchaseItemDTO {
    private Long productId;
    private Integer quantity;
}
