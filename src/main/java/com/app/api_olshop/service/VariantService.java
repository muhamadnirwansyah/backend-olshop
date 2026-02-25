package com.app.api_olshop.service;

import com.app.api_olshop.entity.Item;
import com.app.api_olshop.entity.Variant;
import com.app.api_olshop.repository.ItemRepository;
import com.app.api_olshop.repository.VariantRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class VariantService {

    private final VariantRepository variantRepository;
    private final ItemRepository itemRepository;

    public Variant createVariant(Long itemId, Variant variant) {
        Item item = itemRepository.findById(itemId)
                .orElseThrow(() -> new RuntimeException("Item not found"));

        variant.setItem(item);
        return variantRepository.save(variant);
    }

    public Variant getVariant(Long id) {
        return variantRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Variant not found"));
    }

    public Variant updateVariant(Long id, Variant updated) {
        Variant variant = getVariant(id);
        variant.setSku(updated.getSku());
        variant.setSize(updated.getSize());
        variant.setColor(updated.getColor());
        variant.setPrice(updated.getPrice());
        variant.setStock(updated.getStock());
        return variantRepository.save(variant);
    }

    public void deleteVariant(Long id) {
        variantRepository.deleteById(id);
    }

    @Transactional
    public void sellVariant(Long variantId, int quantity) {

        Variant variant = variantRepository.findById(variantId)
                .orElseThrow(() -> new RuntimeException("Variant not found"));

        if (variant.getStock() < quantity) {
            throw new RuntimeException("Insufficient stock");
        }
        variant.setStock(variant.getStock() - quantity);
    }
}
