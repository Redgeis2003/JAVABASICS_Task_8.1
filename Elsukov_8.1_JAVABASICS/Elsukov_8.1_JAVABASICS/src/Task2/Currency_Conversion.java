package Task2;

import java.util.Scanner;

public class Currency_Conversion {
    public static void main(String[] args) {
        // Задаю переменную double (дробная)
        double exchangeRate = 0.85;

        // Сканер для ввода
        Scanner scanner = new Scanner(System.in);

        // Вводит сумму в долларах
        System.out.print("Enter the amount in dollars: ");
        double dollars = scanner.nextDouble();

        // Конвертирует умножая доллары на курс
        double euros = dollars * exchangeRate;

        // Выводит результат
        System.out.println(dollars + " dollars = " + euros + " euro");

        // Закрывает сканер
        scanner.close();
    }
}
