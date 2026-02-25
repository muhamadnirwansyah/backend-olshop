package com.app.api_olshop.controller;

import com.app.api_olshop.dto.SellRequest;
import com.app.api_olshop.entity.Variant;
import com.app.api_olshop.service.VariantService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequiredArgsConstructor
public class VariantController {

    private final VariantService variantService;

    @PostMapping("/api/items/{itemId}/variants")
    public Variant createVariant(@PathVariable Long itemId,
                                 @RequestBody Variant variant) {
        return variantService.createVariant(itemId, variant);
    }

    @GetMapping("/api/variants/{id}")
    public Variant getVariant(@PathVariable Long id) {
        return variantService.getVariant(id);
    }

    @PutMapping("/api/variants/{id}")
    public Variant updateVariant(@PathVariable Long id,
                                 @RequestBody Variant variant) {
        return variantService.updateVariant(id, variant);
    }

    @DeleteMapping("/api/variants/{id}")
    public void deleteVariant(@PathVariable Long id) {
        variantService.deleteVariant(id);
    }

    @PostMapping("/api/variants/{id}/sell")
    public String sellVariant(@PathVariable Long id,
                              @RequestBody SellRequest request) {
        variantService.sellVariant(id, request.getQuantity());
        return "Item sold successfully";
    }
}
