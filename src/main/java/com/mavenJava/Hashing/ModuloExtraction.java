package com.mavenJava.Hashing;

public class ModuloExtraction {
    static  final int  size=10;
    static  int[] hashTable=new int[size];

    // intilization
     static void initTable(){
        for(int i = 0; i<size;i++){
             hashTable[i] =-1;
        }
     }
// Modulo
    static int modulo(int key){
         return key % size;
    }

    //insert using linear probing
    static void insert(int key){
         int index=modulo(key);
         while(hashTable[index]!=-1){
             index=(index+1)%size;

         }
         hashTable[index]=key;
    }

    //dispaly
    static void display(){
        System.out.println("\nHash Table (Modulo Division):");
        for(int i=0;i<size;i++){
            if(hashTable[i]==-1){
                System.out.println(i+"Empty");
            }
            else{
                System.out.println(i+"->"+hashTable[i]);

            }
        }
    }

}
