package com.mavenJava.Heap;

class MinHeap {

    int[] heap;
    int size;
    int capacity;

    MinHeap(int capacity) {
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

        while (i != 0 && heap[parent(i)] > heap[i]) {
            int temp = heap[i];
            heap[i] = heap[parent(i)];
            heap[parent(i)] = temp;
            i = parent(i);
        }
    }

    // Get minimum
    int getMin() {
        return heap[0];
    }

    // Heapify
    void minHeapify(int i) {
        int l = left(i);
        int r = right(i);
        int smallest = i;

        if (l < size && heap[l] < heap[smallest])
            smallest = l;
        if (r < size && heap[r] < heap[smallest])
            smallest = r;

        if (smallest != i) {
            int temp = heap[i];
            heap[i] = heap[smallest];
            heap[smallest] = temp;
            minHeapify(smallest);
        }
    }

    // Build heap from array
    void buildHeap(int[] arr) {
        size = arr.length;
        heap = arr;
        for (int i = size / 2 - 1; i >= 0; i--)
            minHeapify(i);
    }

    // Display
    void display() {
        System.out.print("Min Heap: ");
        for (int i = 0; i < size; i++)
            System.out.print(heap[i] + " ");
        System.out.println();
    }

    public static void main(String[] args) {
        MinHeap h = new MinHeap(10);

        h.insert(40);
        h.insert(10);
        h.insert(30);
        h.insert(20);
        h.insert(50);

        h.display();
        System.out.println("Min element: " + h.getMin());
    }
}

