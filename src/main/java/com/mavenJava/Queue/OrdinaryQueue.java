package com.mavenJava.Queue;

public class OrdinaryQueue {
    private int[]queue;
   private int rear=-1;
   private  int front=-1;
    private int n;

    public OrdinaryQueue(int size){
       this.n=size;
        this.queue=new int [n];
    }
    //
    public void enqueue(int value) {
        if (rear == n - 1) {
            System.out.println("Queue Overflow");

        } else {
            if (front == -1) front = 0;
            queue[++rear] = value;
            System.out.println(value + "enqueued");

        }
    }

    public void dequeue(){
        if(front==-1||front>rear){
            System.out.println("Queue is empty");

        }
        else{
            System.out.println(queue[front++]+"dequeued");
        }

    }

    public void display(){
        if(front==-1||front>rear){
            System.out.println("Queue is empty");

        }
        else {
            for(int i=front;i<=rear;i++){
                System.out.println(queue[i]+" ");
            }
            System.out.println();
        }
    }





}
