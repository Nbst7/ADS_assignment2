import java.util.Iterator;
public class MyArrayList<T> implements MyList<T> {
    private Object[] data;
    private int size;

    public MyArrayList() {
        data = new Object[10];
        size = 0;
    }
    @Override
    public int size() {
        return size;
    }
    private void resize() {
        Object[] newData = new Object[data.length * 2];
        for (int i = 0; i < size; i++) {
            newData[i] = data[i];
        }
        data = newData;
    }
    @Override
    public void add(T item) {
        if (size == data.length) resize();
        data[size++] = item;
    }
    @Override
    public void add(int index, T item) {
        if (index < 0 || index > size) throw new IndexOutOfBoundsException();
        if (size == data.length) resize();
        for (int i = size; i > index; i--) {
            data[i] = data[i - 1];
        }
        data[index] = item;
        size++;
    }
    @Override
    public void addFirst(T item) {
        add(0, item);
    }
    @Override
    public void addLast(T item) {
        add(item);
    }
    @Override
    @SuppressWarnings("unchecked")
    public T get(int index) {
        if (index < 0 || index >= size) throw new IndexOutOfBoundsException();
        return (T) data[index];
    }
    @Override
    public void set(int index, T item) {
        if (index < 0 || index >= size) throw new IndexOutOfBoundsException();
        data[index] = item;
    }
    @Override
    public T getFirst() {
        return get(0);
    }
    @Override
    public T getLast() {
        return get(size - 1);
    }
    @Override
    public void remove(int index) {
        if (index < 0 || index >= size) throw new IndexOutOfBoundsException();
        for (int i = index; i < size - 1; i++) {
            data[i] = data[i + 1];
        }
        data[--size] = null;
    }
    @Override
    public void removeFirst() {
        remove(0);
    }
    @Override
    public void removeLast() {
        if (size == 0) throw new IndexOutOfBoundsException();
        data[--size] = null;
    }
    @Override
    public int indexOf(Object obj) {
        for (int i = 0; i < size; i++) {
            if (data[i] != null && data[i].equals(obj)) return i;
        }
        return -1;
    }
    @Override
    public int lastIndexOf(Object obj) {
        for (int i = size - 1; i >= 0; i--) {
            if (data[i] != null && data[i].equals(obj)) return i;
        }
        return -1;
    }
    @Override
    public boolean exists(Object obj) {
        return indexOf(obj) != -1;
    }
    @Override
    public void clear() {
        for (int i = 0; i < size; i++) data[i] = null;
        size = 0;
    }
    @Override
    public Object[] toArray() {
        Object[] result = new Object[size];
        for (int i = 0; i < size; i++) result[i] = data[i];
        return result;
    }
    @Override
    @SuppressWarnings("unchecked")
    public void sort() {
        for (int i = 0; i < size - 1; i++) {
            for (int j = i + 1; j < size; j++) {
                Comparable<Object> a = (Comparable<Object>) data[i];
                Comparable<Object> b = (Comparable<Object>) data[j];
                if (a.compareTo(b) > 0) {
                    Object temp = data[i];
                    data[i] = data[j];
                    data[j] = temp;
                }
            }
        }
    }
    @Override
    public Iterator<T> iterator() {
        return new Iterator<T>() {
            private int index = 0;

            public boolean hasNext() {
                return index < size;
            }
            @SuppressWarnings("unchecked")
            public T next() {
                if (!hasNext()) throw new java.util.NoSuchElementException();
                return (T) data[index++];
            }
        };
    }
    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder("[");
        for (int i = 0; i < size; i++) {
            sb.append(data[i]);
            if (i < size - 1) sb.append(", ");
        }
        sb.append("]");
        return sb.toString();
    }
}