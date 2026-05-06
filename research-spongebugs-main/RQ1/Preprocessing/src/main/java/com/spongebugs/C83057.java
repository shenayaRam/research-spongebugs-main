package com.sorald;
class BinTree {

    private Node root;

    private static class Node {
        Node left;
        Node right;
        int value;

        Node(int newValue) {
            left = null;
            right = null;
            value = newValue;
        }

        void insert(int newValue) {
            if (newValue <= value) {
                if (left == null) {
                    left = new Node(newValue);
                } else {
                    left.insert(newValue);
                }
            } else {
                if (right == null) {
                    right = new Node(newValue);
                } else {
                    right.insert(newValue);
                }
            }
        }

        void walk() {
            if (left != null) {
                left.walk();
            }
            System.out.println(value);
            if (right != null) {
                right.walk();
            }
        }

    }

    BinTree() {
        root = null;
    }

    public void insertNode(int value) {
        if (root == null) {
            root = new Node(value);
        } else {
            root.insert(value);
        }
    }

    public void treeWalk() {
        if (root != null) {
            root.walk();
        }
    }
}

