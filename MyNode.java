/**
 * This class represents a single node in a Binary Search Tree (BST).
 * @param <T>: the type of the data item stored in this node. 
 * The type must be comparable to facilitate BST ordering.
 */
public class MyNode<T>{
    // private vatiables
    private T item;
    private MyNode<T> left;
    private MyNode<T> right;
    private MyNode<T> parent;

    /**
     * Standard Constructor
     * @param item
     * left child node of this node will set to null by default
     * right child node of this node will set to null by default
     * parent node of this node will set to null by default
     */
    public MyNode(T item) {
        this.item = item;

        this.left = null;
        this.right = null;
        this.parent = null;
    }

    // Getters and Setters

    /**
     * Get the data stored in this node
     * @return the item of type T
     */
    public T getItem() {
        return this.item;
    }

    /**
     * Get the left child of this node.
     * @return the left child node
     */
    public MyNode<T> getLeft() {
        return this.left;
    }

    /**
     * Set the left child of this node.
     * @param left: the node to be set as the left child
     */
    public void setLeft(MyNode<T> left) {
        this.left = left;
    }

    /**
     * Get the right child of this node.
     * @return the right child node
     */
    public MyNode<T> getRight() {
        return this.right;
    }

    /**
     * Set the right child of this node.
     * @param right: the node to be set as the right child
     */
    public void setRight(MyNode<T> right) {
        this.right = right;
    }

    /**
     * Get the parent of this node.
     * @return the parent node
     */
    public MyNode<T> getParent() {
        return this.parent;
    }

    /**
     * Set the parent of this node.
     * @param parent: the node to be set as the parent
     */
    public void setParent(MyNode<T> parent) {
        this.parent = parent;
    }
}
