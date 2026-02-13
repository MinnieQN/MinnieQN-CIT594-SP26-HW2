/**
 * Comprehensive Edge Case Tests for MyHashTable
 */
public class EdgeCaseTests {
    
    private static int testsPassed = 0;
    private static int testsFailed = 0;
    
    public static void main(String[] args) {
        System.out.println("Running Comprehensive Edge Case Tests...\n");
        
        // ========== EMPTY TABLE TESTS ==========
        testContainsOnEmptyTable();
        testRemoveOnEmptyTable();
        testSizeOnEmptyTable();
        testIsEmptyOnEmptyTable();
        testClearOnEmptyTable();
        
        // ========== NULL HANDLING TESTS ==========
        testAddNull();
        testContainsNull();
        testRemoveNull();
        
        // ========== SINGLE ITEM TESTS ==========
        testAddRemoveSingleItem();
        testContainsSingleItem();
        testClearSingleItem();
        
        // ========== DUPLICATE TESTS ==========
        testAddDuplicateMultipleTimes();
        testAddDuplicateAfterRemove();
        
        // ========== REMOVE EDGE CASES ==========
        testRemoveNonExistentItem();
        testRemoveFromEmptyBucket();
        testRemoveLastItemFromBucket();
        testRemoveMiddleItemFromBucket();
        testRemoveRootFromBucket();
        testRemoveLeafNode();
        testRemoveNodeWithOneChild();
        testRemoveNodeWithTwoChildren();
        
        // ========== COLLISION HANDLING TESTS ==========
        testMultipleCollisions();
        testRemoveWithCollisions();
        testContainsWithCollisions();
        
        // ========== SIZE TRACKING TESTS ==========
        testSizeAfterMultipleOperations();
        testSizeWithDuplicates();
        testSizeAfterClearAndReuse();
        
        // ========== LARGE DATA TESTS ==========
        testManyItems();
        testManyItemsSameBucket();
        
        // ========== BOUNDARY TESTS ==========
        testCustomCapacity();
        testSmallCapacity();
        testSingleBucketCapacity();
        
        // ========== REUSE AFTER CLEAR ==========
        testReuseAfterClear();
        testMultipleClearOperations();
        
        // ========== INTEGER HASH COLLISIONS ==========
        testIntegerCollisions();
        testNegativeHashCodes();
        testExtremeNegativeHash();
        
        // ========== ORDERING TESTS (BST property) ==========
        testBSTOrderingMaintained();
        testBSTOrderingAfterRemoval();
        
        // Print Results
        System.out.println("\n========================================");
        System.out.println("Tests Passed: " + testsPassed);
        System.out.println("Tests Failed: " + testsFailed);
        System.out.println("========================================");
        
        if (testsFailed == 0) {
            System.out.println("All edge case tests passed!");
        } else {
            System.out.println("Some tests failed!");
        }
    }
    
    // ========== EMPTY TABLE TESTS ==========
    
    public static void testContainsOnEmptyTable() {
        MyHashTable<String> table = new MyHashTable<>();
        MyNode<String> result = table.contains("Apple");
        assertTrue(result == null, "contains on empty table should return null");
    }
    
    public static void testRemoveOnEmptyTable() {
        MyHashTable<String> table = new MyHashTable<>();
        boolean result = table.remove("Apple");
        assertFalse(result, "remove on empty table should return false");
        assertEquals(0, table.size(), "size should remain 0");
    }
    
    public static void testSizeOnEmptyTable() {
        MyHashTable<String> table = new MyHashTable<>();
        assertEquals(0, table.size(), "empty table size should be 0");
    }
    
    public static void testIsEmptyOnEmptyTable() {
        MyHashTable<String> table = new MyHashTable<>();
        assertTrue(table.isEmpty(), "empty table should return true for isEmpty");
    }
    
    public static void testClearOnEmptyTable() {
        MyHashTable<String> table = new MyHashTable<>();
        table.clear();
        assertEquals(0, table.size(), "clear on empty table should keep size 0");
        assertTrue(table.isEmpty(), "table should still be empty");
    }
    
    // ========== NULL HANDLING TESTS ==========
    
    public static void testAddNull() {
        MyHashTable<String> table = new MyHashTable<>();
        try {
            table.add(null);
            fail("add(null) should throw IllegalArgumentException");
        } catch (IllegalArgumentException e) {
            pass("add(null) correctly threw IllegalArgumentException");
        }
    }
    
