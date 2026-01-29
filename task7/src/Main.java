import java.util.Scanner;
import java.util.InputMismatchException;

public class Main {

    public static boolean isFactorial(int number) {
        if (number <= 0) {
            return false;
        }

        int i = 1;
        int factorial = 1;

        while (factorial <= number) {
            if (factorial == number) {
                return true;
            }

            i++;
            if (factorial > Integer.MAX_VALUE / i) {
                return false;
            }
            factorial *= i;
        }

        return false;
    }

    public static int solution(int[] array) {
        int sum = 0;

        for (int i = 0; i < array.length; i++) {
            if (isFactorial(array[i])) {
                sum += array[i];
            }
        }

        return sum;
    }

    public static int[] inputArray() {
        Scanner scanner = new Scanner(System.in);
        int size = 0;

        while (true) {
            System.out.print("Введите размер массива (положительное число): ");
            try {
                size = scanner.nextInt();
                if (size > 0) {
                    break;
                } else {
                    System.out.println("Размер должен быть положительным числом!");
                }
            } catch (InputMismatchException e) {
                System.out.println("Ошибка: нужно ввести целое число!");
                scanner.next(); // Очистка неверного ввода
            }
        }

        int[] array = new int[size];

        System.out.println("Введите элементы массива:");
        for (int i = 0; i < size; i++) {
            while (true) {
                System.out.print("Элемент [" + i + "]: ");
                try {
                    array[i] = scanner.nextInt();
                    break;
                } catch (InputMismatchException e) {
                    System.out.println("Ошибка: нужно ввести целое число!");
                    scanner.next(); // Очистка неверного ввода
                }
            }
        }

        return array;
    }

    public static void printArray(int[] array) {
        System.out.print("[");
        for (int i = 0; i < array.length; i++) {
            System.out.print(array[i]);
            if (i < array.length - 1) {
                System.out.print(", ");
            }
        }
        System.out.println("]");
    }

    // Функция для запуска тестов
    public static void runTests() {
        System.out.println("=== ТЕСТИРОВАНИЕ ===");

        // Тест 1: пустой массив
        int[] test1 = {};
        System.out.print("Тест 1 (пустой массив): ");
        printArray(test1);
        System.out.println("Результат: " + solution(test1));
        System.out.println();

        // Тест 2: массив с одним факториалом
        int[] test2 = {6};
        System.out.print("Тест 2 (один факториал): ");
        printArray(test2);
        System.out.println("Результат: " + solution(test2));
        System.out.println();

        // Тест 3: несколько факториалов
        int[] test3 = {1, 2, 6, 24, 120};
        System.out.print("Тест 3 (несколько факториалов): ");
        printArray(test3);
        System.out.println("Результат: " + solution(test3));
        System.out.println();

        // Тест 4: смешанные числа
        int[] test4 = {5, 6, 10, 24, 25};
        System.out.print("Тест 4 (смешанные числа): ");
        printArray(test4);
        System.out.println("Результат: " + solution(test4));
        System.out.println();

        // Тест 5: все числа не факториалы
        int[] test5 = {3, 4, 5, 7, 8};
        System.out.print("Тест 5 (нет факториалов): ");
        printArray(test5);
        System.out.println("Результат: " + solution(test5));
        System.out.println();

        // Тест 6: отрицательные числа
        int[] test6 = {-1, -6, 6, -120, 120};
        System.out.print("Тест 6 (с отрицательными): ");
        printArray(test6);
        System.out.println("Результат: " + solution(test6));
        System.out.println();

        // Тест 7: ноль
        int[] test7 = {0, 1, 2, 0, 6};
        System.out.print("Тест 7 (с нулями): ");
        printArray(test7);
        System.out.println("Результат: " + solution(test7));
        System.out.println();

        // Тест 8: большое число (факториал)
        int[] test8 = {720, 100, 5040};
        System.out.print("Тест 8 (большие числа): ");
        printArray(test8);
        System.out.println("Результат: " + solution(test8));
        System.out.println();

        // Тест 9: большое число (не факториал)
        int[] test9 = {1000000, 500, 1000};
        System.out.print("Тест 9 (большие не факториалы): ");
        printArray(test9);
        System.out.println("Результат: " + solution(test9));
        System.out.println();

        // Тест 10: граничные случаи
        int[] test10 = {1, 2, 479001600}; // 12!
        System.out.print("Тест 10 (граничные значения): ");
        printArray(test10);
        System.out.println("Результат: " + solution(test10));
        System.out.println();

        System.out.println("=== ТЕСТИРОВАНИЕ ЗАВЕРШЕНО ===\n");
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        runTests();

        System.out.println("Хотите ввести свой массив? (да/нет)");
        String answer = scanner.next();

        if (answer.equalsIgnoreCase("да")) {
            int[] userArray = inputArray();

            System.out.print("\nВаш массив: ");
            printArray(userArray);

            int result = solution(userArray);
            System.out.println("Сумма элементов, которые являются факториалами: " + result);

            System.out.print("Факториалы в массиве: ");
            for (int i = 0; i < userArray.length; i++) {
                if (isFactorial(userArray[i])) {
                    System.out.print(userArray[i] + " ");
                }
            }
            System.out.println();
        }

        System.out.println("Программа завершена.");
        scanner.close();
    }
}