package org.example;

import org.example.*;


public class Main {
    public static void main(String[] args) {
        System.out.println("=== Geometry Library Demo ===\n");

        // Создаем фигуры
        Circle circle = new Circle(5.0);
        Rectangle rectangle = new Rectangle(4.0, 6.0);
        Triangle triangle = new Triangle(3.0, 4.0, 5.0);

        Shape[] shapes = {circle, rectangle, triangle};

        // Демонстрация UnitConverter
        System.out.println("=== ПРЕОБРАЗОВАНИЕ ЕДИНИЦ ИЗМЕРЕНИЯ ===");
        System.out.printf("Площадь круга: %.2f м² = %.2f ft²\n",
                circle.calculateArea(),
                UnitConverter.convertArea(circle, "feet"));

    }
}