package com.mavenJava.Sortings;

public class Bubble {
   public static void bubble(int[] arr) {
      int n = arr.length;

      for (int i = 0; i < n - 1; i++) {
         boolean swapped = false; // reset for each pass

         for (int j = 0; j < n - i - 1; j++) {
            // change comparison to '>' for ascending order
            if (arr[j] > arr[j + 1]) {
               int temp = arr[j];
               arr[j] = arr[j + 1];
               arr[j + 1] = temp;
               swapped = true;
            }
         }

         if (!swapped) {
            break;
         }
      }
   }

   public static void printArray(int[] arr) {
      for (int element : arr) {
         System.out.println("Elements are:" + element);
      }
   }
}
