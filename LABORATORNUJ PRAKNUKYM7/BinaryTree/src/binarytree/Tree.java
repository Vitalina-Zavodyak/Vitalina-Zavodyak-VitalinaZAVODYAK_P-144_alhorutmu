package binarytree;

public class Tree {
    private Node root; // Кореневий вузол

    public Tree() {
        root = null; // Дерево спочатку порожнє
    }

    // Пошук вузла за ключем
    public Node find(int key) {
        Node current = root;
        while (current.iData != key) {
            if (key < current.iData) {
                current = current.leftChild;
            } else {
                current = current.rightChild;
            }
            if (current == null) {
                return null; // Не знайдено
            }
        }
        return current; // Знайдено
    }

    // Вставка нового вузла
    public void insert(int id, double dd) {
        Node newNode = new Node(id, dd);
        if (root == null) {
            root = newNode;
        } else {
            Node current = root;
            Node parent;
            while (true) {
                parent = current;
                if (id < current.iData) {
                    current = current.leftChild;
                    if (current == null) {
                        parent.leftChild = newNode;
                        return;
                    }
                } else {
                    current = current.rightChild;
                    if (current == null) {
                        parent.rightChild = newNode;
                        return;
                    }
                }
            }
        }
    }

    // Обхід дерева (симетричний)
    public void traverse(int traverseType) {
        switch (traverseType) {
            case 1:
                System.out.print("\nПрямий обхід (Preorder): ");
                preOrder(root);
                break;
            case 2:
                System.out.print("\nСиметричний обхід (Inorder): ");
                inOrder(root);
                break;
            case 3:
                System.out.print("\nЗворотний обхід (Postorder): ");
                postOrder(root);
                break;
        }
        System.out.println();
    }

    private void preOrder(Node localRoot) {
        if (localRoot != null) {
            localRoot.displayNode();
            preOrder(localRoot.leftChild);
            preOrder(localRoot.rightChild);
        }
    }

    private void inOrder(Node localRoot) {
        if (localRoot != null) {
            inOrder(localRoot.leftChild);
            localRoot.displayNode();
            inOrder(localRoot.rightChild);
        }
    }

    private void postOrder(Node localRoot) {
        if (localRoot != null) {
            postOrder(localRoot.leftChild);
            postOrder(localRoot.rightChild);
            localRoot.displayNode();
        }
    }

    // Завдання 2: Пошук мінімального значення в дереві
    public Node findMin() {
        if (root == null) return null;
        Node current = root;
        while (current.leftChild != null) {
            current = current.leftChild;
        }
        return current;
    }

    // Завдання 2: Пошук максимального значення в дереві
    public Node findMax() {
        if (root == null) return null;
        Node current = root;
        while (current.rightChild != null) {
            current = current.rightChild;
        }
        return current;
    }
}