    public static void testContainsNull() {
        MyHashTable<String> table = new MyHashTable<>();
        table.add("Apple");
        try {
            table.contains(null);
            fail("contains(null) should throw IllegalArgumentException");
        } catch (IllegalArgumentException e) {
            pass("contains(null) correctly threw IllegalArgumentException");
        }
    }
    
    public static void testRemoveNull() {
        MyHashTable<String> table = new MyHashTable<>();
        table.add("Apple");
        try {
            table.remove(null);
            fail("remove(null) should throw IllegalArgumentException");
        } catch (IllegalArgumentException e) {
            pass("remove(null) correctly threw IllegalArgumentException");
        }
    }
    
    // ========== SINGLE ITEM TESTS ==========
    
    public static void testAddRemoveSingleItem() {
        MyHashTable<String> table = new MyHashTable<>();
        table.add("Apple");
        table.remove("Apple");
        
        assertEquals(0, table.size(), "size should be 0 after removing single item");
        assertTrue(table.isEmpty(), "table should be empty");
        assertTrue(table.contains("Apple") == null, "item should not exist");
    }
    
    public static void testContainsSingleItem() {
        MyHashTable<String> table = new MyHashTable<>();
        table.add("Apple");
        
        MyNode<String> found = table.contains("Apple");
        assertTrue(found != null, "should find the single item");
        assertEquals("Apple", found.getItem(), "found item should match");
    }
    
    public static void testClearSingleItem() {
        MyHashTable<String> table = new MyHashTable<>();
        table.add("Apple");
        table.clear();
        
        assertEquals(0, table.size(), "size should be 0 after clear");
        assertTrue(table.contains("Apple") == null, "item should not exist after clear");
    }
    
    // ========== DUPLICATE TESTS ==========
    
    public static void testAddDuplicateMultipleTimes() {
        MyHashTable<String> table = new MyHashTable<>();
        
        MyNode<String> n1 = table.add("Apple");
        MyNode<String> n2 = table.add("Apple");
        MyNode<String> n3 = table.add("Apple");
        
        assertEquals(1, table.size(), "size should be 1 after multiple duplicate adds");
        assertTrue(n1 == n2 && n2 == n3, "all adds should return same node");
    }
    
    public static void testAddDuplicateAfterRemove() {
        MyHashTable<String> table = new MyHashTable<>();
        
        MyNode<String> first = table.add("Apple");
        table.remove("Apple");
        MyNode<String> second = table.add("Apple");
        
        assertEquals(1, table.size(), "size should be 1");
        assertTrue(first != second, "should be different node instances");
    }
    
    // ========== REMOVE EDGE CASES ==========
    
    public static void testRemoveNonExistentItem() {
        MyHashTable<String> table = new MyHashTable<>();
        table.add("Apple");
        table.add("Banana");
        
        boolean removed = table.remove("Cherry");
        assertFalse(removed, "removing non-existent item should return false");
        assertEquals(2, table.size(), "size should remain unchanged");
    }
    
    public static void testRemoveFromEmptyBucket() {
        MyHashTable<String> table = new MyHashTable<>();
        // Don't add anything to create empty bucket
        boolean removed = table.remove("Apple");
        assertFalse(removed, "remove from empty bucket should return false");
    }
    
    public static void testRemoveLastItemFromBucket() {
        MyHashTable<Integer> table = new MyHashTable<>(10);
        
        // Add items that might hash to same bucket
        table.add(1);
        table.add(11);
        table.remove(1);
        table.remove(11);
        
        assertEquals(0, table.size(), "size should be 0 after removing all from bucket");
        assertTrue(table.isEmpty(), "table should be empty");
    }
    
    public static void testRemoveMiddleItemFromBucket() {
        MyHashTable<Integer> table = new MyHashTable<>(10);
        
        // Add multiple items
        table.add(5);
        table.add(3);
        table.add(7);
        
        // Remove middle value
        table.remove(5);
        
        assertEquals(2, table.size(), "size should be 2");
        assertTrue(table.contains(3) != null, "3 should still exist");
        assertTrue(table.contains(7) != null, "7 should still exist");
        assertTrue(table.contains(5) == null, "5 should be removed");
    }
    
    public static void testRemoveRootFromBucket() {
        MyHashTable<Integer> table = new MyHashTable<>();
        
        table.add(5);
        table.add(3);
        table.add(7);
        
        // Remove root (first inserted)
        table.remove(5);
        
        assertEquals(2, table.size(), "size should be 2");
        assertTrue(table.contains(5) == null, "5 should be removed");
    }
    
