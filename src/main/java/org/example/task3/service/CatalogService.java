package org.example.task3.service;

import org.example.task3.product.Book;
import org.example.task3.product.Electronics;
import org.example.task3.product.Food;
import org.example.task3.product.Product;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class CatalogService {

    private final List<Product> products;

    public CatalogService(List<Product> products) {
        this.products = products;
    }

    public Map<String, List<Product>> getTopProducts() {
        return products.stream()
                .filter(product1 -> !product1.isExpired())
                .collect(Collectors.groupingBy(product -> product.getClass().getSimpleName()))
                .entrySet()
                .stream()
                .map(it -> {
                    List<Product> limitedValues = it.getValue().stream()
                            .sorted(Comparator.comparing(Product::getFinalPrice).reversed())
                            .limit(3)
                            .toList();
                    return Map.entry(it.getKey(), limitedValues);
                }).collect(Collectors.toMap(Map.Entry::getKey, Map.Entry::getValue));
    }

    public static void main(String[] args) {
        CatalogService catalogService = new CatalogService(
                List.of(
                        new Book(1, BigDecimal.valueOf(100), "Ааааа"),
                        new Book(1, BigDecimal.valueOf(345), "Иииии"),
                        new Book(1, BigDecimal.valueOf(1345), "ВВвввв"),
                        new Book(1, BigDecimal.valueOf(13), "Вввввввццц"),
                        new Book(1, BigDecimal.valueOf(8), "Увуцйц"),
                        new Electronics(1, BigDecimal.valueOf(4538), "Увуцйц"),
                        new Electronics(1, BigDecimal.valueOf(4538), "Увуцйц"),
                        new Electronics(1, BigDecimal.valueOf(4538), "Увуцйц"),
                        new Food(1, LocalDate.EPOCH, BigDecimal.valueOf(43), "огурец"),
                        new Food(1, LocalDate.MAX, BigDecimal.valueOf(43), "огурец2")
                )
        );

        Map<String, List<Product>> topProducts = catalogService.getTopProducts();
        System.out.println(topProducts);
    }
}
