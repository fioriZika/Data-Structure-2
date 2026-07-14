import java.util.*;

/**
 * PerformanceTester - Measures and compares performance of BST, AVL Tree, and Hash Table.
 */
public class PerformanceTester {
    
    private List<String> words;
    private List<String> uniqueWords;
    private Map<String, OperationResult> results;
    
    public static class OperationResult {
        public List<Long> times = new ArrayList<>();
        public List<Long> comparisons = new ArrayList<>();
        
        public double getAverageTime() {
            return times.stream().mapToLong(Long::longValue).average().orElse(0);
        }
        
        public double getAverageComparisons() {
            return comparisons.stream().mapToLong(Long::longValue).average().orElse(0);
        }
        
        public long getMaxComparisons() {
            return comparisons.stream().mapToLong(Long::longValue).max().orElse(0);
        }
        
        public long getMinComparisons() {
            return comparisons.stream().mapToLong(Long::longValue).min().orElse(0);
        }
        
        public long getMedianComparisons() {
            List<Long> sorted = new ArrayList<>(comparisons);
            Collections.sort(sorted);
            return sorted.get(sorted.size() / 2);
        }
        
        public long getTotalTime() {
            return times.stream().mapToLong(Long::longValue).sum();
        }
    }
    
    public PerformanceTester(List<String> words) {
        this.words = words;
        this.uniqueWords = new ArrayList<>(new HashSet<>(words));
        this.results = new HashMap<>();
    }
    
    private long measureTime(Runnable operation) {
        long start = System.nanoTime();
        operation.run();
        long end = System.nanoTime();
        return (end - start) / 1000000;
    }
    
    public void testBST() {
        System.out.println("\nTesting BST...");
        BST bst = new BST();
        OperationResult insertResult = new OperationResult();
        OperationResult searchResult = new OperationResult();
        OperationResult deleteResult = new OperationResult();
        
        for (int i = 0; i < words.size(); i++) {
            String word = words.get(i);
            long comps = bst.insert(word);
            insertResult.times.add(measureTime(() -> bst.insert(word)));
            insertResult.comparisons.add(comps);
            if ((i + 1) % 2000 == 0) {
                System.out.println("  Inserted " + (i + 1) + "/" + words.size() + " words...");
            }
        }
        
        List<String> searchWords = new ArrayList<>();
        searchWords.addAll(uniqueWords.subList(0, Math.min(uniqueWords.size() / 2, uniqueWords.size())));
        for (int i = 0; i < words.size() / 2; i++) {
            searchWords.add("nonexistent" + i);
        }
        Collections.shuffle(searchWords);
        
        for (String word : searchWords.subList(0, Math.min(searchWords.size(), words.size()))) {
            bst.search(word);
            searchResult.comparisons.add(bst.getComparisons());
            searchResult.times.add(measureTime(() -> bst.search(word)));
        }
        
        List<String> deleteWords = uniqueWords.subList(0, uniqueWords.size() / 2);
        for (String word : deleteWords) {
            long[] result = bst.delete(word);
            deleteResult.comparisons.add(result[0]);
            deleteResult.times.add(measureTime(() -> bst.delete(word)));
        }
        
        results.put("BST", insertResult);
        results.put("BST_Search", searchResult);
        results.put("BST_Delete", deleteResult);
        
        System.out.println("BST Height: " + bst.getHeight());
        System.out.println("BST Size: " + bst.getSize());
    }
    
    public void testAVL() {
        System.out.println("\nTesting AVL Tree...");
        AVLTree avl = new AVLTree();
        OperationResult insertResult = new OperationResult();
        OperationResult searchResult = new OperationResult();
        OperationResult deleteResult = new OperationResult();
        
        for (int i = 0; i < words.size(); i++) {
            String word = words.get(i);
            long comps = avl.insert(word);
            insertResult.times.add(measureTime(() -> avl.insert(word)));
            insertResult.comparisons.add(comps);
            if ((i + 1) % 2000 == 0) {
                System.out.println("  Inserted " + (i + 1) + "/" + words.size() + " words...");
            }
        }
        
        List<String> searchWords = new ArrayList<>();
        searchWords.addAll(uniqueWords.subList(0, Math.min(uniqueWords.size() / 2, uniqueWords.size())));
        for (int i = 0; i < words.size() / 2; i++) {
            searchWords.add("nonexistent" + i);
        }
        Collections.shuffle(searchWords);
        
        for (String word : searchWords.subList(0, Math.min(searchWords.size(), words.size()))) {
            avl.search(word);
            searchResult.comparisons.add(avl.getComparisons());
            searchResult.times.add(measureTime(() -> avl.search(word)));
        }
        
        List<String> deleteWords = uniqueWords.subList(0, uniqueWords.size() / 2);
        for (String word : deleteWords) {
            long[] result = avl.delete(word);
            deleteResult.comparisons.add(result[0]);
            deleteResult.times.add(measureTime(() -> avl.delete(word)));
        }
        
        results.put("AVL", insertResult);
        results.put("AVL_Search", searchResult);
        results.put("AVL_Delete", deleteResult);
        
        System.out.println("AVL Height: " + avl.getHeight());
        System.out.println("AVL Size: " + avl.getSize());
    }
    