    public static void testRemoveLeafNode() {
        MyHashTable<Integer> table = new MyHashTable<>();
        
        table.add(5);
        table.add(3);
        table.add(7);
        table.add(1); // This will be a leaf
        
        table.remove(1);
        
        assertEquals(3, table.size(), "size should be 3");
        assertTrue(table.contains(1) == null, "1 should be removed");
        assertTrue(table.contains(3) != null, "3 should still exist");
    }
    
    public static void testRemoveNodeWithOneChild() {
        MyHashTable<Integer> table = new MyHashTable<>();
        
        table.add(5);
        table.add(3);
        table.add(1); // 3 has only left child (1)
        
        table.remove(3); // Remove node with one child
        
        assertEquals(2, table.size(), "size should be 2");
        assertTrue(table.contains(3) == null, "3 should be removed");
        assertTrue(table.contains(1) != null, "1 should still exist");
        assertTrue(table.contains(5) != null, "5 should still exist");
    }
    
    public static void testRemoveNodeWithTwoChildren() {
        MyHashTable<Integer> table = new MyHashTable<>();
        
        table.add(5);
        table.add(3);
        table.add(7);
        table.add(6);
        table.add(8);
        
        table.remove(7); // Remove node with two children
        
        assertEquals(4, table.size(), "size should be 4");
        assertTrue(table.contains(7) == null, "7 should be removed");
        assertTrue(table.contains(6) != null, "6 should still exist");
        assertTrue(table.contains(8) != null, "8 should still exist");
    }
    
    // ========== COLLISION HANDLING TESTS ==========
    
    public static void testMultipleCollisions() {
        MyHashTable<Integer> table = new MyHashTable<>(5);
        
        // With capacity 5, numbers 0, 5, 10, 15 will all hash to bucket 0
        table.add(0);
        table.add(5);
        table.add(10);
        table.add(15);
        
        assertEquals(4, table.size(), "all 4 items should be stored");
        assertTrue(table.contains(0) != null, "should find 0");
        assertTrue(table.contains(5) != null, "should find 5");
        assertTrue(table.contains(10) != null, "should find 10");
        assertTrue(table.contains(15) != null, "should find 15");
    }
    
    public static void testRemoveWithCollisions() {
        MyHashTable<Integer> table = new MyHashTable<>(5);
        
        table.add(0);
        table.add(5);
        table.add(10);
        
        table.remove(5); // Remove middle item in collision chain
        
        assertEquals(2, table.size(), "size should be 2");
        assertTrue(table.contains(0) != null, "0 should still exist");
        assertTrue(table.contains(5) == null, "5 should be removed");
        assertTrue(table.contains(10) != null, "10 should still exist");
    }
    
    public static void testContainsWithCollisions() {
        MyHashTable<Integer> table = new MyHashTable<>(3);
        
        table.add(1);
        table.add(4);
        table.add(7);
        
        assertTrue(table.contains(1) != null, "should find 1");
        assertTrue(table.contains(4) != null, "should find 4");
        assertTrue(table.contains(7) != null, "should find 7");
        assertTrue(table.contains(2) == null, "should not find 2");
    }
    
    // ========== SIZE TRACKING TESTS ==========
    
    public static void testSizeAfterMultipleOperations() {
        MyHashTable<String> table = new MyHashTable<>();
        
        assertEquals(0, table.size(), "initial size should be 0");
        
        table.add("A");
        assertEquals(1, table.size(), "size should be 1");
        
        table.add("B");
        table.add("C");
        assertEquals(3, table.size(), "size should be 3");
        
        table.remove("B");
        assertEquals(2, table.size(), "size should be 2");
        
        table.add("A"); // duplicate
        assertEquals(2, table.size(), "size should remain 2");
        
        table.remove("A");
        table.remove("C");
        assertEquals(0, table.size(), "size should be 0");
    }
    
    public static void testSizeWithDuplicates() {
        MyHashTable<String> table = new MyHashTable<>();
        
        for (int i = 0; i < 10; i++) {
            table.add("Apple");
        }
        
        assertEquals(1, table.size(), "size should be 1 after adding same item 10 times");
    }
    
    public static void testSizeAfterClearAndReuse() {
        MyHashTable<String> table = new MyHashTable<>();
        
        table.add("A");
        table.add("B");
        table.clear();
        assertEquals(0, table.size(), "size should be 0 after clear");
        
        table.add("C");
        assertEquals(1, table.size(), "size should be 1 after reuse");
    }
    
    // ========== LARGE DATA TESTS ==========
    
