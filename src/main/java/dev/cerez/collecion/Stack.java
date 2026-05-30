package dev.cerez.collecion;

import java.util.List;

public interface Stack<T> extends List<T> {

    void push(T object);

    T peek();

    T pop();
}
