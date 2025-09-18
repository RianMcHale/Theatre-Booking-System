package com.example.theatrebookingsystem2.models;

// generic linked list implementation
public class LinkedList<T> {
    private Node<T> head; // the first node in the linked list
    private int size; // the number of elements in the linked list

    // constructor to initialize an empty linked list
    public LinkedList() {
        this.head = null; // no head node initially
        this.size = 0; // size starts at 0
    }

    // method to get the size of the linked list
    public int getSize() {
        return size;
    }

    // method to add a new element to the end of the linked list
    public void add(T data) {
        Node<T> newNode = new Node<>(data); // create a new node with the data
        if (head == null) { // if the list is empty
            head = newNode; // set the new node as the head
        } else { // otherwise, find the last node
            Node<T> current = head;
            while (current.next != null) { // traverse to the end of the list
                current = current.next;
            }
            current.next = newNode; // link the last node to the new node
        }
        size++; // increment the size of the list
    }

    // method to get an element at a specific index
    public T get(int index) {
        if (index < 0 || index >= size) { // check for invalid index
            throw new IndexOutOfBoundsException("Index out of bounds");
        }
        Node<T> current = head; // start at the head
        for (int i = 0; i < index; i++) { // move to the desired index
            current = current.next;
        }
        return current.data; // return the data at the index
    }

    // method to check if the linked list is empty
    public boolean isEmpty() {
        return size == 0; // return true if size is 0
    }

    // method to remove an element from the linked list
    public void remove(T data) {
        if (head == null) return; // do nothing if the list is empty

        if (head.data.equals(data)) { // check if the head is the target data
            head = head.next; // move the head to the next node
            size--; // decrease the size
            return;
        }

        Node<T> current = head; // start at the head
        while (current.next != null && !current.next.data.equals(data)) {
            // traverse the list until the target data is found or the end is reached
            current = current.next;
        }

        if (current.next != null) { // if the target data is found
            current.next = current.next.next; // unlink the target node
            size--; // decrease the size
        }
    }
}
