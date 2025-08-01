package collections;

import java.util.EmptyStackException;

import exceptions.EmptyQueueException;
import exceptions.FullQueueException;

public class StaticQueue<E> implements Queue<E> {
    private int size;
    private E[] queue;

    private final int MAX_SIZE = 5;
    public StaticQueue(){
        queue = (E[]) new Object[MAX_SIZE];
    }
    @Override
    public E dequeue() {
        E value = first();
        size--;
        for(int i = 0; i < size; i++){
            queue[i] = queue[i+1];
        }
        return value;
    }

    @Override
    public void enqueue(E value) {
        if (isFull()) throw new FullQueueException();
        queue[size] = value;
        size ++;        
    }

    @Override
    public E first() {
        if(isEmpty()) throw new EmptyQueueException();
        return queue[0];
    }

    public boolean isFull(){
        return size == queue.length;
    }
    @Override
    public boolean isEmpty() {
        return size == 0;
    }

    @Override
    public int size() {
        return size;
    }
    @Override
    public String toString(){
        String queueData = "";
        for(int i = 0; i < size;i++){
            queueData += queue[i];
            if(i < size - 1){
                queueData += ", ";
            }
        }
        return queueData;
    }
    
    
}
