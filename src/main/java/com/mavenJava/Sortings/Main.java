// file: src/main/java/com/mavenJava/Sortings/Main.java
package com.mavenJava.Sortings;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter size of array :");
        int n = sc.nextInt();
        int[] arr = new int[n];

        System.out.println("Enter the elements in the array");
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }

        System.out.println("Elements Without Sorting");
        Bubble.printArray(arr);

        //Bubble.bubble(arr);
        //Selection.select(arr);
        //Insertion.insert(arr);
       // Merge.mergeSort(arr, 0 , arr.length-1);
      //  Radix.radixsort(arr,arr.length);
        Shell.shellSort(arr);

        System.out.println("After  sort");
        Bubble.printArray(arr);
        sc.close();
    }
}
