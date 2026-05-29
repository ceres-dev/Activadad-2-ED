package dev.cerez.collecion;

public class StackListMine<T> extends LinkedListMine<T> implements Stack<T> {


    @Override
    public void stack(T object) {
        addFirst(object);
    }

    @Override
    public T peek() {
        return getFirst();
    }

    @Override
    public T pop() {
        return remove(0);
    }
}
