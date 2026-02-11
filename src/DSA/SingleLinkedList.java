package DSA;

public class SingleLinkedList<E> 
{
    private static class Node<E> 
    {
        private E element;
        private Node<E> next;
        
        public Node(E e, Node<E> n){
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
    
    private Node<E> head = null;
    private Node<E> tail = null;
    private int size = 0;
    
    public SingleLinkedList() {
    }
    
    public int size() {
        return size;
    }
    
    public boolean isEmpty() {
        return size == 0;
    }
    
    public E first() {
        if (isEmpty()) 
            return null;
        return head.getElement();
    }
    
    public E last() {
        if (isEmpty()) 
            return null;
        return tail.getElement();
    }
    
    public void addFirst(E e) {
        head = new Node<>(e, head);
        if (size == 0)
            tail = head;
        size++;
    }
    
    public void addLast(E e) {
        Node<E> newest = new Node<>(e, null);
        if (isEmpty())
            head = newest;
        else 
            tail.setNext(newest);
        tail = newest;
        size++;
    }
    
    public E removeFirst() {
        if (isEmpty()) 
            return null;
        E answer = head.getElement();
        head = head.getNext();
        size--;
        if (size == 0) {
            tail = null;
        }
        return answer;
    }
    
    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("[");
        Node<E> current = head;
        while (current != null) {
            sb.append(current.getElement());
            if (current.getNext() != null) {
                sb.append(" -> ");
            }
            current = current.getNext();
        }
        sb.append("]");
        return sb.toString();
    }
    
    public static void main(String[] args) {
        SingleLinkedList<Integer> list = new SingleLinkedList<>();
        
        System.out.println("=== Testing SingleLinkedList ===");
        System.out.println("Is empty: " + list.isEmpty());
        System.out.println("Size: " + list.size());
        System.out.println("List: " + list);
        
        System.out.println("\nAdding elements using addFirst:");
        list.addFirst(10);
        list.addFirst(5);
        list.addFirst(1);
        System.out.println("Size: " + list.size());
        System.out.println("List: " + list);
        System.out.println("First: " + list.first());
        System.out.println("Last: " + list.last());
        
        System.out.println("\nAdding elements using addLast:");
        list.addLast(20);
        list.addLast(30);
        System.out.println("Size: " + list.size());
        System.out.println("List: " + list);
        System.out.println("First: " + list.first());
        System.out.println("Last: " + list.last());
        
        System.out.println("\nRemoving first element:");
        Integer removed = list.removeFirst();
        System.out.println("Removed: " + removed);
        System.out.println("Size: " + list.size());
        System.out.println("List: " + list);
        System.out.println("First: " + list.first());
        
        System.out.println("\nRemoving first element again:");
        removed = list.removeFirst();
        System.out.println("Removed: " + removed);
        System.out.println("Size: " + list.size());
        System.out.println("List: " + list);
        System.out.println("First: " + list.first());
    }
}