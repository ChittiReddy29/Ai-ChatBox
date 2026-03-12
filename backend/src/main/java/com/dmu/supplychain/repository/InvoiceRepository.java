package com.dmu.supplychain.repository;

import com.dmu.supplychain.model.*;
import org.springframework.data.jpa.repository.JpaRepository;

public interface InvoiceRepository extends JpaRepository<Invoice, Long> {}