    public void testHashTable() {
        System.out.println("\nTesting Hash Table...");
        HashTable ht = new HashTable(20000);
        OperationResult insertResult = new OperationResult();
        OperationResult searchResult = new OperationResult();
        OperationResult deleteResult = new OperationResult();
        
        for (int i = 0; i < words.size(); i++) {
            String word = words.get(i);
            long comps = ht.insert(word);
            insertResult.times.add(measureTime(() -> ht.insert(word)));
            insertResult.comparisons.add(comps);
            if ((i + 1) % 2000 == 0) {
                System.out.println("  Inserted " + (i + 1) + "/" + words.size() + " words...");
            }
        }
        
        List<String> searchWords = new ArrayList<>();
        searchWords.addAll(uniqueWords.subList(0, Math.min(uniqueWords.size() / 2, uniqueWords.size())));
        for (int i = 0; i < words.size() / 2; i++) {
            searchWords.add("nonexistent" + i);
        }
        Collections.shuffle(searchWords);
        
        for (String word : searchWords.subList(0, Math.min(searchWords.size(), words.size()))) {
            ht.search(word);
            searchResult.comparisons.add(ht.getComparisons());
            searchResult.times.add(measureTime(() -> ht.search(word)));
        }
        
        List<String> deleteWords = uniqueWords.subList(0, uniqueWords.size() / 2);
        for (String word : deleteWords) {
            long[] result = ht.delete(word);
            deleteResult.comparisons.add(result[0]);
            deleteResult.times.add(measureTime(() -> ht.delete(word)));
        }
        
        results.put("HashTable", insertResult);
        results.put("HashTable_Search", searchResult);
        results.put("HashTable_Delete", deleteResult);
        
        System.out.println("Hash Table Elements: " + ht.getNumElements());
        
        HashTable.HashDistribution dist = ht.analyzeDistribution();
        System.out.println("\n" + dist.toString());
    }
    
    public String generateReport() {
        StringBuilder sb = new StringBuilder();
        sb.append("\n");
        sb.append("=".repeat(60)).append("\n");
        sb.append("PERFORMANCE TEST RESULTS").append("\n");
        sb.append("=".repeat(60)).append("\n");
        
        String[] structures = {"BST", "AVL", "HashTable"};
        String[] ops = {"Insert", "Search", "Delete"};
        
        for (String struct : structures) {
            sb.append("\n").append("-".repeat(60)).append("\n");
            sb.append(struct.toUpperCase()).append(" RESULTS").append("\n");
            sb.append("-".repeat(60)).append("\n");
            
            for (String op : ops) {
                String key = struct + "_" + op;
                if (op.equals("Insert")) key = struct;
                
                OperationResult result = results.get(key);
                if (result != null) {
                    sb.append("\n").append(op.toUpperCase()).append(" Operation:\n");
                    sb.append("  Total Operations: ").append(result.times.size()).append("\n");
                    sb.append("  Average Time: ").append(String.format("%.6f", result.getAverageTime())).append(" ms\n");
                    sb.append("  Total Time: ").append(String.format("%.2f", result.getTotalTime() / 1000.0)).append(" ms\n");
                    sb.append("  Average Comparisons: ").append(String.format("%.2f", result.getAverageComparisons())).append("\n");
                    sb.append("  Max Comparisons: ").append(result.getMaxComparisons()).append("\n");
                    sb.append("  Min Comparisons: ").append(result.getMinComparisons()).append("\n");
                    sb.append("  Median Comparisons: ").append(result.getMedianComparisons()).append("\n");
                }
            }
        }
        
        return sb.toString();
    }
    
    public Map<String, OperationResult> getResults() {
        return results;
    }
}