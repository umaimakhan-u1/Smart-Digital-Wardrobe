public class ClothingBST {

    private class Node {
        ClothingItem item;
        Node left;
        Node right;

        Node(ClothingItem item) {
            this.item = item;
            left = null;
            right = null;
        }
    }

    private Node root;

    public ClothingBST() {
        root = null;
    }

    // Insert clothing item
    public void insert(ClothingItem item) {
        root = insertNode(root, item);
    }

    private Node insertNode(Node root, ClothingItem item) {

        if (root == null) {
            return new Node(item);
        }

        if (item.getId() < root.item.getId()) {
            root.left = insertNode(root.left, item);
        } else if (item.getId() > root.item.getId()) {
            root.right = insertNode(root.right, item);
        }

        return root;
    }

    // Search clothing by ID
    public ClothingItem search(int id) {
        return searchNode(root, id);
    }

    private ClothingItem searchNode(Node root, int id) {

        if (root == null) {
            return null;
        }

        if (root.item.getId() == id) {
            return root.item;
        }

        if (id < root.item.getId()) {
            return searchNode(root.left, id);
        }

        return searchNode(root.right, id);
    }

    // Clear the tree
    public void clear() {
        root = null;
    }
}
