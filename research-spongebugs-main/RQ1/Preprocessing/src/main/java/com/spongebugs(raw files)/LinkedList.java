package com.sorald;
public class LinkedList<E> {
    private class Node<E> {
        private E value;
        private Node<E> next;
        private Node( E value, Node<E> next) {
            this.value = value;
            this.next = next;
        }
    }

    private Node<E> head;

    //Create a linked list
    public LinkedList() {
        head = null;
    }

    //Add a node to the front of the list
    public void addFirst( E o ) {
        Node<E> newNode = new Node<E>( o, head);
        head = newNode;
    }
}

