package com.mavenJava.Searching;

import java.sql.SQLOutput;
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

        System.out.println("The array is:");
        for(int elements:arr){
            System.out.println(elements);
        }
        System.out.println("Element to search");
        int target=sc.nextInt();

        int result=Binary.BinarySearch(arr,target);
        if (result == -1) {
            System.out.println("Element not found in the array");
        } else {
            System.out.println("Element found at index: " + result);
        }
    }
}