    public static void testManyItems() {
        MyHashTable<Integer> table = new MyHashTable<>();
        
        // Add 100 items
        for (int i = 0; i < 100; i++) {
            table.add(i);
        }
        
        assertEquals(100, table.size(), "size should be 100");
        
        // Check all items exist
        boolean allFound = true;
        for (int i = 0; i < 100; i++) {
            if (table.contains(i) == null) {
                allFound = false;
                break;
            }
        }
        assertTrue(allFound, "all 100 items should be findable");
        
        // Remove half
        for (int i = 0; i < 50; i++) {
            table.remove(i);
        }
        assertEquals(50, table.size(), "size should be 50 after removing half");
    }
    
    public static void testManyItemsSameBucket() {
        MyHashTable<Integer> table = new MyHashTable<>(1); // Force all into one bucket!
        
        for (int i = 0; i < 20; i++) {
            table.add(i);
        }
        
        assertEquals(20, table.size(), "all 20 items should be in one bucket");
        
        // Verify all items exist
        for (int i = 0; i < 20; i++) {
            assertTrue(table.contains(i) != null, "should find item " + i);
        }
    }
    
    // ========== BOUNDARY TESTS ==========
    
    public static void testCustomCapacity() {
        MyHashTable<String> table = new MyHashTable<>(50);
        
        table.add("A");
        table.add("B");
        
        assertEquals(2, table.size(), "custom capacity table should work normally");
    }
    
    public static void testSmallCapacity() {
        MyHashTable<Integer> table = new MyHashTable<>(2);
        
        // Add more items than capacity
        table.add(1);
        table.add(2);
        table.add(3);
        table.add(4);
        
        assertEquals(4, table.size(), "should handle more items than capacity");
    }
    
    public static void testSingleBucketCapacity() {
        MyHashTable<Integer> table = new MyHashTable<>(1);
        
        table.add(1);
        table.add(2);
        table.add(3);
        
        assertEquals(3, table.size(), "single bucket should hold multiple items via BST");
        assertTrue(table.contains(1) != null, "should find 1");
        assertTrue(table.contains(2) != null, "should find 2");
        assertTrue(table.contains(3) != null, "should find 3");
    }
    
    // ========== REUSE AFTER CLEAR ==========
    
    public static void testReuseAfterClear() {
        MyHashTable<String> table = new MyHashTable<>();
        
        table.add("A");
        table.add("B");
        table.clear();
        
        table.add("C");
        table.add("D");
        
        assertEquals(2, table.size(), "should work after clear");
        assertTrue(table.contains("C") != null, "should find C");
        assertTrue(table.contains("A") == null, "should not find A");
    }
    
    public static void testMultipleClearOperations() {
        MyHashTable<String> table = new MyHashTable<>();
        
        table.add("A");
        table.clear();
        table.clear(); // Clear again
        table.clear(); // And again
        
        assertEquals(0, table.size(), "multiple clears should be safe");
        assertTrue(table.isEmpty(), "table should be empty");
    }
    
    // ========== INTEGER HASH COLLISIONS ==========
    
    public static void testIntegerCollisions() {
        MyHashTable<Integer> table = new MyHashTable<>(10);
        
        // 11, 21, 31 all have same hash % 10 = 1
        table.add(11);
        table.add(21);
        table.add(31);
        
        assertEquals(3, table.size(), "all should be stored");
        assertTrue(table.contains(11) != null, "should find 11");
        assertTrue(table.contains(21) != null, "should find 21");
        assertTrue(table.contains(31) != null, "should find 31");
    }
    
    public static void testNegativeHashCodes() {
        MyHashTable<String> table = new MyHashTable<>();
        
        // Some strings may have negative hash codes
        // "polygenelubricants" has a negative hash code
        table.add("test");
        table.add("data");
        table.add("value");
        
        assertEquals(3, table.size(), "should handle negative hash codes");
        assertTrue(table.contains("test") != null, "should find items with any hash");
        
        // Test with custom object that has negative hash code
        MyHashTable<NegativeHashObject> negTable = new MyHashTable<>();
        NegativeHashObject obj1 = new NegativeHashObject(-100);
        NegativeHashObject obj2 = new NegativeHashObject(-500);
        NegativeHashObject obj3 = new NegativeHashObject(Integer.MIN_VALUE);
        
        negTable.add(obj1);
        negTable.add(obj2);
        negTable.add(obj3);
        
        assertEquals(3, negTable.size(), "should handle objects with negative hash codes");
        assertTrue(negTable.contains(obj1) != null, "should find obj with hash -100");
        assertTrue(negTable.contains(obj2) != null, "should find obj with hash -500");
        assertTrue(negTable.contains(obj3) != null, "should find obj with hash MIN_VALUE");
        
        // Remove and verify
        negTable.remove(obj2);
        assertEquals(2, negTable.size(), "size should be 2 after removal");
        assertTrue(negTable.contains(obj2) == null, "removed object should not be found");
    }
    
