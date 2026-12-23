import java.util.Scanner;

public class BinarySearchTree {
    private static class Node {
        int key;
        Node left;
        Node right;

        Node(int key) {
            this.key = key;
        }
    }

    private Node root;

    public void insert(int key) {
        root = insert(root, key);
    }

    private Node insert(Node node, int key) {
        if (node == null) {
            return new Node(key);
        }
        if (key < node.key) {
            node.left = insert(node.left, key);
        } else if (key > node.key) {
            node.right = insert(node.right, key);
        }
        return node;
    }

    public void delete(int key) {
        root = delete(root, key);
    }

    private Node delete(Node node, int key) {
        if (node == null) {
            return null;
        }
        if (key < node.key) {
            node.left = delete(node.left, key);
        } else if (key > node.key) {
            node.right = delete(node.right, key);
        } else {
            if (node.left == null) {
                return node.right;
            }
            if (node.right == null) {
                return node.left;
            }

            Node min = node.right;
            while (min.left != null) {
                min = min.left;
            }
            node.key = min.key;
            node.right = delete(node.right, min.key);
        }
        return node;
    }

    public boolean has(int key) {
        Node node = root;
        while (node != null) {
            if (node.key == key) {
                return true;
            }
            node = key < node.key ? node.left : node.right;
        }
        return false;
    }

    public Integer next(int key) {
        Node node = root;
        Integer result = null;
        while (node != null) {
            if (node.key > key) {
                result = node.key;
                node = node.left;
            } else {
                node = node.right;
            }
        }
        return result;
    }

    public Integer prev(int key) {
        Node node = root;
        Integer result = null;
        while (node != null) {
            if (node.key < key) {
                result = node.key;
                node = node.right;
            } else {
                node = node.left;
            }
        }
        return result;
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        BinarySearchTree tree = new BinarySearchTree();
        while (scanner.hasNext()) {
            String command = scanner.next();
            int key = scanner.nextInt();
            switch (command) {
                case "insert":
                    tree.insert(key);
                    break;
                case "delete":
                    tree.delete(key);
                    break;
                case "has":
                    System.out.println(tree.has(key) ? "t" : "f");
                    break;
                case "next":
                    Integer next = tree.next(key);
                    System.out.println(next == null ? "none" : next);
                    break;
                case "prev":
                    Integer prev = tree.prev(key);
                    System.out.println(prev == null ? "none" : prev);
                    break;
            }
        }
    }
}
