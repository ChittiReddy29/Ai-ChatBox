package com.dmu.supplychain.repository;

import com.dmu.supplychain.model.*;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PurchaseOrderRepository extends JpaRepository<PurchaseOrder, Long> {}
