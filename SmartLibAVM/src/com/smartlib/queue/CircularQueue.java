package com.smartlib.queue;

import com.smartlib.model.Book;

public class CircularQueue
{

    Book queue[]=new Book[10];
    int front=0;
    int rear=-1;
    int size=0;

    public void enqueue(Book b)
    {

        if(!isFull())
        {
            rear=(rear+1)%10;

            queue[rear]=b;

            size++;
        }
        else
            System.out.println("Queue Full");

    }

    public Book dequeue()
    {

        if(isEmpty())
        {
            System.out.println("Queue Empty");
            return null;
        }

        Book b=queue[front];

        front=(front+1)%10;

        size--;

        return b;
    }

    public boolean isEmpty()
    {
        return size==0;
    }

    public boolean isFull()
    {
        return size==10;
    }

    public void show()
    {
        System.out.println("Queue elements:");

        for(int i=0;i<size;i++)
        {
            queue[(front+i)%10].display();
        }
    }
}