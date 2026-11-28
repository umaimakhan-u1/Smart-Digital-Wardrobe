import java.util.ArrayList;

public class ClothingPriorityQueue {

    private ArrayList<ClothingItem> heap;

    public ClothingPriorityQueue() {
        heap = new ArrayList<>();
    }

    // Add clothing item to the heap
    public void insert(ClothingItem item) {

        heap.add(item);

        int current = heap.size() - 1;

        while (current > 0) {

            int parent = (current - 1) / 2;

            if (heap.get(current).getTimesWorn()
                    > heap.get(parent).getTimesWorn()) {

                ClothingItem temp = heap.get(current);
                heap.set(current, heap.get(parent));
                heap.set(parent, temp);

                current = parent;

            } else {
                break;
            }
        }
    }

    // Remove item with highest priority
    public ClothingItem removeHighestPriority() {

        if (heap.isEmpty()) {
            return null;
        }

        ClothingItem highest = heap.get(0);
        ClothingItem last = heap.remove(heap.size() - 1);

        if (!heap.isEmpty()) {

            heap.set(0, last);
            heapifyDown(0);
        }

        return highest;
    }

    private void heapifyDown(int current) {

        int size = heap.size();

        while (true) {

            int left = 2 * current + 1;
            int right = 2 * current + 2;
            int largest = current;

            if (left < size &&
                heap.get(left).getTimesWorn()
                > heap.get(largest).getTimesWorn()) {

                largest = left;
            }

            if (right < size &&
                heap.get(right).getTimesWorn()
                > heap.get(largest).getTimesWorn()) {

                largest = right;
            }

            if (largest == current) {
                break;
            }

            ClothingItem temp = heap.get(current);
            heap.set(current, heap.get(largest));
            heap.set(largest, temp);

            current = largest;
        }
    }

    public boolean isEmpty() {
        return heap.isEmpty();
    }
}
