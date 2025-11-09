package net.engineeringdigest.journalApp.entity;

import lombok.Data;

import javax.persistence.*;
import java.time.LocalDateTime;

@Data
@Entity
public class StockMovement {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String type;
    private String remark;
    private Integer quantity;
    @ManyToOne
    @JoinColumn(name = "product_id",nullable = false)
    private Product product;
    private LocalDateTime createAt;

    @PrePersist
    public void onCreate(){
        createAt=LocalDateTime.now();
    }

}
