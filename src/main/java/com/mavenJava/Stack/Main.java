// file: src/main/java/com/mavenJava/Stack/Main.java
package com.mavenJava.Stack;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter the size: ");
        StackEx stack = new StackEx(sc.nextInt());

        while (true) {
            System.out.println("\nChoose an option:");
            System.out.println("1. Push");
            System.out.println("2. Pop");
            System.out.println("3. Display");
            System.out.println("4. Exit");
            System.out.print("Enter choice: ");
            int choice = sc.nextInt();

            switch (choice) {
                case 1:
                    System.out.print("Enter value to add: ");
                    int value = sc.nextInt();
                    stack.push(value);
                    break;
                case 2:
                    stack.poped();
                    break;
                case 3:
                    stack.display();
                    break;
                case 4:
                    System.out.println("Exiting");
                    sc.close();
                    return;
                default:
                    System.out.println("Invalid choice ..try again");
            }
        }
    }
}
