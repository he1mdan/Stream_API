package app;

import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.stream.Collectors;

public class Main {

    public static void main(String[] args) {
        List<Product> products = Arrays.asList(
                new Product("Laptop Pro", "Electronics", 1200.0),
                new Product("Coffee Maker XL", "Appliances", 80.0),
                new Product("Headphones ANC", "Electronics", 150.0),
                new Product("Blender Smart", "Appliances", 50.0),
                new Product("Fantasy Book", "Books", 25.0),
                new Product("Sci-Fi Novel", "Books", 35.0),
                new Product("Gaming PC", "Electronics", 2500.0)
        );

        Map<String, Double> averagePricesByCategory = products.stream()
                .collect(
                        Collectors.groupingBy(
                                Product::getCategory,
                                Collectors.averagingDouble(Product::getPrice)
                        )
                );

        System.out.println("Середня ціна продуктів у кожній категорії:");
        averagePricesByCategory.forEach((category, avgPrice) ->
                System.out.printf("   - %-15s: %.2f%n", category, avgPrice)
        );
        System.out.println("\n");


        Optional<Map.Entry<String, Double>> highestPriceCategory = averagePricesByCategory.entrySet().stream()
                .max(Map.Entry.comparingByValue());

        if (highestPriceCategory.isPresent()) {
            Map.Entry<String, Double> entry = highestPriceCategory.get();
            System.out.printf("Категорія з найвищою середньою ціною: %s (%.2f)%n",
                    entry.getKey(), entry.getValue());
        } else {
            System.out.println("Помилка: Не вдалося знайти категорію (список порожній).");
        }
    }
}