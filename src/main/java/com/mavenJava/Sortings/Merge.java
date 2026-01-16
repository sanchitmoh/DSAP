package com.mavenJava.Sortings;

public class Merge {
    public static void merged(int[]arr , int start , int mid , int end){
        // size of 2 sub array
        int n1=mid-start+1;
        int n2=end-mid;


        // create two arrays
        int[] left=new int[n1];
        int[] right=new int[n2];

        //lets copy the elemnt
        for(int index=0;index<n1;index++){
        left[index]=arr[start+index];
        }

        for(int index=0;index<n2;index++){
            right[index]=arr[mid+1+index];
        }
        //lets merge now
        int i=0 , j=0;

        int k=start;
        while(i<n1 && j<n2){
            if(left[i]<right[j]){
                arr[k]=left[i];
                i++;
            }
            else {
                arr[k]=right[j];
                j++;
            }
            k++;
        }

        // lets copy the remaining elemnets
        while(i<n1){
            arr[k]=left[i];
            i++;
            k++;

        }
        while(j<n2){
            arr[k]=right[j];
            j++;
            k++;
        }

    }


    public static  void mergeSort(int []arr , int start , int end){
        if(start<end){
            int mid=start+(end-start)/2;

            //this for left
            mergeSort(arr,start,mid );
            //right
            mergeSort(arr,mid+1 , end);
            //now
            merged(arr , start , mid , end);
    }



    }


}
