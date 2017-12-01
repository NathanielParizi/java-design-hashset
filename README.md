# Design HashSet in Java

Store distinct integer keys using an array of buckets. Each bucket holds a linked chain. The set accepts negative integers, zero, and positive integers. Adding a duplicate or removing an absent key leaves membership unchanged.

The example inserts 1 and 17. Both map to bucket 1 in the initial 16-bucket table. Checking the actual key while walking the chain lets the set remove 1 and preserve 17.

## Resizing

Mix the upper bits of the key into the lower bits, then mask with capacity minus one to select a bucket. Capacity is always a power of two. When adding a distinct key would take the load above 75%, double the array and redistribute existing nodes using the new mask. Growth stops at the maximum supported capacity of 2³⁰ buckets.

## Big O complexity

| Operation | Expected time with well-distributed keys | Worst-case time |
| --- | --- | --- |
| add | O(1) amortized | O(n) |
| contains or remove | O(1) | O(n) |

For n stored keys, a heavily collided bucket can contain all n nodes. A resize also costs linear time, but geometric growth spreads that cost across insertions. Storage is O(n + b) for b buckets. The bucket array retains its capacity after removals.

## Run

```sh
javac MyHashSet.java
java MyHashSet
```

Expected output

```text
false
true
```
