package stack;

public class StackX {
    private int maxSize; // Розмір масиву
    private long[] stackArray;
    private int top; // Вершина стека[cite: 14]

    public StackX(int s) { // Конструктор[cite: 14]
        maxSize = s; // Визначення розміру стека[cite: 14]
        stackArray = new long[maxSize]; // Створення масиву[cite: 14]
        top = -1; // Поки немає жодного елемента[cite: 14]
    }

    public void push(long j) { // Розміщення елемента на вершині стека[cite: 14]
        stackArray[++top] = j;
    }

    public long pop() { // Вилучення елемента з вершини стека[cite: 14]
        return stackArray[top--];
    }

    public long peek() { // Читання елемента з вершини стека[cite: 14]
        return stackArray[top];
    }

    public boolean isEmpty() { // True, якщо стек порожній[cite: 14]
        return (top == -1);
    }

    public boolean isFull() { // True, якщо стек повний[cite: 14]
        return (top == maxSize - 1);
    }
}