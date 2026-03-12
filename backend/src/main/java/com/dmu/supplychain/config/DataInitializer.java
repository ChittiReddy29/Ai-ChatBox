package com.dmu.supplychain.config;

import com.dmu.supplychain.model.*;
import com.dmu.supplychain.repository.*;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Configuration;
import java.time.LocalDateTime;
import java.util.List;

@Configuration
public class DataInitializer implements CommandLineRunner {

        private final VendorRepository vendorRepository;
        private final PurchaseOrderRepository poRepository;

        public DataInitializer(VendorRepository vendorRepository, PurchaseOrderRepository poRepository) {
                this.vendorRepository = vendorRepository;
                this.poRepository = poRepository;
        }

        @Override
        public void run(String... args) {
                if (vendorRepository.count() == 0) {
                        Vendor v1 = new Vendor();
                        v1.setName("Global Logistics");
                        v1.setEmail("contact@global-log.com");
                        v1.setStatus("ACTIVE");
                        v1.setPerformanceScore(9.2);
                        v1.setAiSummary("Excellent reliability in overseas shipments.");

                        Vendor v2 = new Vendor();
                        v2.setName("Fast Parts UK");
                        v2.setEmail("sales@fastparts.co.uk");
                        v2.setStatus("ACTIVE");
                        v2.setPerformanceScore(8.5);
                        v2.setAiSummary("Fast turnaround but slightly inconsistent pricing.");

                        List<Vendor> vendors = List.of(v1, v2);
                        vendorRepository.saveAll(vendors);

                        PurchaseOrder po1 = new PurchaseOrder();
                        po1.setVendor(v1);
                        po1.setStatus("ISSUED");
                        po1.setSku("ITEM-001");
                        po1.setTotalAmount(1200.50);
                        po1.setOrderDate(LocalDateTime.now().minusDays(2));

                        PurchaseOrder po2 = new PurchaseOrder();
                        po2.setVendor(v2);
                        po2.setStatus("DRAFT");
                        po2.setSku("ITEM-005");
                        po2.setTotalAmount(450.00);
                        po2.setOrderDate(LocalDateTime.now());

                        List<PurchaseOrder> pos = List.of(po1, po2);
                        poRepository.saveAll(pos);
                }
        }
}
