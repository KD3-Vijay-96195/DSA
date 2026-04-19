package com;
public class BSTLevel {

    static class Node {
        int data;
        Node left, right;

        Node(int val) {
            data = val;
            left = right = null;
        }
    }

    Node root;

    public Node insert(Node root, int val) {
        if (root == null)
            return new Node(val);

        if (val < root.data)
            root.left = insert(root.left, val);
        else
            root.right = insert(root.right, val);

        return root;
    }

    public int findLevel(Node root, int key) {
        int level = 0;

        while (root != null) {
            if (root.data == key)
                return level;
            else if (key < root.data) {
                root = root.left;
                level++;
            } else {
                root = root.right;
                level++;
            }
        }
        return -1;
    }

    public static void main(String[] args) {
        BSTLevel tree = new BSTLevel();

        tree.root = tree.insert(tree.root, 10);
        tree.insert(tree.root, 5);
        tree.insert(tree.root, 15);
        tree.insert(tree.root, 3);
        tree.insert(tree.root, 7);

        int key = 7;
        int level = tree.findLevel(tree.root, key);

        if (level != -1)
            System.out.println("Level = " + level);
        else
            System.out.println("Node not found");
    }
}