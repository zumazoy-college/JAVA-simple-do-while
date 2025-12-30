import java.util.Scanner;


public class Sum_Product {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        int a;
        int result_1 = 0;
        int result_2 = 1;
        double i = 0;

        do {
            System.out.print("Введите целое число: ");
            a = scanner.nextInt();

            result_1 += a;
            result_2 *= a;

            i++;
        } while (a >= 0);

        double middle = result_1 / i;

        int c = (int) i;

        System.out.println();
        System.out.println("Сумма чисел: " + result_1);
        System.out.println("Произведение чисел: " + result_2);
        System.out.println("Количество чисел: " + c);
        System.out.println("Среднее арифметическое всех чисел: " + middle);
    }
}