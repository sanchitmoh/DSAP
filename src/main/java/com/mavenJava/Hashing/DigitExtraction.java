package com.mavenJava.Hashing;

public class DigitExtraction {
    static final int size=10;
    static int[]hashTable=new int[size];

    //inizializing the hashtable
    static void intiTable(){
        for(int i=0;i<size;i++){
            hashTable[i]=-1;

        }
    }

    //digit extraction
    static int digitExtract(int key){
        int d2=(key/10)%10;
        int d4=(key/1000)%10;
        int d6=(key/100000)%10;

        int extracted= d2*100+d4*10+d6;
        return extracted %size;
    }

    //insert using linear probing
    static void insert(int key){
        int index=digitExtract(key);

        while(hashTable[index]!=-1){
            index=(index+1)%size;
        }
        hashTable[index]=key;
    }

    /// display
    static void display(){
        System.out.println("\nHashTable(Digitextraction)");
        for(int i=0;i<size;i++){
            if(hashTable[i]==-1) {
                System.out.println(i + "Empty");
            }
            else{
                System.out.println(i+"->"+hashTable[i]);
            }
        }
    }


}
