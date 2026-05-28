package dev.cerez;

import dev.cerez.collecion.LinkedListMine;
import dev.cerez.collecion.QueueListMine;

import java.util.Queue;
import java.util.Stack;

public class Main {
    public static void main(String[] args) {
        LinkedListMine<Integer> list = new LinkedListMine<>();
        list.add(1);
        list.add(2);
        list.add(3);
        list.add(4);
        Queue<Integer> queue = new QueueListMine<>();
        Stack <Integer> stack = new Stack<>();
        System.out.println(list);
        System.out.println(list.get(2));
        System.out.println(list.contains(2));
        System.out.println(list.remove(1));
        System.out.println(list.contains(2));
        System.out.println(list);
        list.add(1, 2);
        System.out.println(list);
        list.clear();
        list.add(8);
        list.add(9);
        System.out.println(list);
    }
}