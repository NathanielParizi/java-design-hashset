public final class MyHashSet {
    private static final class Node {
        final int key;
        Node next;

        Node(int key, Node next) {
            this.key = key;
            this.next = next;
        }
    }

    private Node[] buckets = new Node[16];
    private long size;

    private static int index(int key, int capacity) {
        int hash = key ^ (key >>> 16);
        return hash & (capacity - 1);
    }

    public boolean contains(int key) {
        for (Node node = buckets[index(key, buckets.length)]; node != null; node = node.next) {
            if (node.key == key) return true;
        }
        return false;
    }

    public void add(int key) {
        if (contains(key)) return;
        if (size >= buckets.length - buckets.length / 4 && buckets.length < (1 << 30)) {
            grow();
        }
        int slot = index(key, buckets.length);
        buckets[slot] = new Node(key, buckets[slot]);
        size++;
    }

    public void remove(int key) {
        int slot = index(key, buckets.length);
        Node previous = null;
        for (Node node = buckets[slot]; node != null; node = node.next) {
            if (node.key == key) {
                if (previous == null) buckets[slot] = node.next;
                else previous.next = node.next;
                size--;
                return;
            }
            previous = node;
        }
    }

    private void grow() {
        Node[] larger = new Node[buckets.length * 2];
        for (Node head : buckets) {
            while (head != null) {
                Node next = head.next;
                int slot = index(head.key, larger.length);
                head.next = larger[slot];
                larger[slot] = head;
                head = next;
            }
        }
        buckets = larger;
    }

    public static void main(String[] args) {
        MyHashSet set = new MyHashSet();
        set.add(1);
        set.add(17);
        set.add(1);
        set.remove(1);
        System.out.println(set.contains(1));
        System.out.println(set.contains(17));
    }
}
