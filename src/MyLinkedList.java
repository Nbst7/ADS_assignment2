import java.util.Iterator;

public class MyLinkedList<T> implements MyList<T> {
    private class MyNode {
        T data;
        MyNode next;
        MyNode prev;

        MyNode(T data) {
            this.data = data;
        }
    }
    private MyNode head;
    private MyNode tail;
    private int size;
    @Override
    public void add(T item) {
        addLast(item);
    }
    @Override
    public void addLast(T item) {
        MyNode newNode = new MyNode(item);
        if (head == null) {
            head = tail = newNode;
        } else {
            tail.next = newNode;
            newNode.prev = tail;
            tail = newNode;
        }
        size++;
    }
    @Override
    public void addFirst(T item) {
        MyNode newNode = new MyNode(item);
        if (head == null) {
            head = tail = newNode;
        } else {
            newNode.next = head;
            head.prev = newNode;
            head = newNode;
        }
        size++;
    }
    @Override
    public void add(int index, T item) {
        if (index < 0 || index > size) throw new IndexOutOfBoundsException();
        if (index == 0) { addFirst(item); return; }
        if (index == size) { addLast(item); return; }
        MyNode current = head;
        for (int i = 0; i < index; i++) current = current.next;
        MyNode newNode = new MyNode(item);
        newNode.prev = current.prev;
        newNode.next = current;
        current.prev.next = newNode;
        current.prev = newNode;
        size++;
    }
    @Override
    public T get(int index) {
        if (index < 0 || index >= size) throw new IndexOutOfBoundsException();
        MyNode current = head;
        for (int i = 0; i < index; i++) current = current.next;
        return current.data;
    }
    @Override
    public T getFirst() {
        if (head == null) throw new RuntimeException("List is empty");
        return head.data;
    }
    @Override
    public T getLast() {
        if (tail == null) throw new RuntimeException("List is empty");
        return tail.data;
    }
    @Override
    public void set(int index, T item) {
        if (index < 0 || index >= size) throw new IndexOutOfBoundsException();
        MyNode current = head;
        for (int i = 0; i < index; i++) current = current.next;
        current.data = item;
    }
    @Override
    public void remove(int index) {
        if (index < 0 || index >= size) throw new IndexOutOfBoundsException();
        if (index == 0) { removeFirst(); return; }
        if (index == size - 1) { removeLast(); return; }
        MyNode current = head;
        for (int i = 0; i < index; i++) current = current.next;
        current.prev.next = current.next;
        current.next.prev = current.prev;
        size--;
    }
    @Override
    public void removeFirst() {
        if (head == null) throw new RuntimeException("List is empty");
        head = head.next;
        if (head != null) head.prev = null;
        else tail = null;
        size--;
    }
    @Override
    public void removeLast() {
        if (tail == null) throw new RuntimeException("List is empty");
        tail = tail.prev;
        if (tail != null) tail.next = null;
        else head = null;
        size--;
    }
    @Override
    public int indexOf(Object obj) {
        MyNode current = head;
        int index = 0;
        while (current != null) {
            if (current.data.equals(obj)) return index;
            current = current.next;
            index++;
        }
        return -1;
    }
    @Override
    public int lastIndexOf(Object obj) {
        MyNode current = tail;
        int index = size - 1;
        while (current != null) {
            if (current.data.equals(obj)) return index;
            current = current.prev;
            index--;
        }
        return -1;
    }
    @Override
    public boolean exists(Object obj) {
        return indexOf(obj) != -1;
    }
    @Override
    public void clear() {
        head = null;
        tail = null;
        size = 0;
    }
    @Override
    public Object[] toArray() {
        Object[] arr = new Object[size];
        MyNode current = head;
        int i = 0;
        while (current != null) {
            arr[i++] = current.data;
            current = current.next;
        }
        return arr;
    }
    @Override
    @SuppressWarnings("unchecked")
    public void sort() {
        if (size <= 1) return;
        MyNode current = head;
        while (current != null) {
            MyNode nextNode = current.next;
            while (nextNode != null) {
                Comparable<T> a = (Comparable<T>) current.data;
                if (a.compareTo(nextNode.data) > 0) {
                    T temp = current.data;
                    current.data = nextNode.data;
                    nextNode.data = temp;
                }
                nextNode = nextNode.next;
            }
            current = current.next;
        }
    }
    @Override
    public int size() {
        return size;
    }
    @Override
    public Iterator<T> iterator() {
        return new Iterator<T>() {
            MyNode current = head;

            public boolean hasNext() {
                return current != null;
            }
            public T next() {
                if (!hasNext()) throw new java.util.NoSuchElementException();
                T data = current.data;
                current = current.next;
                return data;
            }
        };
    }
    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder("[");
        MyNode current = head;
        while (current != null) {
            sb.append(current.data);
            if (current.next != null) sb.append(", ");
            current = current.next;
        }
        sb.append("]");
        return sb.toString();
    }
}