    public static void testExtremeNegativeHash() {
        MyHashTable<NegativeHashObject> table = new MyHashTable<>(10);
        
        // Test Integer.MIN_VALUE which is -2147483648
        // After & 0x7fffffff, it becomes 2147483648 (still positive in long, but...)
        // Actually Integer.MIN_VALUE & 0x7fffffff = 0 because MIN_VALUE = 0x80000000
        NegativeHashObject minVal = new NegativeHashObject(Integer.MIN_VALUE);
        table.add(minVal);
        
        assertTrue(table.contains(minVal) != null, "should handle Integer.MIN_VALUE hash");
        assertEquals(1, table.size(), "size should be 1");
        
        // Test -1 which has all bits set
        NegativeHashObject negOne = new NegativeHashObject(-1);
        table.add(negOne);
        
        assertTrue(table.contains(negOne) != null, "should handle -1 hash code");
        assertEquals(2, table.size(), "size should be 2");
        
        // Verify both can be removed
        table.remove(minVal);
        table.remove(negOne);
        assertEquals(0, table.size(), "size should be 0 after removing both");
    }
    
    // ========== ORDERING TESTS ==========
    
    public static void testBSTOrderingMaintained() {
        MyHashTable<Integer> table = new MyHashTable<>(1); // Force same bucket
        
        table.add(5);
        table.add(3);
        table.add(7);
        table.add(1);
        table.add(9);
        
        // All should be findable (BST maintains order)
        assertTrue(table.contains(1) != null, "should find 1");
        assertTrue(table.contains(3) != null, "should find 3");
        assertTrue(table.contains(5) != null, "should find 5");
        assertTrue(table.contains(7) != null, "should find 7");
        assertTrue(table.contains(9) != null, "should find 9");
    }
    
    public static void testBSTOrderingAfterRemoval() {
        MyHashTable<Integer> table = new MyHashTable<>(1);
        
        table.add(5);
        table.add(3);
        table.add(7);
        table.add(1);
        table.add(9);
        
        table.remove(3);
        table.remove(7);
        
        // Remaining items should still be findable
        assertTrue(table.contains(1) != null, "should find 1");
        assertTrue(table.contains(5) != null, "should find 5");
        assertTrue(table.contains(9) != null, "should find 9");
        assertTrue(table.contains(3) == null, "should not find 3");
        assertTrue(table.contains(7) == null, "should not find 7");
    }
    
    // ========== HELPER METHODS ==========
    
    public static void assertTrue(boolean condition, String message) {
        if (condition) {
            pass(message);
        } else {
            fail(message + " (expected true, got false)");
        }
    }
    
    public static void assertFalse(boolean condition, String message) {
        if (!condition) {
            pass(message);
        } else {
            fail(message + " (expected false, got true)");
        }
    }
    
    public static void assertEquals(int expected, int actual, String message) {
        if (expected == actual) {
            pass(message);
        } else {
            fail(message + " (expected " + expected + ", got " + actual + ")");
        }
    }
    
    public static void assertEquals(String expected, String actual, String message) {
        if ((expected == null && actual == null) || 
            (expected != null && expected.equals(actual))) {
            pass(message);
        } else {
            fail(message + " (expected '" + expected + "', got '" + actual + "')");
        }
    }
    
    public static void pass(String message) {
        System.out.println("PASS: " + message);
        testsPassed++;
    }
    
    public static void fail(String message) {
        System.out.println("FAIL: " + message);
        testsFailed++;
    }
}

/**
 * Helper class for testing negative hash codes
 */
class NegativeHashObject implements Comparable<NegativeHashObject> {
    private int hashValue;
    
    public NegativeHashObject(int hashValue) {
        this.hashValue = hashValue;
    }
    
    @Override
    public int hashCode() {
        return hashValue; // Return the negative value directly
    }
    
    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        NegativeHashObject other = (NegativeHashObject) obj;
        return hashValue == other.hashValue;
    }
    
    @Override
    public int compareTo(NegativeHashObject other) {
        return Integer.compare(this.hashValue, other.hashValue);
    }
    
    @Override
    public String toString() {
        return "NegativeHashObject(hash=" + hashValue + ")";
    }
}