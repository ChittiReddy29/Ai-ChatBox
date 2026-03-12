package com.dmu.supplychain.repository;

import com.dmu.supplychain.model.Vendor;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;
import static org.assertj.core.api.Assertions.assertThat;

@DataJpaTest
public class VendorRepositoryTest {

    @Autowired
    private VendorRepository vendorRepository;

    @Test
    public void shouldSaveAndFindVendor() {
        Vendor vendor = Vendor.builder()
                .name("Test Supplier")
                .email("test@supplier.com")
                .status("ACTIVE")
                .performanceScore(9.5)
                .build();

        Vendor saved = vendorRepository.save(vendor);
        
        assertThat(saved.getId()).isNotNull();
        assertThat(vendorRepository.findById(saved.getId())).isPresent();
    }
}
