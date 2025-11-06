package net.engineeringdigest.journalApp.entity;

import lombok.Data;

import javax.persistence.*;
import java.time.LocalDateTime;
@Data
@Entity
public class Inventory {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @OneToOne
    @JoinColumn(name = "product_id", nullable = false)
    private Product product;
    private Integer quantity=0;
    private LocalDateTime createdAT;
    private LocalDateTime updatedAT;

    @PrePersist
    public void onCreate(){
        createdAT=LocalDateTime.now();
    }
    @PreUpdate
    public void onUpdate(){
        updatedAT=LocalDateTime.now();
    }
}
