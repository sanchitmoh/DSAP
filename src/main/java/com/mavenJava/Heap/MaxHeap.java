package com.mavenJava.Heap;

class MaxHeap {

    int[] heap;
    int size;
    int capacity;

    MaxHeap(int capacity) {
        this.capacity = capacity;
        heap = new int[capacity];
        size = 0;
    }

    int parent(int i) { return (i - 1) / 2; }
    int left(int i) { return 2 * i + 1; }
    int right(int i) { return 2 * i + 2; }

    // Insert
    void insert(int value) {
        if (size == capacity) {
            System.out.println("Heap Overflow");
            return;
        }
        heap[size] = value;
        int i = size;
        size++;

        while (i != 0 && heap[parent(i)] < heap[i]) {
            int temp = heap[i];
            heap[i] = heap[parent(i)];
            heap[parent(i)] = temp;
            i = parent(i);
        }
    }

    // Get maximum
    int getMax() {
        return heap[0];
    }

    // Heapify
    void maxHeapify(int i) {
        int l = left(i);
        int r = right(i);
        int largest = i;

        if (l < size && heap[l] > heap[largest])
            largest = l;
        if (r < size && heap[r] > heap[largest])
            largest = r;

        if (largest != i) {
            int temp = heap[i];
            heap[i] = heap[largest];
            heap[largest] = temp;
            maxHeapify(largest);
        }
    }

    // Build heap from array
    void buildHeap(int[] arr) {
        size = arr.length;
        heap = arr;
        for (int i = size / 2 - 1; i >= 0; i--)
            maxHeapify(i);
    }

    // Display
    void display() {
        System.out.print("Max Heap: ");
        for (int i = 0; i < size; i++)
            System.out.print(heap[i] + " ");
        System.out.println();
    }

    public static void main(String[] args) {
        MaxHeap h = new MaxHeap(10);

        h.insert(40);
        h.insert(10);
        h.insert(30);
        h.insert(20);
        h.insert(50);

        h.display();
        System.out.println("Max element: " + h.getMax());
    }
}
