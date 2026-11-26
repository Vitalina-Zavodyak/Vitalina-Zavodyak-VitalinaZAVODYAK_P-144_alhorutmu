package hashtable;

public class HashTable {
    private DataItem[] hashArray; // Масив осередків хеш-таблиці[cite: 24]
    private DataItem nonItem;     // Використовується для видалених елементів[cite: 24]
    private int arraySize;

    public HashTable(int size) { // Конструктор[cite: 24]
        arraySize = size;
        hashArray = new DataItem[arraySize];
        nonItem = new DataItem(-1); // Ключ видаленого елемента дорівнює -1[cite: 24]
    }

    public void displayTable() {
        System.out.print("Table: ");
        for (int j = 0; j < arraySize; j++) {
            if (hashArray[j] != null) {
                System.out.print(hashArray[j].getKey() + " ");
            } else {
                System.out.print("*** ");
            }
        }
        System.out.println("");
    }

    public int hashFunc(int key) { // Хеш-функція
        return key % arraySize;
    }

    // Вставка елемента даних[cite: 25]
    public void insert(DataItem item) {
        int key = item.getKey();
        int hashVal = hashFunc(key); // Хешування ключа[cite: 23]

        // Поки не буде знайдена порожня клітинка або -1[cite: 23]
        while (hashArray[hashVal] != null && hashArray[hashVal].getKey() != -1) {
            ++hashVal; // Перехід до наступної комірки[cite: 23]
            hashVal %= arraySize; // При досягненні кінця таблиці повернення на початок[cite: 23]
        }
        hashArray[hashVal] = item; // Вставка елемента[cite: 23]
    }

    // Видалення елемента даних[cite: 25]
    public DataItem delete(int key) {
        int hashVal = hashFunc(key); // Хешування ключа[cite: 23]

        while (hashArray[hashVal] != null) {
            if (hashArray[hashVal].getKey() == key) {
                DataItem temp = hashArray[hashVal]; // Тимчасове збереження[cite: 23]
                hashArray[hashVal] = nonItem;     // Позначення як видаленого (-1)[cite: 23]
                return temp;
            }
            ++hashVal;
            hashVal %= arraySize;
        }
        return null; // Елемент не знайдено[cite: 23]
    }

    // Пошук елемента за заданим ключем[cite: 25]
    public DataItem find(int key) {
        int hashVal = hashFunc(key); // Хешування ключа[cite: 22]

        while (hashArray[hashVal] != null) {
            if (hashArray[hashVal].getKey() == key) {
                return hashArray[hashVal]; // Знайдено, повертаємо елемент[cite: 22]
            }
            ++hashVal;
            hashVal %= arraySize;
        }
        return null; // Елемент не знайдено[cite: 22]
    }
} // Кінець класу HashTable[cite: 25]