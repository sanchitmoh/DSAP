package com.mavenJava.Queue;

public class CircularQueue {
    private final int[] circularQueue;
    private int front = -1;
    private int rear = -1;
    private final int n;

    public CircularQueue(int size) {
        this.n = size;
        this.circularQueue = new int[n];
    }

    // enqueue
    public void enqueue(int value) {
        if ((rear + 1) % n == front) {
            System.out.println("Queue overflow");

        } else {
            if (front == -1) front = 0;
            rear = (rear + 1) % n;
            circularQueue[rear] = value;
            System.out.println(value + "enqueued");
        }

    }

    //dequeue
    public void dequeue() {
        if (front == -1) {
            System.out.println("Queue underflow");

        } else {
            System.out.println(circularQueue[front] + "dequed");
            if (front == rear) {
                front = rear = -1;
            } else {
                front = (front + 1) % n;
            }
        }
    }

    // Display
    void display() {
        if (front == -1) {
            System.out.println("Queue is empty");
        } else {
            System.out.print("Circular Queue: ");
            int i = front;
            while (true) {
                System.out.print(circularQueue[i] + " ");
                if (i == rear) break;
                i = (i + 1) % n;
            }
            System.out.println();
        }

    }
}

