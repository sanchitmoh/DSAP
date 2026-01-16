package com.mavenJava.Linklist;

import java.util.Scanner;

class SingleLinkList {

    static class Node {
        int data;
        Node next;
        Node(int data) {
            this.data = data;
            this.next = null;
        }
    }

    Node head = null;
    Scanner sc = new Scanner(System.in);

    // Insert at end
    void insert() {
        System.out.print("Enter value: ");
        int value = sc.nextInt();
        Node newNode = new Node(value);

        if (head == null) {
            head = newNode;
        } else {
            Node temp = head;
            while (temp.next != null)
                temp = temp.next;
            temp.next = newNode;
        }
    }

    // Delete from beginning
    void delete() {
        if (head == null) {
            System.out.println("List is empty");
        } else {
            System.out.println(head.data + " deleted");
            head = head.next;
        }
    }

    // Display
    void display() {
        if (head == null) {
            System.out.println("List is empty");
        } else {
            Node temp = head;
            System.out.print("List: ");
            while (temp != null) {
                System.out.print(temp.data + " -> ");
                temp = temp.next;
            }
            System.out.println("NULL");
        }
    }

    public static void main(String[] args) {
        SingleLinkList list = new SingleLinkList();
        Scanner sc = new Scanner(System.in);
        int choice;

        do {
            System.out.println("\n1.Insert\n2.Delete\n3.Display\n4.Exit");
            System.out.print("Enter choice: ");
            choice = sc.nextInt();

            switch (choice) {
                case 1 -> list.insert();
                case 2 -> list.delete();
                case 3 -> list.display();
                case 4 -> System.out.println("Exit");
                default -> System.out.println("Invalid choice");
            }
        } while (choice != 4);
    }
}

