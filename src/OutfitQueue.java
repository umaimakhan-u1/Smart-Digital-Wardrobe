import java.util.ArrayList;

public class OutfitQueue {

    private class Node {
        String outfit;
        Node next;

        Node(String outfit) {
            this.outfit = outfit;
            this.next = null;
        }
    }

    private Node front;
    private Node rear;
    private int size;

    public OutfitQueue() {
        front = null;
        rear = null;
        size = 0;
    }

    public void enqueue(String outfit) {
        Node newNode = new Node(outfit);

        if (rear == null) {
            front = newNode;
            rear = newNode;
        } else {
            rear.next = newNode;
            rear = newNode;
        }

        size++;
    }

    public String dequeue() {
        if (isEmpty()) {
            return null;
        }

        String outfit = front.outfit;
        front = front.next;

        if (front == null) {
            rear = null;
        }

        size--;
        return outfit;
    }

    public String peek() {
        if (isEmpty()) {
            return null;
        }

        return front.outfit;
    }

    public ArrayList<String> getAllOutfits() {
        ArrayList<String> outfits = new ArrayList<>();
        Node current = front;

        while (current != null) {
            outfits.add(current.outfit);
            current = current.next;
        }

        return outfits;
    }

    public boolean isEmpty() {
        return front == null;
    }

    public int size() {
        return size;
    }
}
