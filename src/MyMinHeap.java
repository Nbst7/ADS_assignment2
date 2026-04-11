public class MyMinHeap<T extends Comparable<T>> {
    private MyArrayList<T> list;
    public MyMinHeap() {
        list = new MyArrayList<>();
    }
    private int parent(int i) { return (i - 1) / 2; }
    private int leftChild(int i) { return 2 * i + 1; }
    private int rightChild(int i) { return 2 * i + 2; }
    private void swap(int i, int j) {
        T temp = list.get(i);
        list.set(i, list.get(j));
        list.set(j, temp);
    }
    public void insert(T item) {
        list.addLast(item);
        int i = list.size() - 1;
        while (i > 0 && list.get(parent(i)).compareTo(list.get(i)) > 0) {
            swap(i, parent(i));
            i = parent(i);
        }
    }
    public T peek() {
        if (isEmpty()) throw new RuntimeException("Heap is empty");
        return list.get(0);
    }
    public T pop() {
        if (isEmpty()) throw new RuntimeException("Heap is empty");
        T min = list.get(0);
        list.set(0, list.get(list.size() - 1));
        list.removeLast();
        if (!isEmpty()) heapify(0);
        return min;
    }
    private void heapify(int i) {
        int left = leftChild(i);
        int right = rightChild(i);
        int smallest = i;
        if (left < list.size() && list.get(left).compareTo(list.get(smallest)) < 0)
            smallest = left;
        if (right < list.size() && list.get(right).compareTo(list.get(smallest)) < 0)
            smallest = right;
        if (smallest != i) {
            swap(i, smallest);
            heapify(smallest);
        }
    }
    public int size() { return list.size(); }
    public boolean isEmpty() { return list.size() == 0; }
    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder("[");
        for (int i = 0; i < list.size(); i++) {
            sb.append(list.get(i));
            if (i < list.size() - 1) sb.append(", ");
        }
        sb.append("]");
        return sb.toString();
    }
}