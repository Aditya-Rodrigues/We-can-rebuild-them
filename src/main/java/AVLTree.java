import java.util.*;

public class AVLTree {

    private static class Node {
        int value;
        Node left;
        Node right;
        int height;

        Node(int v) {
            value = v;
            height = 1;
        }
    }

    private Node root;

    public void insert(int value) {
        root = insert(root, value);
    }

    private Node insert(Node node, int value) {
        if (node == null) return new Node(value);
        if (value < node.value) node.left = insert(node.left, value);
        else if (value > node.value) node.right = insert(node.right, value);
        else return node;
        updateHeight(node);
        return rebalance(node);
    }

    public void delete(int value) {
        root = delete(root, value);
    }

    private Node delete(Node node, int value) {
        if (node == null) return null;
        if (value < node.value) {
            node.left = delete(node.left, value);
        } else if (value > node.value) {
            node.right = delete(node.right, value);
        } else {
            if (node.left == null || node.right == null) {
                Node child = node.left != null ? node.left : node.right;
                node = child;
            } else {
                Node min = node.right;
                while (min.left != null) min = min.left;
                node.value = min.value;
                node.right = delete(node.right, min.value);
            }
        }
        if (node == null) return null;
        updateHeight(node);
        return rebalance(node);
    }

    private int height(Node n) {
        return n == null ? 0 : n.height;
    }

    private void updateHeight(Node n) {
        n.height = 1 + Math.max(height(n.left), height(n.right));
    }

    private int balanceFactor(Node n) {
        return height(n.left) - height(n.right);
    }

    private Node rotateRight(Node y) {
        Node x = y.left;
        Node t2 = x.right;
        x.right = y;
        y.left = t2;
        updateHeight(y);
        updateHeight(x);
        return x;
    }

    private Node rotateLeft(Node x) {
        Node y = x.right;
        Node t2 = y.left;
        y.left = x;
        x.right = t2;
        updateHeight(x);
        updateHeight(y);
        return y;
    }

    private Node rebalance(Node n) {
        int bf = balanceFactor(n);
        if (bf > 1) {
            if (balanceFactor(n.left) < 0) {
                n.left = rotateLeft(n.left);
            }
            return rotateRight(n);
        } else if (bf < -1) {
            if (balanceFactor(n.right) > 0) {
                n.right = rotateRight(n.right);
            }
            return rotateLeft(n);
        }
        return n;
    }

    public String serialize() {
        if (root == null) return "";
        List<String> result = new ArrayList<>();
        Queue<Node> q = new LinkedList<>();
        q.add(root);
        while (!q.isEmpty()) {
            Node n = q.poll();
            if (n == null) {
                result.add("nil");
            } else {
                result.add(Integer.toString(n.value));
                q.add(n.left);
                q.add(n.right);
            }
        }
        int last = result.size() - 1;
        while (last >= 0 && result.get(last).equals("nil")) {
            result.remove(last);
            last--;
        }
        return String.join(",", result);
    }

    public static AVLTree deserialize(String data) {
        AVLTree tree = new AVLTree();
        if (data == null || data.isEmpty()) return tree;
        String[] parts = data.split(",");
        if (parts.length == 0 || parts[0].equals("nil")) return tree;
        Node root = new Node(Integer.parseInt(parts[0]));
        Queue<Node> q = new LinkedList<>();
        q.add(root);
        int i = 1;
        while (!q.isEmpty() && i < parts.length) {
            Node curr = q.poll();
            if (i < parts.length) {
                String left = parts[i++];
                if (!left.equals("nil")) {
                    curr.left = new Node(Integer.parseInt(left));
                    q.add(curr.left);
                }
            }
            if (i < parts.length) {
                String right = parts[i++];
                if (!right.equals("nil")) {
                    curr.right = new Node(Integer.parseInt(right));
                    q.add(curr.right);
                }
            }
        }
        tree.root = root;
        tree.recomputeHeights(tree.root);
        return tree;
    }

    private int recomputeHeights(Node n) {
        if (n == null) return 0;
        int lh = recomputeHeights(n.left);
        int rh = recomputeHeights(n.right);
        n.height = 1 + Math.max(lh, rh);
        return n.height;
    }
}
