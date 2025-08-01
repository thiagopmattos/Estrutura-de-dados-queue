package collections;

import exceptions.FullQueueException;

public class CircularStaticQueue<E> implements Queue<E> {
    int first;
    private int size;
    private E[] queue;

    @Override
    public E dequeue() {

        size--;
        return null;
    }

    @Override
    public void enqueue(E value) {
            if (isFull() && first==0) throw new FullQueueException();
            queue[(size + first) % queue.length] = value;
            size ++;        
        }


    @Override
    public E first() {
        return null;
    }

    @Override
    public boolean isEmpty() {
        // TODO Auto-generated method stub
        return false;
    }

    @Override
    public int size() {
        // TODO Auto-generated method stub
        return 0;
    }
    public boolean isFull(){
        return size == queue.length;
    }
}
