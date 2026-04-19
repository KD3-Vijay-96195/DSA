package com;
public class BSTSuccessor {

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

    public Node findMin(Node root) {
        while (root.left != null)
            root = root.left;
        return root;
    }

    public Node findSuccessor(Node root, int key) {
        Node succ = null;

        while (root != null) {
            if (key < root.data) {
                succ = root;
                root = root.left;
            } else if (key > root.data) {
                root = root.right;
            } else {
                if (root.right != null)
                    return findMin(root.right);
                break;
            }
        }
        return succ;
    }

    public static void main(String[] args) {
        BSTSuccessor tree = new BSTSuccessor();

        tree.root = tree.insert(tree.root, 20);
        tree.insert(tree.root, 10);
        tree.insert(tree.root, 30);
        tree.insert(tree.root, 5);
        tree.insert(tree.root, 15);
        tree.insert(tree.root, 25);
        tree.insert(tree.root, 35);

        int key = 15;
        Node res = tree.findSuccessor(tree.root, key);

        if (res != null)
            System.out.println("Successor = " + res.data);
        else
            System.out.println("No successor");
    }
}