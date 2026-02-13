/**
 * This class represents a Binary Search Tree used as a bucket 
 * within MyHashTable to handle hash collisions.
 * @param <T>: the type of data stored, which must be Comparable 
 * to maintain the BST structure.
 */
public class MyTree<T extends Comparable<T>> {
    // private vatiables
    private MyNode<T> root;
    private int size;

    /**
     * Standard Constructor
     * @param root: the root node of this tree, will set to null by default
     */
    public MyTree() {
        this.root = null;
        this.size = 0;
    }

    // class methods

    /**
     * Insert the item into the BST following standard BST ordering rules
     * If the item is already present, the tree remains unchanged
     * @return MyNode object where the item is now stored 
     * either the newly created node or the existing node if it was a duplicate
     * @throw IllegalArgumentException if the given item is null
     */
    public MyNode<T> insert(T item) {
        // check given item
        if (item == null) {
            throw new IllegalArgumentException("The given item is null.");
        }
        // check for empty tree
        if (this.root == null) {
            this.root = new MyNode<T>(item);
            this.size++;
            return this.root;
        }

        // compare and traverse the tree
        MyNode<T> cur = this.root;
        // track parent node
        MyNode<T> parent = null;

        while (cur != null) {
            parent = cur;

            // get the comparisons
            int compare = item.compareTo(cur.getItem());
            // item exists
            if (compare == 0) {
                return cur;
            } else if (compare < 0) {
                // go left 
                cur = cur.getLeft();
            } else {    // duplicate item handled previously
                // go right
                cur = cur.getRight();
            }
        }
        
        // create the new node
        MyNode<T> newNode = new MyNode<T>(item);
        newNode.setParent(parent);
        // compare and insert the node
        if (item.compareTo(parent.getItem()) < 0) {
            parent.setLeft(newNode);
        } else {
            parent.setRight(newNode);
        }
        // increment size
        this.size++;

        return newNode;
    }

    /**
     * Searche the BST for the given item using the compareTo method to navigate left or right
     * @return MyNode object where the item is stored 
     *          null if the item is not present in the tree
     * @throw IllegalArgumentException if the given item is null
     */
    public MyNode<T> contains(T item) {
        // check given item
        if (item == null) {
            throw new IllegalArgumentException("The given item is null.");
        }

        // compare and traverse the tree to find the item
        MyNode<T> cur = this.root;
        while(cur != null) {
            int compare = item.compareTo(cur.getItem());

            // find the node
            if (compare == 0) {
                return cur;
            // item is smaller, go to left
            } else if (compare < 0) {
                cur = cur.getLeft();
            } else {    // item is greater, go to right
                cur = cur.getRight();
            }
        }
        // otherwise, nothing found
        return null;
    }

    /**
     * Remove the node from the BTS if the item exists
     * @return true if the item was found and removed
     *          false if the item was not found
     * @throw IllegalArgumentException if the given item is null
     */
    public boolean remove(T item) {
        // check given item
        if (item == null) {
            throw new IllegalArgumentException("The given item is null.");
        }

        // traverse the tree to compare and find item
        MyNode<T> cur = this.root;

        while (cur != null) {
            // get the comparisons
            int compare = item.compareTo(cur.getItem());
            // if found the node
            if (compare == 0) {
                break;
            } else if (compare < 0) {
                cur = cur.getLeft();
            } else {
                cur = cur.getRight();
            }
        }
        
        if (cur == null) {
            // node not found
            return false;
        }

        // get current node's parent
        MyNode<T> parent = cur.getParent();

        // current node with both children
        if (cur.getLeft() != null && cur.getRight() != null) {
            // find the in-order successor in right subtree
            MyNode<T> successor = cur.getRight();
            // find the smallest
            while (successor.getLeft() != null) {
                successor = successor.getLeft();
            }

            // detach successor from its current position
            // successor has no left child, so its replacement is its right child
            MyNode<T> successorRight = successor.getRight();
            MyNode<T> successorParent = successor.getParent();

            if (successorParent != cur) {
                // successor is deeper in the right subtree
                successorParent.setLeft(successorRight);
                if (successorRight != null) {
                    successorRight.setParent(successorParent);
                }
                // give successor current's right subtree
                successor.setRight(cur.getRight());
                cur.getRight().setParent(successor);   
            }

            // give successor current's left subtree
            successor.setLeft(cur.getLeft());
            cur.getLeft().setParent(successor);

            // link successor to current's parent
            successor.setParent(parent);
            if (parent == null) {
                // no parent
                this.root = successor;
            } else if (cur == parent.getLeft()) {
                // current node is parent left
                parent.setLeft(successor);
            } else {
                // current node is parent right
                parent.setRight(successor);
            }
            this.size--;
            return true;
        }

        // current node is leaf or only has one child
        MyNode<T> replace = (cur.getLeft() != null) ? cur.getLeft() : cur.getRight();
        
        if (parent == null) {
            // no parent
            this.root = replace;
        } else if (cur == parent.getLeft()) {
            // current node is parent left
            parent.setLeft(replace);
        } else {
            // current node is parent right
            parent.setRight(replace);
        }

        if (replace != null) {
            replace.setParent(parent);
        }

        // decrement size
        this.size--;
        return true;
    }

    /**
     * Helper function to traverse the BTS following in-order 
     * @param the root of a tree/subtree
     *         StringBuilder array to append each node's data
     */
    public void travelInOrder(MyNode<T> root, StringBuilder sb) {
        if (root == null) {
            return;
        }

        // in-order traversal
        travelInOrder(root.getLeft(), sb);
        sb.append(root.getItem()).append(", ");
        travelInOrder(root.getRight(), sb);
    }


    /**
     * Convert the data of BTS into string - in a format “item1, item2, item3…”
     * @return a string containing the in-order items in your tree
     *          null if the tree is empty
     */
    public String toString() {
        // check for empty tree
        if (this.root == null){
            return "";
        }

        // a StringBuilder to hold and append node's data
        StringBuilder sb = new StringBuilder();

        // use helper to get the sorted node
        travelInOrder(this.root, sb);

        // trim the ", " in the end
        if (sb.length() > 1) {
            sb.setLength(sb.length() - 2);
        }

        return sb.toString();
    }

    /**
     * Get the root of the BTS
     * @return the root node of the tree
     *          null if the tree is empty
     */
    public MyNode<T> getRoot() {
        return this.root;
    }

    /**
     * Get the number of items in this BTS
     * @return the size of BTS
     */
    public int getSize() {
        return this.size;
    }
}
