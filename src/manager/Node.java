package manager;

import model.Task;

public class Node {
    private final Task data;
    private Node next = null;
    private Node prev = null;

    public Node(Task task) {
        this.data = task;
    }

    public Node(Task task, Node node) {
        this.data = task;
        this.prev = node;
    }

    public Task getData() {
        return data;
    }

    public Node getNext() {
        return next;
    }

    public void setNext(Node next) {
        this.next = next;
    }

    public Node getPrev() {
        return prev;
    }

    public void setPrev(Node prev) {
        this.prev = prev;
    }
}
