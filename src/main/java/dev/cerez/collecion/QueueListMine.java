package dev.cerez.collecion;

import java.util.Queue;

public class QueueListMine<T> extends LinkedListMine<T> implements Queue<T> {
    @Override
    public boolean offer(T t) {
        return add(t);
    }

    @Override
    public T remove() {
        return removeFirst();
    }

    @Override
    public T poll() {
        if (firstNode == null) {
            return null;
        }
        T t = firstNode.data;
        firstNode = firstNode.next;
        return t;
    }

    @Override
    public T element() {
        return getFirst();
    }

    @Override
    public T peek() {
        if (firstNode == null) {
            return null;
        }else {
            return firstNode.data;
        }
    }
}
