package old;

import java.util.LinkedList;

public class Stack<T> {

    private int capacity;
    private LinkedList<T> stack;

    public Stack(int capacity) {
        this.capacity = capacity;
        stack = new LinkedList<>();
    }

    public boolean push(T item){
        if (stack.size()<capacity){
            stack.push(item);
            return true;
        }else {
            return false;
        }
    }

    public T pop(){
        if(!stack.isEmpty()){
            return stack.pop();
        }else {
            return null;
        }
    }

    public T peek(){

        if(!stack.isEmpty()){
            return stack.peek();
        }else {
            return null;
        }
    }

    public boolean isEmpty(){
        return stack.isEmpty();
    }

    public boolean isFull(){
        return stack.size() == capacity;
    }

    public int size(){
        return stack.size();
    }
}
