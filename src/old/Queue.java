package old;

import java.util.LinkedList;

public class Queue<T> {
    private LinkedList<T> list = new LinkedList<>();

    public boolean enqueue(T item) {
        list.addLast(item);
        return true;
    }

    public T dequeue() {
        if (list.isEmpty()) return null;
        return list.removeFirst();
    }

    public T peek() {
        if (list.isEmpty()) return null;
        return list.getFirst();
    }

    public boolean isEmpty() {
        return list.isEmpty();
    }

    public int size() {
        return list.size();
    }
}
