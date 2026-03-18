import java.util.*;

class MyHashSet<E> {

    private static class Entry<E> {

        E key;

        Entry<E> next;

        Entry(E key) {

            this.key = key;

        }

    }

    private Entry<E>[] table;

    private int size;

    private static final int INITIAL_CAPACITY = 16;

    @SuppressWarnings("unchecked")

    public MyHashSet() {

        table = new Entry[INITIAL_CAPACITY];

        size = 0;

    }

    private int hash(E key) {

        return key == null ? 0 : Math.abs(key.hashCode()) % table.length;

    }

    public boolean add(E e) {

        int index = hash(e);

        Entry<E> entry = table[index];

        while (entry != null) {

            if (Objects.equals(entry.key, e)) {

                return false;

            }

            entry = entry.next;

        }

        Entry<E> newEntry = new Entry<>(e);

        newEntry.next = table[index];

        table[index] = newEntry;

        size++;

        return true;

    }

    public boolean contains(E e) {

        int index = hash(e);

        Entry<E> entry = table[index];

        while (entry != null) {

            if (Objects.equals(entry.key, e)) {

                return true;

            }

            entry = entry.next;

        }

        return false;

    }

    public boolean remove(E e) {

        int index = hash(e);

        Entry<E> entry = table[index];

        Entry<E> prev = null;

        while (entry != null) {

            if (Objects.equals(entry.key, e)) {

                if (prev == null) {

                    table[index] = entry.next;

                } else {

                    prev.next = entry.next;

                }

                size--;

                return true;

            }

            prev = entry;

            entry = entry.next;

        }

        return false;

    }

    public int size() {

        return size;

    }

}

public class HashSetImpl {

    public static void main(String[] args) {

        MyHashSet<String> set = new MyHashSet<>();

        set.add("a");

        set.add("b");

        System.out.println(set.contains("a")); // true

        System.out.println(set.add("a")); // false

        set.remove("a");

        System.out.println(set.contains("a")); // false

        System.out.println(set.size()); // 1

    }

}