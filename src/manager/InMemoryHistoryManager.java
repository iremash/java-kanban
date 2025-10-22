package manager;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import model.Task;

public class InMemoryHistoryManager implements HistoryManager {
    private final Map<Integer, Node> nodeMap = new HashMap<>();
    private final HistoryList historyList = new HistoryList();

    @Override
    public void add(Task task) {
        nodeMap.put(task.getId(), historyList.linkLast(task));
    }

    @Override
    public void remove(int id) {
        if (nodeExists(id)) {
            removeNode(nodeMap.get(id));
        }
    }

    public boolean nodeExists(int id) {
        return nodeMap.containsKey(id);
    }

    @Override
    public List<Task> getHistory() {
        return historyList.getTasks();
    }

    public void removeNode(Node node) {
        Node prev = node.getPrev();
        Node next = node.getNext();
        if (prev == null && next != null) {
            next.setPrev(null);
            historyList.setHead(next);
        } else if (prev != null && next == null) {
            prev.setNext(null);
        } else if (prev != null) {
            prev.setNext(next);
            next.setPrev(prev);
        } else {
            historyList.setHead(null);
        }
    }

    private static class HistoryList {
        private Node head = null;
        private Node tail = null;

        public Node linkLast(Task task) {
            Node returnNode;
            if (head == null) {
                head = new Node(task);
                returnNode = head;
            } else if (tail == null) {
                tail = new Node(task, head);
                head.setNext(tail);
                returnNode = tail;
            } else {
                tail = new Node(task, tail);
                tail.getPrev().setNext(tail);
                returnNode = tail;
            }
            return returnNode;
        }

        public List<Task> getTasks() {
            List<Task> history = new ArrayList<>();
            if (head != null) {
                Node currentNode = head;
                while (currentNode != tail) {
                    history.add(currentNode.getData());
                    currentNode = currentNode.getNext();
                }
                if (tail != null) {
                    history.add(tail.getData());
                }
            }
            return history;
        }

        public void setHead(Node node) {
            head = node;
            if (head != null && head.getNext() == null) {
                setTail(null);
            }
        }

        public void setTail(Node node) {
            tail = node;
        }
    }
}
