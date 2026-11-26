package queue;

public class Queue {
    private int maxSize;
    private long[] queArray;
    private int front;
    private int rear;
    private int nItems;

    public Queue(int s) { // Конструктор[cite: 10]
        maxSize = s;
        queArray = new long[maxSize];
        front = 0;
        rear = -1;
        nItems = 0;
    }

    public void insert(long j) { // Вставка елемента в кінець черги[cite: 10]
        if (rear == maxSize - 1) { // Циклічний перенос
            rear = -1;
        }
        queArray[++rear] = j;
        nItems++;
    }

    public long remove() { // Витягування елемента з початку черги[cite: 10]
        long temp = queArray[front++];
        if (front == maxSize) {
            front = 0;
        }
        nItems--;
        return temp;
    }

    public long peekFront() { // Читання елемента на початку черги[cite: 10]
        return queArray[front];
    }

    public boolean isEmpty() { // true, якщо черга порожня[cite: 10]
        return (nItems == 0);
    }

    public boolean isFull() { // true, якщо черга заповнена[cite: 10]
        return (nItems == maxSize);
    }

    public int size() { // Кількість елементів у черзі[cite: 10]
        return nItems;
    }

    // --- Додані нові методи для завдань 3 та 4 ---

    public void clear() {
        front = 0;
        rear = -1;
        nItems = 0;
    }

    public void show() {
        if (isEmpty()) {
            System.out.println("Черга порожня");
            return;
        }
        System.out.print("Вміст черги: ");
        int current = front;
        for (int i = 0; i < nItems; i++) {
            System.out.print(queArray[current] + " ");
            current = (current + 1) % maxSize; // Циклічний обхід масиву
        }
        System.out.println();
    }
} // Кінець класу Queue