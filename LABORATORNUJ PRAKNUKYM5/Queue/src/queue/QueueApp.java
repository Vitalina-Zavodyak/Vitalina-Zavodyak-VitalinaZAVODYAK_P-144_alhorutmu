package queue;

public class QueueApp {
    public static void main(String[] args) {
        Queue theQueue = new Queue(5); // Черга з 5 осередків[cite: 11]
        
        theQueue.insert(10); // Вставка 4 елементів[cite: 11]
        theQueue.insert(20);
        theQueue.insert(30);
        theQueue.insert(40);

        theQueue.remove(); // Витягування 3 елементів (10, 20, 30)[cite: 11]
        theQueue.remove();
        theQueue.remove();

        theQueue.insert(50); // Вставка ще 4 елементів (з циклічним переносом)[cite: 11]
        theQueue.insert(60);
        theQueue.insert(70);
        theQueue.insert(80);

        while (!theQueue.isEmpty()) { // Витягування і друк всіх елементів (40, 50, 60, 70, 80)[cite: 11]
            long n = theQueue.remove();
            System.out.print(n);
            System.out.print(" ");
        }
        System.out.println("");
    }
}