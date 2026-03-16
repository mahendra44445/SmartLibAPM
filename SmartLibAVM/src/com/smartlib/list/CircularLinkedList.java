package com.smartlib.list;

import com.smartlib.model.Book;

public class CircularLinkedList {

    static class Node {
        Book data;
        Node next;

        Node(Book data) {
            this.data = data;
            this.next = null;
        }
    }

    private Node head;

    // insert first
    public void addFirst(Book b) {

        Node newNode = new Node(b);

        if (head == null) {
            head = newNode;
            newNode.next = head;
        } else {

            Node curr = head;

            while (curr.next != head)
                curr = curr.next;

            newNode.next = head;
            curr.next = newNode;
            head = newNode;
        }
    }

    // insert last
    public void addLast(Book b) {

        Node newNode = new Node(b);

        if (head == null) {
            head = newNode;
            newNode.next = head;
        } else {

            Node curr = head;

            while (curr.next != head)
                curr = curr.next;

            curr.next = newNode;
            newNode.next = head;
        }
    }

    // delete first
    public void deleteFirst() {

        if (head == null) {
            System.out.println("List empty");
            return;
        }

        if (head.next == head) {
            head = null;
            return;
        }

        Node curr = head;

        while (curr.next != head)
            curr = curr.next;

        curr.next = head.next;
        head = head.next;
    }

    // search book by ISBN
    public boolean search(int key) {

        if (head == null)
            return false;

        Node curr = head;

        do {

            if (curr.data.getIsbn() == key)   // FIXED
                return true;

            curr = curr.next;

        } while (curr != head);

        return false;
    }

    // display list
    public void display() {

        if (head == null) {
            System.out.println("List empty");
            return;
        }

        Node curr = head;

        do {

            curr.data.display();

            curr = curr.next;

        } while (curr != head);
    }
}