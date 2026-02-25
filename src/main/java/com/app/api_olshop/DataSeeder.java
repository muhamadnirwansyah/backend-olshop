package com.app.api_olshop;

import com.app.api_olshop.entity.Item;
import com.app.api_olshop.entity.Variant;
import com.app.api_olshop.repository.ItemRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;

@Slf4j
@Component
@RequiredArgsConstructor
public class DataSeeder implements CommandLineRunner {

    private final ItemRepository itemRepository;

    @Override
    public void run(String... args) throws Exception {
        // ===== ITEM 1 =====
        Item tshirt = new Item();
        tshirt.setName("T-Shirt");
        tshirt.setDescription("Premium cotton t-shirt");

        Variant tshirtRedM = new Variant();
        tshirtRedM.setSku("TS-RED-M");
        tshirtRedM.setColor("Red");
        tshirtRedM.setSize("M");
        tshirtRedM.setPrice(BigDecimal.valueOf(1000000));
        tshirtRedM.setStock(10);
        tshirtRedM.setItem(tshirt);

        Variant tshirtBlueL = new Variant();
        tshirtBlueL.setSku("TS-BLUE-L");
        tshirtBlueL.setColor("Blue");
        tshirtBlueL.setSize("L");
        tshirtBlueL.setPrice(BigDecimal.valueOf(1100000));
        tshirtBlueL.setStock(5);
        tshirtBlueL.setItem(tshirt);

        tshirt.getVariants().add(tshirtRedM);
        tshirt.getVariants().add(tshirtBlueL);

        // ===== ITEM 2 =====
        Item shoes = new Item();
        shoes.setName("Running Shoes");
        shoes.setDescription("Lightweight running shoes");

        Variant shoes42 = new Variant();
        shoes42.setSku("SH-BLK-42");
        shoes42.setColor("Black");
        shoes42.setSize("42");
        shoes42.setPrice(BigDecimal.valueOf(3500000));
        shoes42.setStock(7);
        shoes42.setItem(shoes);
        shoes.getVariants().add(shoes42);
        itemRepository.save(tshirt);
        itemRepository.save(shoes);
        log.info("Data seeder loaded !");
    }
}
