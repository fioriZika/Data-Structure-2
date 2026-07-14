/**
 * Binary Search Tree (BST) Implementation
 * Stores words with duplicate counting.
 * Supports Insert, Search, and Delete operations.
 */
public class BST {
    
    /**
     * Node class for BST
     */
    private static class BSTNode {
        String key;
        int count;
        BSTNode left, right;
        
        BSTNode(String key) {
            this.key = key;
            this.count = 1;
            this.left = null;
            this.right = null;
        }
    }
    
    private BSTNode root;
    private int size;
    private long comparisons;
    
    public BST() {
        this.root = null;
        this.size = 0;
        this.comparisons = 0;
    }
    
    /**
     * Insert a word into the BST.
     * @param key The word to insert
     * @return Number of comparisons made
     */
    public long insert(String key) {
        comparisons = 0;
        root = insertRecursive(root, key);
        size++;
        return comparisons;
    }
    
    private BSTNode insertRecursive(BSTNode node, String key) {
        if (node == null) {
            return new BSTNode(key);
        }
        comparisons++;
        int cmp = key.compareTo(node.key);
        if (cmp < 0) {
            node.left = insertRecursive(node.left, key);
        } else if (cmp > 0) {
            node.right = insertRecursive(node.right, key);
        } else {
            node.count++;
        }
        return node;
    }
    
    /**
     * Search for a word in the BST.
     * @param key The word to search for
     * @return true if found, false otherwise
     */
    public boolean search(String key) {
        comparisons = 0;
        return searchRecursive(root, key);
    }
    
    private boolean searchRecursive(BSTNode node, String key) {
        if (node == null) {
            return false;
        }
        comparisons++;
        int cmp = key.compareTo(node.key);
        if (cmp == 0) {
            return true;
        } else if (cmp < 0) {
            return searchRecursive(node.left, key);
        } else {
            return searchRecursive(node.right, key);
        }
    }
    
    /**
     * Delete a word from the BST.
     * @param key The word to delete
     * @return Array [comparisons, 1 if found, 0 otherwise]
     */
    public long[] delete(String key) {
        comparisons = 0;
        long[] result = new long[2];
        root = deleteRecursive(root, key, result);
        if (result[1] == 1) {
            size--;
        }
        result[0] = comparisons;
        return result;
    }
    
    private BSTNode deleteRecursive(BSTNode node, String key, long[] result) {
        if (node == null) {
            result[1] = 0;
            return null;
        }
        comparisons++;
        int cmp = key.compareTo(node.key);
        if (cmp < 0) {
            node.left = deleteRecursive(node.left, key, result);
        } else if (cmp > 0) {
            node.right = deleteRecursive(node.right, key, result);
        } else {
            result[1] = 1;
            if (node.count > 1) {
                node.count--;
                return node;
            }
            if (node.left == null) return node.right;
            if (node.right == null) return node.left;
            
            BSTNode successor = findMin(node.right);
            node.key = successor.key;
            node.count = successor.count;
            successor.count = 1;
            node.right = deleteRecursive(node.right, successor.key, result);
        }
        return node;
    }
    
    private BSTNode findMin(BSTNode node) {
        while (node.left != null) {
            node = node.left;
        }
        return node;
    }
    
    /**
     * Calculate tree height using iterative approach.
     * @return Height of the tree
     */
    public int getHeight() {
        if (root == null) return 0;
        
        java.util.Stack<BSTNode> nodeStack = new java.util.Stack<>();
        java.util.Stack<Integer> heightStack = new java.util.Stack<>();
        nodeStack.push(root);
        heightStack.push(1);
        int maxHeight = 0;
        
        while (!nodeStack.isEmpty()) {
            BSTNode current = nodeStack.pop();
            int height = heightStack.pop();
            maxHeight = Math.max(maxHeight, height);
            
            if (current.left != null) {
                nodeStack.push(current.left);
                heightStack.push(height + 1);
            }
            if (current.right != null) {
                nodeStack.push(current.right);
                heightStack.push(height + 1);
            }
        }
        return maxHeight;
    }
    
    public int getSize() {
        return size;
    }
    
    public long getComparisons() {
        return comparisons;
    }
}