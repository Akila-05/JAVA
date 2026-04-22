error id: file:///C:/Users/Akilaandeswari%20K/Desktop/DEV_JAVA/src/DSA/Josephus.java:_empty_/CircularQueue#dequeue#
file:///C:/Users/Akilaandeswari%20K/Desktop/DEV_JAVA/src/DSA/Josephus.java
empty definition using pc, found symbol in pc: _empty_/CircularQueue#dequeue#
empty definition using semanticdb
empty definition using fallback
non-local guesses:

offset: 307
uri: file:///C:/Users/Akilaandeswari%20K/Desktop/DEV_JAVA/src/DSA/Josephus.java
text:
```scala
package DSA;

public class Josephus {
    public static <E> E josephus(CircularQueue<E> queue, int k){
        if(queue.isEmpty())
            return null;
        while(queue.size() > 1){
            for(int i=0; i<k-1; i++){
                queue.rotate();
            }
            E e = queue.@@dequeue();
            System.out.println("       "+ e + " is out");
        }
        return queue.dequeue();
    }
    
    public static <E> CircularQueue<E> buildQueue(E a[]){
        CircularQueue<E> queue = new LinkedCircularQueue<>();
        for(int i=0; i<a.length; i++){
            queue.enqueue(a[i]);
        }
        return queue;
    }
    
    public static void main(String[] args){
        String[] names = {"AK", "KA", "RK", "AAK", "SG", "RG"};
        CircularQueue<String> queue = buildQueue(names);
        String survivor = josephus(queue, 3);
        System.out.println("Survivor: " + survivor);
    }
}

```


#### Short summary: 

empty definition using pc, found symbol in pc: _empty_/CircularQueue#dequeue#