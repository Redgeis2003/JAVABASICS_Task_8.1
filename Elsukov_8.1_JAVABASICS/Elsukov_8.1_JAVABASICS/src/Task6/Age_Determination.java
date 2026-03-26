package Task6;

import java.util.Scanner;

public class Age_Determination {
    public static void main(String[] args) {
        // Сканер для ввода
        Scanner scanner = new Scanner(System.in);

        // Просит ввести возраст
        System.out.print("Enter your age: ");

        // Читает всю строку целиком - nextLine()
        int age = scanner.nextInt();

        // Задаётся Условие, если возраст равен или больше 18
        if (age >= 18) {
            // Если да больше 18, то выводит это сообщение
            System.out.println("Are you an adult");
        } else {
            // Если нет меньше 18, то выводит это сообщение
            System.out.println("Are you a minor");
        }

        // Закрывает сканер
        scanner.close();
    }
}
