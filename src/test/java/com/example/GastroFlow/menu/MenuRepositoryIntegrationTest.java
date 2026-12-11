package com.example.GastroFlow.menu;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.transaction.annotation.Transactional;
import java.math.BigDecimal;
import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;

@SpringBootTest
@Transactional // Setzt die Testdaten nach dem Test sauber zurück
class MenuRepositoryIntegrationTest {

    @Autowired
    private MenuCategoryRepository categoryRepository;

    @Autowired
    private MenuItemRepository itemRepository;

    @Test
    void shouldSaveAndReadMenuItem() {
        MenuCategory burgers = categoryRepository.save(new MenuCategory("Burger"));
        itemRepository.save(new MenuItem("Cheeseburger", "Mit Cheddar", new BigDecimal("12.50"), burgers));

        List<MenuItem> items = itemRepository.findAll();

        assertThat(items).hasSize(1);
        assertThat(items.get(0).getName()).isEqualTo("Cheeseburger");
        assertThat(items.get(0).getCategory().getName()).isEqualTo("Burger");
    }
}