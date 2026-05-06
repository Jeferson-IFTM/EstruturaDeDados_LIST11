package dev.Jeferson.datastructures.list;

public class MyLinkedLis<T> implements MyList <T> {

    private Node<T> head;
    private Node<T> tail;
    private int size = 0;

    private static class Node<T> {
        T elements;
        Node<T> next;

        Node(T elements) {
            this.elements = elements;
            this.next = null;
        }

        Node(T elements, Node<T> next) {
            this.elements = elements;
            this.next = next;
        }
    }

    @Override
    public int size(){
        return size;
    }

}
