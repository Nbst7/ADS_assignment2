import java.util.Scanner;

public class Main {
    static Scanner input = new Scanner(System.in);
    public static void main(String[] args) {
        // TEST MyArrayList
        System.out.println("MyArrayList");
        MyArrayList<Integer> arrayList = new MyArrayList<>();
        while (true) {
            System.out.print("Enter num to add (0 to stop): ");
            int num = input.nextInt();
            if (num == 0) break;
            arrayList.add(num);
        }
        System.out.print("List: ");
        for (int x : arrayList) System.out.print(x + " ");
        System.out.println();
        System.out.print("addFirst() - enter num: ");
        arrayList.addFirst(input.nextInt());
        System.out.println("After addFirst(): " + arrayList.getFirst());
        System.out.print("addLast() - enter num: ");
        arrayList.addLast(input.nextInt());
        System.out.println("After addLast(): " + arrayList.getLast());
        System.out.print("add(index, item) - enter index: ");
        int addIndex = input.nextInt();
        System.out.print("enter item: ");
        int addItem = input.nextInt();
        arrayList.add(addIndex, addItem);
        System.out.println("After add(" + addIndex + ", " + addItem + "), get(" + addIndex + "): " + arrayList.get(addIndex));
        System.out.print("List: ");
        for (int x : arrayList) System.out.print(x + " ");
        System.out.println();
        System.out.print("set(index, item) - enter index: ");
        int setIndex = input.nextInt();
        System.out.print("enter item: ");
        int setItem = input.nextInt();
        arrayList.set(setIndex, setItem);
        System.out.println("After set(" + setIndex + ", " + setItem + "), get(" + setIndex + "): " + arrayList.get(setIndex));
        System.out.print("indexOf() - enter num: ");
        int indexOfNum = input.nextInt();
        System.out.println("indexOf(" + indexOfNum + "): " + arrayList.indexOf(indexOfNum));
        System.out.print("lastIndexOf() - enter num: ");
        int lastIndexOfNum = input.nextInt();
        System.out.println("lastIndexOf(" + lastIndexOfNum + "): " + arrayList.lastIndexOf(lastIndexOfNum));
        System.out.print("exists() - enter num: ");
        int existsNum = input.nextInt();
        System.out.println("exists(" + existsNum + "): " + arrayList.exists(existsNum));
        System.out.println("size: " + arrayList.size());
        arrayList.removeFirst();
        System.out.println("After removeFirst(), getFirst: " + arrayList.getFirst());
        arrayList.removeLast();
        System.out.println("After removeLast(), getLast: " + arrayList.getLast());
        System.out.print("remove(index) - enter index: ");
        int removeIndex = input.nextInt();
        arrayList.remove(removeIndex);
        System.out.print("After remove(" + removeIndex + "): ");
        for (int x : arrayList) System.out.print(x + " ");
        System.out.println();
        arrayList.sort();
        System.out.print("After sort(): ");
        for (int x : arrayList) System.out.print(x + " ");
        System.out.println();
        Object[] arr = arrayList.toArray();
        System.out.print("toArray(): ");
        for (Object o : arr) System.out.print(o + " ");
        System.out.println();
        arrayList.clear();
        System.out.println("After clear(), size: " + arrayList.size());
        for (int x : arrayList) System.out.print(x + " ");
        // TEST MyLinkedList
        System.out.println("\n===== MyLinkedList =====");
        MyLinkedList<Integer> linkedList = new MyLinkedList<>();
        while (true) {
            System.out.print("Enter num to add (0 to stop): ");
            int num = input.nextInt();
            if (num == 0) break;
            linkedList.add(num);
        }
        System.out.print("List: ");
        for (int x : linkedList) System.out.print(x + " ");
        System.out.println();
        System.out.print("addFirst() - enter num: ");
        linkedList.addFirst(input.nextInt());
        System.out.println("After addFirst(): " + linkedList.getFirst());
        System.out.print("addLast() - enter num: ");
        linkedList.addLast(input.nextInt());
        System.out.println("After addLast(): " + linkedList.getLast());
        System.out.print("add(index, item) - enter index: ");
        int llAddIndex = input.nextInt();
        System.out.print("enter item: ");
        int llAddItem = input.nextInt();
        linkedList.add(llAddIndex, llAddItem);
        System.out.println("After add(" + llAddIndex + ", " + llAddItem + "), get(" + llAddIndex + "): " + linkedList.get(llAddIndex));
        System.out.print("set(index, item) - enter index: ");
        int llSetIndex = input.nextInt();
        System.out.print("enter item: ");
        int llSetItem = input.nextInt();
        linkedList.set(llSetIndex, llSetItem);
        System.out.println("After set(" + llSetIndex + ", " + llSetItem + "), get(" + llSetIndex + "): " + linkedList.get(llSetIndex));
        System.out.print("indexOf() - enter num: ");
        int llIndexOfNum = input.nextInt();
        System.out.println("indexOf(" + llIndexOfNum + "): " + linkedList.indexOf(llIndexOfNum));
        System.out.print("lastIndexOf() - enter num: ");
        int llLastIndexOfNum = input.nextInt();
        System.out.println("lastIndexOf(" + llLastIndexOfNum + "): " + linkedList.lastIndexOf(llLastIndexOfNum));
        System.out.print("exists() - enter num: ");
        int llExistsNum = input.nextInt();
        System.out.println("exists(" + llExistsNum + "): " + linkedList.exists(llExistsNum));
        System.out.println("size: " + linkedList.size());
        linkedList.removeFirst();
        System.out.println("After removeFirst(), getFirst: " + linkedList.getFirst());
        linkedList.removeLast();
        System.out.println("After removeLast(), getLast: " + linkedList.getLast());
        System.out.print("remove(index) - enter index: ");
        int llRemoveIndex = input.nextInt();
        linkedList.remove(llRemoveIndex);
        System.out.print("After remove(" + llRemoveIndex + "): ");
        for (int x : linkedList) System.out.print(x + " ");
        System.out.println();
        linkedList.sort();
        System.out.print("After sort(): ");
        for (int x : linkedList) System.out.print(x + " ");
        System.out.println();
        Object[] arr2 = linkedList.toArray();
        System.out.print("toArray(): ");
        for (Object o : arr2) System.out.print(o + " ");
        System.out.println();
        linkedList.clear();
        System.out.println("After clear(), size: " + linkedList.size());
        for (int x : linkedList) System.out.print(x + " ");
        // TEST MyStack
        System.out.println("\n===== MyStack =====");
        MyStack<Integer> stack = new MyStack<>();
        while (true) {
            System.out.print("push() - enter num (0 to stop): ");
            int num = input.nextInt();
            if (num == 0) break;
            stack.push(num);
        }
        System.out.println("peek(): " + stack.peek());
        System.out.println("pop(): " + stack.pop());
        System.out.println("pop(): " + stack.pop());
        System.out.println("size(): " + stack.size());
        System.out.println("isEmpty(): " + stack.isEmpty());
        // TEST MyQueue
        System.out.println("\n===== MyQueue =====");
        MyQueue<Integer> queue = new MyQueue<>();
        while (true) {
            System.out.print("enqueue() - enter num (0 to stop): ");
            int num = input.nextInt();
            if (num == 0) break;
            queue.enqueue(num);
        }
        System.out.println("peek(): " + queue.peek());
        System.out.println("dequeue(): " + queue.dequeue());
        System.out.println("dequeue(): " + queue.dequeue());
        System.out.println("size(): " + queue.size());
        System.out.println("isEmpty(): " + queue.isEmpty());
        // TEST MyMinHeap
        System.out.println("\n===== MyMinHeap =====");
        MyMinHeap<Integer> heap = new MyMinHeap<>();
        while (true) {
            System.out.print("insert() - enter num (0 to stop): ");
            int num = input.nextInt();
            if (num == 0) break;
            heap.insert(num);
        }
        System.out.println("peek() (min): " + heap.peek());
        System.out.println("pop() (min): " + heap.pop());
        System.out.println("pop() (min): " + heap.pop());
        System.out.println("pop() (min): " + heap.pop());
        System.out.println("size(): " + heap.size());
        System.out.println("isEmpty(): " + heap.isEmpty());
        for (int x : arrayList) System.out.print(x + " ");
        System.out.println();
        for (int x : linkedList) System.out.print(x + " ");
        System.out.println();
        System.out.println("queue" + queue);
        System.out.println("stack" + stack);
        System.out.println("heap" + heap);
        input.close();
    }
}