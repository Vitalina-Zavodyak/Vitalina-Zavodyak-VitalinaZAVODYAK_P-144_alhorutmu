package binarytree;

public class TreeApp {
    public static void main(String[] args) {
        Tree theTree = new Tree();

        // Додавання елементів до дерева (Завдання 1)[cite: 20]
        theTree.insert(50, 1.5);
        theTree.insert(25, 1.2);
        theTree.insert(75, 1.7);
        theTree.insert(12, 1.1);
        theTree.insert(37, 1.3);
        theTree.insert(43, 1.4);
        theTree.insert(30, 1.25);

        // Пошук елемента (Завдання 1)[cite: 20]
        int searchKey = 37;
        Node found = theTree.find(searchKey);
        if (found != null) {
            System.out.print("Знайдено вузол з ключем: ");
            found.displayNode();
            System.out.println();
        } else {
            System.out.println("Не вдалося знайти вузол з ключем " + searchKey);
        }

        // Демонстрація обходів дерева (Завдання 1)[cite: 20]
        theTree.traverse(2); // Симетричний обхід

        // Пошук мін і макс значень (Завдання 2)[cite: 20]
        Node minNode = theTree.findMin();
        Node maxNode = theTree.findMax();
        
        if (minNode != null) {
            System.out.print("Мінімальний елемент: ");
            minNode.displayNode();
            System.out.println();
        }
        
        if (maxNode != null) {
            System.out.print("Максимальний елемент: ");
            maxNode.displayNode();
            System.out.println();
        }
    }
}