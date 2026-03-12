package com.dmu.supplychain.service;

import com.dmu.supplychain.repository.InvoiceRepository;
import com.dmu.supplychain.repository.PurchaseOrderRepository;
import com.dmu.supplychain.repository.VendorRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;
import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.Mockito.when;
import java.util.Collections;

public class AIServiceTest {

    private AIService aiService;

    @Mock
    private VendorRepository vendorRepository;
    @Mock
    private PurchaseOrderRepository poRepository;
    @Mock
    private InvoiceRepository invoiceRepository;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
        aiService = new AIService(vendorRepository, poRepository, invoiceRepository);
    }

    @Test
    public void shouldReturnLocalFallbackWhenNoApiKey() {
        when(vendorRepository.findAll()).thenReturn(Collections.emptyList());
        when(poRepository.findAll()).thenReturn(Collections.emptyList());
        when(invoiceRepository.findAll()).thenReturn(Collections.emptyList());

        String response = aiService.getChatbotResponse("Hello");
        assertThat(response).contains("Procurement Copilot");
    }

    @Test
    public void shouldAnalyzeRiskCorrectely() {
        when(vendorRepository.findAll()).thenReturn(Collections.emptyList());
        var risk = aiService.getRiskAnalysis();
        assertThat(risk.get("riskLevel")).isEqualTo("LOW");
    }
}
