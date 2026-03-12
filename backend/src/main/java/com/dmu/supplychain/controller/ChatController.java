package com.dmu.supplychain.controller;

import com.dmu.supplychain.service.AIService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import java.util.Map;

@RestController
@RequestMapping("/api/ai")
@RequiredArgsConstructor
@CrossOrigin(origins = "*")
public class ChatController {

    private final AIService aiService;

    @PostMapping("/query")
    public Map<String, String> querySupplyChain(@RequestBody Map<String, String> request) {
        String query = request.get("query");
        String response = aiService.getChatbotResponse(query);
        return Map.of("response", response);
    }

    @PostMapping("/extract")
    public Map<String, String> extractInvoice(@RequestBody Map<String, String> request) {
        String fileName = request.get("fileName");
        return aiService.extractInvoiceData(fileName);
    }
}
