package binarytree;

public class Node {
    public int iData;     // Дані, що використовуються як ключ[cite: 19]
    public double dData;  // Інші дані[cite: 19]
    public Node leftChild;  // Лівий нащадок вузла[cite: 19]
    public Node rightChild; // Правий нащадок вузла[cite: 19]

    public Node() { }

    public Node(int id, double dd) {
        iData = id;
        dData = dd;
        leftChild = null;
        rightChild = null;
    }

    public void displayNode() {
        System.out.print("{");
        System.out.print(iData);
        System.out.print(", ");
        System.out.print(dData);
        System.out.print("} ");
    }
}