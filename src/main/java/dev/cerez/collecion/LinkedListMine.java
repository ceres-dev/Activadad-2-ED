package dev.cerez.collecion;

import lombok.NonNull;
import org.jetbrains.annotations.Contract;

import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;

public class LinkedListMine<T> implements List<T> {

    protected Node firstNode;
    protected Node lastNode;

    private int size;

    @Override
    public int size() {
        return size;
    }

    @Override
    public boolean isEmpty() {
        return firstNode == null && lastNode == null;
    }

    @Override
    public boolean contains(Object o) {
        if (firstNode != null) {
            Node node = firstNode;
            while (node != null) {
                T t = node.data;
                node = node.next;
                if (t == o || t.equals(o)) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override
    public Iterator<T> iterator() {
        throw new UnsupportedOperationException();
    }

    @Override
    public Object[] toArray() {
        throw new UnsupportedOperationException();
    }

    @Override
    public <T1> T1[] toArray(T1[] a) {
        throw new UnsupportedOperationException();
    }

    @Override
    public boolean add(T t) {
        if (firstNode == null && lastNode == null) {
            firstNode = lastNode = new Node(null, t, null);
            size++;
            return  true;
        }

        Node node = new Node(lastNode, t, null);
        lastNode.next = node;
        lastNode = node;
        size++;
        return true;
    }

    @Override
    public boolean remove(Object o) {
        if (firstNode != null) {
            Node node = firstNode;
            while (node != null) {
                T t = node.data;
                if (t == o || t.equals(o)) {
                    Node prev = node.prev;
                    Node next = node.next;
                    if (prev != null) {
                        prev.next = next;
                        node.prev = null;
                    } else {
                        firstNode = next;
                    }
                    if (next != null) {
                        next.prev = prev;
                        node.next = null;
                    } else {
                        lastNode = prev;
                    }

                    size--;
                    return true;
                }else {
                    node = node.next;
                }
            }
        }
        return false;
    }

    @Override
    public boolean containsAll(Collection<?> c) {
        for (Object o : c) if (!contains(o)) return false;
        return false;
    }

    @Override
    public boolean addAll(Collection<? extends T> c) {
        throw new UnsupportedOperationException();
    }

    @Override
    public boolean addAll(int index, Collection<? extends T> c) {
        throw new UnsupportedOperationException();
    }

    @Override
    public boolean removeAll(Collection<?> c) {
        throw new UnsupportedOperationException();
    }

    @Override
    public boolean retainAll(Collection<?> c) {
        throw new UnsupportedOperationException();
    }

    @Override
    public void clear() {
        Node node = firstNode;
        while (node != null){
            node.data = null;
            node.prev = null;
            node = node.next;
        }
        firstNode = null;
        lastNode = null;
    }

    @Override
    public T get(int index) {
        if (index > size || index < 0) {
            throw new IndexOutOfBoundsException();
        }
        return search(index).data;
    }

    @Override
    public T set(int index, T element) {
        if (index > size || index < 0) {
            throw new IndexOutOfBoundsException();
        }
        Node node = search(index);
        T t = node.data;
        node.data = element;
        return t;
    }

    @Override
    public void add(int index, T element) {
        if (index > size || index < 0) {
            throw new IndexOutOfBoundsException();
        }

        if (firstNode == null && lastNode == null) {
            firstNode = lastNode = new Node(null, element, null);
            size++;
            return;
        }

        Node node = search(index);
        final Node prev = node.prev;
        final Node newNode = new Node(prev, element, node);
        node.prev = newNode;
        if (prev == null) {
            firstNode = newNode;
        }else {
            prev.next = newNode;
        }
        size++;
    }

    @SuppressWarnings("DuplicatedCode")
    @Override
    public T remove(int index) {
        if (index > size || index < 0) {
            throw new IndexOutOfBoundsException();
        }

        Node node = search(index);
        Node prev = node.prev;
        Node next = node.next;

        if (prev != null) {
            prev.next = next;
            node.prev = null;
        } else {
            firstNode = next;
        }
        if (next != null) {
            next.prev = prev;
            node.next = null;
        } else {
            lastNode = prev;
        }

        return node.data;
    }

    @Override
    public int indexOf(Object o) {
        int index = 0;
        Node node = firstNode;
        while (node != null) {
            if (node.data == o || node.data.equals(o)) return index;
            node = node.next;
            index++;
        }
        return -1;
    }

    @Override
    public int lastIndexOf(Object o) {
        throw new UnsupportedOperationException();
    }

    @Override
    public ListIterator<T> listIterator() {
        throw new UnsupportedOperationException();
    }

    @Override
    public ListIterator<T> listIterator(int index) {
        throw new UnsupportedOperationException();
    }

    @Override
    public List<T> subList(int fromIndex, int toIndex) {
        throw new UnsupportedOperationException();
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("[");
        Node node = firstNode;
        while (node != null) {
            sb.append(node.data);
            if (node.next != null) {
                sb.append(", ");
            }else {
                sb.append("]");
            }
            node = node.next;
        }
        return sb.toString();
    }

    private Node search(int index) {
        Node x;
        // index < (size / 2)
        if (index < (size >> 1)) {
            x = firstNode;
            for (int i = 0; i < index; i++) x = x.next;
        } else {
            x = lastNode;
            for (int i = size - 1; i > index; i--) x = x.prev;
        }
        return x;
    }

    protected class Node{
        public T data;
        public Node next;
        public Node prev;
        public Node(Node prev, T data, Node next) {
            this.data = data;
            this.next = next;
            this.prev = prev;
        }

        @Contract(value = " -> new", pure = true)
        public @NonNull Node copy() {
            return new Node(this.prev, this.data, this.next);
        }

        @Override
        public String toString() {
            return "Node@[" + (prev == null ? null : prev.data) + "<-" + data + "->" + (next == null ? null : next.data) + "]";
        }
    }
}
