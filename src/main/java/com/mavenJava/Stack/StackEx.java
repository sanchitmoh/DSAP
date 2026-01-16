// file: src/main/java/com/mavenJava/Stack/StackEx.java
package com.mavenJava.Stack;

public class StackEx {
    private final int[] stack;
    private int top = -1;
    private final int n;

    public StackEx(int size) {
        this.n = size;
        this.stack = new int[this.n];
    }

    public void push(int value) {
        if (top == n - 1) {
            System.out.println("Stack Overflow");
            return;
        }
        stack[++top] = value;
        System.out.println(value + " pushed");
    }

    public void poped() {
        if (top == -1) {
            System.out.println("Stack Underflow");
            return;
        }
        System.out.println(stack[top--] + " popped");
    }

    public void display() {
        if (top == -1) {
            System.out.println("Stack is empty");
            return;
        }
        System.out.print("Stack: ");
        for (int i = top; i >= 0; i--) {
            System.out.print(stack[i] + " ");
        }
        System.out.println();
    }
}
