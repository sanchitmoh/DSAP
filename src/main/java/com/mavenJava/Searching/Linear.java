package com.mavenJava.Searching;

public class Linear {
    public static int linearSearch(int[]arr,int target){
        int n=arr.length;
        for(int i=0;i<n;i++){
            if(arr[i]==target){
                return i;
            }
        }
        //if not found return
        return -1;
    }
}
