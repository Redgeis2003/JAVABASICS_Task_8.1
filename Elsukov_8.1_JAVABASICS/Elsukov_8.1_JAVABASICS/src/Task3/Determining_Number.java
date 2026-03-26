package Task3;

import java.util.Random;

public class Determining_Number {
    public static void main(String[] args) {
        // Создаёт пустой массива на 10 чисел
        int[] numbers = new int[10];

        // Создаём генератор случайных чисел
        Random random = new Random();

        // Просит ввести массив
        System.out.println("Enter an array of numbers:");

        // Заполняет массив случайными числами от 1 до 100 c помощью цикла
        for (int i = 0; i < numbers.length; i++) {
            // Дает число от 0 до 99, добавляем 1, чтобы было от 1 до 100
            numbers[i] = random.nextInt(100) + 1;
            // Выводим каждое число через пробел
            System.out.print(numbers[i] + " ");
        }

        // Переходит на новую строку после вывода числа
        System.out.println();

        // Ищет максимальное число
        int max = numbers[0];

        // Смотрит все числа через цикл
        for (int i = 1; i < numbers.length; i++) {
            // Задаёт условие если число больше максимального
            if (numbers[i] > max) {
                // Запоминает как максимальное число
                max = numbers[i];
            }
        }

        // Выводит результат
        System.out.println("Maximum number: " + max);
    }
}
