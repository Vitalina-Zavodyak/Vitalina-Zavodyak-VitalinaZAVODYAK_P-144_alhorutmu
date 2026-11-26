package firstlastlist;

public class FirstLastApp {
    public static void main(String[] args) {
        FirstLastList theList = new FirstLastList();

        theList.insertFirst(3);
        theList.insertFirst(2);
        theList.insertFirst(1);

        theList.displayList();

        theList.insertLast(4);
        theList.insertLast(5);
        theList.insertLast(6);

        theList.displayList();

        theList.deleteFirst();
        theList.deleteFirst();

        theList.displayList();
    }
}