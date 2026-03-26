package Task5;

import java.util.Scanner;

public class Removing_Spaces {
    public static void main(String[] args) {
        // Сканер для ввода
        Scanner scanner = new Scanner(System.in);

        // Просит ввести строку
        System.out.print("Enter a string with spaces: ");

        // Читает всю строку целиком - nextLine()
        String input = scanner.nextLine();

        // Удалить все пробелы с помощью replace
        String withoutSpaces = input.replace(" ", "");

        // Выводит строку без пробелов
        System.out.println("A line without spaces: " + withoutSpaces);

        // Закрывает сканер
        scanner.close();
    }
}
