// виконала студентка групи ІП-31 Гудз Софія
// С11 - Визначити клас спортивний інвентар, який складається як мінімум з 5-и полів.

import java.util.Arrays;
import java.util.Comparator;

public class classes {

    public static void main(String[] args) {
        try {
            // Створюємо масив об'єктів класу SportEquipment
            SportEquipment[] inventory = new SportEquipment[5];

            // Всі дані латиницею
            inventory[0] = new SportEquipment("Soccer Ball", "Nike", "Black/White", 450, 2021);
            inventory[1] = new SportEquipment("Tennis Racket", "Wilson", "Blue", 1200, 2019);
            inventory[2] = new SportEquipment("Basketball", "Spalding", "Orange", 800, 2020);
            inventory[3] = new SportEquipment("Swim Goggles", "Speedo", "Transparent", 300, 2022);
            inventory[4] = new SportEquipment("Yoga Mat", "Adidas", "Purple", 700, 2021);

            System.out.println("Initial inventory:");
            printArray(inventory);

            // Сортування масиву:
            // За ціною за зростанням 
            // За роком випуску за спаданням 
            Arrays.sort(inventory, Comparator
                    .comparingInt(SportEquipment::getPrice) // за зростанням ціни
                    .thenComparing(Comparator.comparingInt(SportEquipment::getYear).reversed())); // за спаданням року

            System.out.println("\nSorted inventory (Price ↑, Year ↓):");
            printArray(inventory);

            // Пошук об'єкта в масиві
            SportEquipment searchItem = new SportEquipment("Basketball", "Spalding", "Orange", 800, 2020);

            int index = Arrays.asList(inventory).indexOf(searchItem);
            if (index != -1) {
                System.out.println("\nFound object at index: " + index);
                System.out.println(inventory[index]);
            } else {
                System.out.println("\nObject not found in array.");
            }

        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    /**
     * Допоміжний метод для виводу масиву на екран.
     *
     * @param array масив об'єктів SportEquipment
     */
    private static void printArray(SportEquipment[] array) {
        for (SportEquipment item : array) {
            System.out.println(item);
        }
    }
}

/**
 * Клас, що описує спортивний інвентар.
 * Містить 5 полів: назва, бренд, колір, ціна, рік випуску.
 */
class SportEquipment {
    private String name;    // Назва спортивного інвентарю
    private String brand;   // Бренд
    private String color;   // Колір
    private int price;      // Ціна 
    private int year;       // Рік випуску

    /**
     * Конструктор класу SportEquipment
     *
     * @param name  назва
     * @param brand бренд
     * @param color колір
     * @param price ціна
     * @param year  рік випуску
     */
    public SportEquipment(String name, String brand, String color, int price, int year) {
        this.name = name;
        this.brand = brand;
        this.color = color;
        this.price = price;
        this.year = year;
    }

    // Геттери для сортування та порівняння
    public int getPrice() {
        return price;
    }

    public int getYear() {
        return year;
    }

    // Перевизначаємо метод equals для пошуку об'єкта
    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;

        SportEquipment other = (SportEquipment) obj;

        return price == other.price &&
                year == other.year &&
                name.equals(other.name) &&
                brand.equals(other.brand) &&
                color.equals(other.color);
    }

    // Перевизначаємо toString для зручного виводу
    @Override
    public String toString() {
        return String.format("%s | Brand: %s | Color: %s | Price: %d | Year: %d",
                name, brand, color, price, year);
    }
}
