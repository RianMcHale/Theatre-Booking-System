package com.example.theatrebookingsystem2.models;

// node class for linked list
public class Node<T> {
    T data; // data stored in the node
    Node<T> next; // reference to the next node in the list

    // constructor to create a new node with data
    public Node(T data) {
        this.data = data; // set the data of the node
        this.next = null; // initially, next is null (no next node)
    }
}
