package Task4;

import java.util.Arrays;
import java.util.Random;

public class Sorting_Array {
    public static void main(String[] args) {
        // Создаёт таблицу по 5 числам (строки) на 5 чисел (столбцы), то есть двухмерный массив
        int[][] array = new int[5][5];

        // Генерирует случайные числа
        Random random = new Random();
        System.out.println("The given array of numbers:");

        // Цикл заполняет числа по строкам
        for (int i = 0; i < 5; i++) {
            // Цикл заполняет числа по столбцам
            for (int j = 0; j < 5; j++) {
                // Заполняется случайным числом от 1 до 100
                array[i][j] = random.nextInt(100) + 1;
                // Выводит числа
                System.out.print(array[i][j] + "\t");
            }
            // После каждой строки переходит на другую строку
            System.out.println();
        }

        //  Сортирует каждую строку - Arrays.sort()
        for (int i = 0; i < 5; i++) {
            Arrays.sort(array[i]); // Сортирую i-ю строку
        }

        // Выводит отсортированную таблицу
        System.out.println("\nSorted array:");
        for (int i = 0; i < 5; i++) {
            for (int j = 0; j < 5; j++) {
                System.out.print(array[i][j] + "\t");
            }
            System.out.println();
        }

        // Выводит элементы по диагонали
        System.out.println("\nDiagonal elements:");
        for (int i = 0; i < 5; i++) {
            // Элемент, где номер строки и столбца совпадают
            System.out.println("In the array " + i + " the element with the index " + i + ": " + array[i][i]);
        }
    }
}
