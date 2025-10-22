package manager;

import model.Task;

class Node {
    private final Task data;
    private Node next = null;
    private Node prev = null;

    protected Node(Task task) {
        this.data = task;
    }

    protected Node(Task task, Node node) {
        this.data = task;
        this.prev = node;
    }

    public Task getData() {
        return data;
    }

    public Node getNext() {
        return next;
    }

    protected void setNext(Node next) {
        this.next = next;
    }

    public Node getPrev() {
        return prev;
    }

    protected void setPrev(Node prev) {
        this.prev = prev;
    }
}
