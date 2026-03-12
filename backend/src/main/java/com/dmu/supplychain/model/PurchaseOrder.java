package com.dmu.supplychain.model;

import jakarta.persistence.*;
import lombok.*;
import java.time.LocalDateTime;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Table(name = "purchase_order", indexes = {
    @Index(name = "idx_po_status", columnList = "status"),
    @Index(name = "idx_po_sku", columnList = "sku")
})
public class PurchaseOrder {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;
	private String status; // DRAFT, ISSUED, COMPLETED, CANCELLED
	private Double totalAmount;
	private String sku;
	private LocalDateTime orderDate;

	@ManyToOne
	private Vendor vendor;

	@OneToOne(mappedBy = "purchaseOrder", cascade = CascadeType.ALL)
	private Invoice invoice;

}
