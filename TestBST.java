public class TestBST {
    public static void main(String[] args) {

        BST<Integer, String> tree = new BST<>();

        tree.put(5, "A");
        tree.put(2, "B");
        tree.put(8, "C");

        for (BST.Entry<Integer, String> e : tree) {
            System.out.println(e.getKey() + " " + e.getValue());
        }
    }
}
