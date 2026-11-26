package stack;

import java.util.Scanner;

public class StackApp {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        System.out.print("Введіть максимальний розмір стека: ");
        int size = scanner.nextInt();
        StackX theStack = new StackX(size);

        System.out.print("Скільки елементів ви хочете додати в стек? ");
        int pushCount = scanner.nextInt();

        for (int i = 0; i < pushCount; i++) {
            System.out.print("Введіть елемент " + (i + 1) + ": ");
            long val = scanner.nextLong();
            theStack.push(val);
        }

        System.out.print("Скільки елементів вивести з екрана (витягнути зі стека)? ");
        int popCount = scanner.nextInt();

        System.out.print("Витягнуті елементи: ");
        for (int i = 0; i < popCount && !theStack.isEmpty(); i++) {
            long value = theStack.pop();
            System.out.print(value + " ");
        }
        System.out.println("");
        
        scanner.close();
    }
}