public class Main {
    public static void main(String[] args) {
        AVLTree tree = new AVLTree();

        tree.insert(3);
        tree.insert(4);
        tree.insert(5);
        tree.insert(6);
        tree.insert(2);
        tree.insert(1);

        System.out.println(tree.serialize());

        tree.delete(6);
        tree.delete(3);

        System.out.println(tree.serialize());

        String s = tree.serialize();
        AVLTree other = AVLTree.deserialize(s);
        System.out.println(other.serialize());
    }
}
