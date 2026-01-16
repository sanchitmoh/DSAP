package com.mavenJava.Sortings;

public class Selection {
    public static  void select(int[]arr){
        int n=arr.length;

        //this will run for iteration
        for(int i=0;i<n-1;i++){
            //lets assume that the current element is minummum or samllest
            int min_idx=i;
            //this  second loop as it will run from i+1 as i is assume to be sorted frst
            for(int j=i+1;j<n;j++){
                //lets compare min_idx is bigger than current elemnt
                if(arr[j]<arr[min_idx]){
                    min_idx=j;

                }

                //lets swapps to the possiion
                int temp=arr[i];
                arr[i]=arr[min_idx];
                arr[min_idx]=temp;
            }
        }
    }


}
