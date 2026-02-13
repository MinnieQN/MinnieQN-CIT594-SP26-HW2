/**
 * This class represents an implementation of a Hash Table that uses a Binary Search Tree (BST) for collision resolution.
 * The class manages an underlying array of buckets, where each bucket acts as a pointer to 
 * a BST (or null if empty). It is designed to store generic objects that implement the 
 * Comparable interface, allowing the internal BSTs to maintain sorted order for efficient 
 * searching and removal.
 * 
 * - Utilize Object.hashCode() to determine the initial bucket index.
 * - Handle negative hash codes to ensure indices fall within the array's positive bounds.
 * - Manage BST buckets to maintain valid tree properties during insertion and deletion.
 * * @param <T>: the type of the data stored in this HashTable, which must be extend Comparable.
 */
public class MyHashTable <T extends Comparable<T>>{
    /**
     * private variables
     * @param buckets: an array of buckets, where each bucket contains either MyTree object or null if it is empty
     * @param capacity: total number of buckets in your hash table, initialized to 701 by default
     * @param size: number of items currently stored in your hash table
     */
    private MyTree<T>[] buckets;
    private int capacity;
    private int size;
    
    /**
     * Standard Constructor
     * Capacity initialized to 701 by default
     */
    public MyHashTable() {
        this(701);
    }

    /**
     * Alternative Constructor
     * Initialize the hash table with a specified capacity
     * @param capacity
     */
    public MyHashTable(int capacity) {
        this.buckets = new MyTree[capacity];
        this.capacity = capacity;
        this.size = 0;
    }

    // class methods

    /**
     * Insert an item if it is not yet present in the hash table
     * @param item
     * @return a pointer to the Node where the item is now stored
     * @throw IllegalArgumentException if the given item is null 
     */
    public MyNode<T> add(T item) {
        // check item
        if (item == null) {
            throw new IllegalArgumentException("The given item is null.");
        } 

        // get the bucket using hashCode()
        // use modulo to ensure the range is within the scope of array
        int bucket = (item.hashCode() & 0x7fffffff) % this.capacity;

        // check bucket
        if (this.buckets[bucket] == null) {
            this.buckets[bucket] = new MyTree<T>();
        }

        // track if size has changed due to possible duplicates
        int oldSize = this.buckets[bucket].getSize();
        // MyTree inset method
        MyNode<T> result = this.buckets[bucket].insert(item);
        // check whether the size of tree has changed
        int newSize = this.buckets[bucket].getSize();

        if (oldSize != newSize) {
            this.size++;
        }

        return result;
    }

    /**
     * Check whether a data exists in this hash table
     * @param item
     * @return a pointer to the Node where the given item is stored 
     *         null if the item is not present
     * @throw IllegalArgumentException if the given item is null 
     */
    public MyNode<T> contains(T item) {
        // check item
        if (item == null) {
            throw new IllegalArgumentException("The given item is null.");
        } 

        // get the bucket using hashCode()
        // use modulo to ensure the range is within the scope of array
        int bucket = (item.hashCode() & 0x7fffffff) % this.capacity;

        // check this bucket
        if (this.buckets[bucket] == null) {
            return null;
        }

        // MyTree contains method handled 
        return this.buckets[bucket].contains(item);
    }

    /**
     * Remove a data from the hash table
     * @param item
     * @return true if this hash table contained the element and removed
     *         false if it did not
     * @throw IllegalArgumentException if the given item is null 
     */
    public boolean remove(T item) {
        // check item
        if (item == null) {
            throw new IllegalArgumentException("The given item is null.");
        } 

        // get the bucket using hashCode()
        // use modulo to ensure the range is within the scope of array
        int bucket = (item.hashCode() & 0x7fffffff) % this.capacity;

        // check this bucket
        if (this.buckets[bucket] == null) {
            return false;
        }

        // use MyTree remove() method
        boolean removed =  this.buckets[bucket].remove(item);
        if (removed) {
            this.size --;   // decrement size if successfully removed
        }

        return removed;
    }

    /**
     * Check if the hash table is empty
     * @return true if the hashTable contains no items
     *         false otherwise
     */
    public boolean isEmpty() {
        return this.size == 0;
    }

    /**
     * Get the number of stored items in this hash table
     * @return the number of stored items in this hash table
     */
    public int size() {
        return this.size;
    }

    /**
     * Empty the hash table
     */
    public void clear() {
        // loop the buckets
        for (int i = 0; i < this.buckets.length; ++i) {
            this.buckets[i] = null;
        }
        this.size = 0;  // reset the size
    }
    
    /**
     * The main method serves as a test driver to demonstrate the functionality 
     * of the MyHashTable implementation. 
     * It performs the following operations:
     *  - Instantiates a new MyHashTable to store String objects.
     *  - Inserts at least 5 Strings and print the results.
     *  - Print the results of 
     *       -	size()
     *       -	contains() on an existing AND missing item
     *  - Insert an item that already exists and print the result
     *  - Remove an item and print the result
     *  - Remove the same item again and print the result
     * @param args Command line arguments
     */
    public static void main (String[] args) {
        MyHashTable<String> mht = new MyHashTable<>();

        // insert 5 strings and print results
        System.out.println("Adding 'Pig': " + mht.add("Pig"));
        System.out.println("Adding 'Dog': " + mht.add("Dog"));
        System.out.println("Adding 'Cat': " + mht.add("Cat"));
        System.out.println("Adding 'Goat': " + mht.add("Goat"));
        System.out.println("Adding 'Cow': " + mht.add("Cow"));

        // print size
        System.out.println("\nSize: " + mht.size());
        
        // contains on missing item
        System.out.println("Contains 'Horse': " + mht.contains("Horse"));
        
        // contains on existing item
        System.out.println("Contains 'Pig': " + mht.contains("Pig"));

        // insert duplicate
        System.out.println("\nAdding 'Cat' again: " + mht.add("Cat"));
        System.out.println("Size after duplicate add: " + mht.size());
        
        // remove existing item
        System.out.println("\nRemoving 'Pig': " + mht.remove("Pig"));
        
        // remove same item again
        System.out.println("Removing 'Pig' again: " + mht.remove("Pig"));
    }
}