package com.dmu.supplychain.model;

import jakarta.persistence.*;
import lombok.*;
import java.time.LocalDateTime;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class GoodsReceipt {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    private String grNumber;
    private LocalDateTime deliveryDate;
    private Integer quantityReceived;
    private String conditionStatus; // GOOD, DAMAGED, PARTIAL
    
    @OneToOne
    private PurchaseOrder purchaseOrder;
}
