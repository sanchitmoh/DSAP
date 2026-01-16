package com.mavenJava.Sortings;

public class Insertion {
    public static  void insert(int []arr ){
        int n= arr.length;
        for(int i=1;i<n;i++){
            int current=arr[i];
            int previous=i-1;

            //check if previous is bigger than swap it
            while(previous>=0 && current<arr[previous]){
                arr[previous+1]=arr[previous];
                previous--;


            }
            //else we will insert  current at previous+1 position
            arr[previous+1]=current;
        }
    }

}
