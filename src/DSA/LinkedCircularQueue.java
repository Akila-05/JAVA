package DSA;

public class LinkedCircularQueue<E> implements CircularQueue<E> {
    private static class Node<E> {
        private E element;
        private Node<E> next;
        
        public Node(E e, Node<E> n) {
            element = e;
            next = n;
        }
        
        public E getElement() {
            return element;
        }
        
        public Node<E> getNext() {
            return next;
        }
        
        public void setNext(Node<E> n) {
            next = n;
        }
    }
    
    private Node<E> tail = null;
    private int size = 0;
    
    public LinkedCircularQueue() {
    }
    
    @Override
    public int size() {
        return size;
    }
    
    @Override
    public boolean isEmpty() {
        return size == 0;
    }
    
    @Override
    public void enqueue(E e) {
        if (size == 0) {
            tail = new Node<>(e, null);
            tail.setNext(tail);
        } else {
            Node<E> newest = new Node<>(e, tail.getNext());
            tail.setNext(newest);
            tail = newest;
        }
        size++;
    }
    
    @Override
    public E first() {
        if (isEmpty())
            return null;
        return tail.getNext().getElement();
    }
    
    @Override
    public E dequeue() {
        if (isEmpty())
            return null;
        Node<E> front = tail.getNext();
        if (size == 1) {
            tail = null;
        } else {
            tail.setNext(front.getNext());
        }
        size--;
        return front.getElement();
    }
    
    @Override
    public void rotate() {
        if (tail != null) {
            tail = tail.getNext();
        }
    }
}
