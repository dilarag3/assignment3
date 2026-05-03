import java.util.Random;

public class TestHashTable {
    public static void main(String[] args) {

        MyHashTable<MyTestingClass, Integer> table = new MyHashTable<>();
        Random rand = new Random();

        for (int i = 0; i < 10000; i++) {
            MyTestingClass key = new MyTestingClass(rand.nextInt(10000));
            table.put(key, i);
        }

        table.printBuckets();
    }
}
