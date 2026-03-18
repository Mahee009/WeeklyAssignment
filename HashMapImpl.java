import java.util.*;

class MyHashMap<K, V> {

    private static class Entry<K, V> {

        K key;

        V value;

        Entry<K, V> next;

        Entry(K key, V value) {

            this.key = key;

            this.value = value;

        }

    }

    private Entry<K, V>[] table;

    private int size;

    private static final int INITIAL_CAPACITY = 16;

    @SuppressWarnings("unchecked")

    public MyHashMap() {

        table = new Entry[INITIAL_CAPACITY];

        size = 0;

    }

    private int hash(K key) {

        return key == null ? 0 : Math.abs(key.hashCode()) % table.length;

    }

    public void put(K key, V value) {

        int index = hash(key);

        Entry<K, V> entry = table[index];

        while (entry != null) {

            if (Objects.equals(entry.key, key)) {

                entry.value = value;

                return;

            }

            entry = entry.next;

        }

        Entry<K, V> newEntry = new Entry<>(key, value);

        newEntry.next = table[index];

        table[index] = newEntry;

        size++;

    }

    public V get(K key) {

        int index = hash(key);

        Entry<K, V> entry = table[index];

        while (entry != null) {

            if (Objects.equals(entry.key, key)) {

                return entry.value;

            }

            entry = entry.next;

        }

        return null;

    }

    public void remove(K key) {

        int index = hash(key);

        Entry<K, V> entry = table[index];

        Entry<K, V> prev = null;

        while (entry != null) {

            if (Objects.equals(entry.key, key)) {

                if (prev == null) {

                    table[index] = entry.next;

                } else {

                    prev.next = entry.next;

                }

                size--;

                return;

            }

            prev = entry;

            entry = entry.next;

        }

    }

    public int size() {

        return size;

    }

}

public class HashMapImpl {

    public static void main(String[] args) {

        MyHashMap<String, Integer> map = new MyHashMap<>();

        map.put("a", 1);

        map.put("b", 2);

        System.out.println(map.get("a")); // 1

        map.put("a", 3);

        System.out.println(map.get("a")); // 3

        map.remove("a");

        System.out.println(map.get("a")); // null

        System.out.println(map.size()); // 1

    }

}