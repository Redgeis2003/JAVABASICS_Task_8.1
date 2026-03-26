package Task1;

import java.util.Scanner;

public class Calculating_Circle {
    public static void main(String[] args) {
        // Сканер для ввода
        Scanner scanner = new Scanner(System.in);

        // Прошу ввести радиус
        System.out.print("Enter the radius of the circle: ");

        // Сохраняет радиус в переменной типа double (дробное число)
        double radius = scanner.nextDouble();

        // Формула площади круга: число Math.PI * радиус в квадрате
        double area = Math.PI * radius * radius;

        // Выводит результат
        System.out.println("The area of a circle with a radius " + radius + " = " + area);

        // Закрывает сканер
        scanner.close();
    }
}
