public class UndoStack {

    private class Node {
        ClothingItem item;
        Node next;

        Node(ClothingItem item) {
            this.item = item;
            this.next = null;
        }
    }

    private Node top;

    public UndoStack() {
        top = null;
    }

    // Add a deleted item to the top of the stack
    public void push(ClothingItem item) {
        Node newNode = new Node(item);
        newNode.next = top;
        top = newNode;
    }

    // Remove and return the most recently deleted item
    public ClothingItem pop() {
        if (isEmpty()) {
            return null;
        }

        ClothingItem item = top.item;
        top = top.next;

        return item;
    }

    public boolean isEmpty() {
        return top == null;
    }
}