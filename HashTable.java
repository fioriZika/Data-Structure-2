import java.util.ArrayList;
import java.util.List;

/**
 * Hash Table Implementation with Separate Chaining
 * Table size = 2 * number of extracted words (20,000)
 * Uses polynomial rolling hash function (Chapter 20 style).
 */
public class HashTable {
    
    private static class HashEntry {
        String key;
        int value;
        
        HashEntry(String key, int value) {
            this.key = key;
            this.value = value;
        }
    }
    
    private int size;
    private List<HashEntry>[] table;
    private int numElements;
    private long comparisons;
    private int[] hashDistribution;
    
    @SuppressWarnings("unchecked")
    public HashTable(int size) {
        this.size = size;
        this.table = new ArrayList[size];
        for (int i = 0; i < size; i++) {
            table[i] = new ArrayList<>();
        }
        this.numElements = 0;
        this.comparisons = 0;
        this.hashDistribution = new int[size];
    }
    
    /**
     * Hash function: Polynomial rolling hash (Chapter 20)
     */
    private int hashFunction(String key) {
        long hashValue = 0;
        for (int i = 0; i < key.length(); i++) {
            hashValue = (hashValue * 31 + key.charAt(i)) & 0xFFFFFFFFL;
        }
        return (int)(hashValue % size);
    }
    
    public long insert(String key) {
        comparisons = 0;
        int index = hashFunction(key);
        hashDistribution[index]++;
        
        for (int i = 0; i < table[index].size(); i++) {
            comparisons++;
            if (table[index].get(i).key.equals(key)) {
                table[index].get(i).value++;
                return comparisons;
            }
        }
        
        table[index].add(new HashEntry(key, 1));
        numElements++;
        return comparisons;
    }
    
    public boolean search(String key) {
        comparisons = 0;
        int index = hashFunction(key);
        
        for (HashEntry entry : table[index]) {
            comparisons++;
            if (entry.key.equals(key)) {
                return true;
            }
        }
        return false;
    }
    
    public long[] delete(String key) {
        comparisons = 0;
        long[] result = new long[2];
        int index = hashFunction(key);
        
        for (int i = 0; i < table[index].size(); i++) {
            comparisons++;
            if (table[index].get(i).key.equals(key)) {
                if (table[index].get(i).value > 1) {
                    table[index].get(i).value--;
                } else {
                    table[index].remove(i);
                    numElements--;
                }
                result[1] = 1;
                result[0] = comparisons;
                return result;
            }
        }
        
        result[1] = 0;
        result[0] = comparisons;
        return result;
    }
    
    public HashDistribution analyzeDistribution() {
        HashDistribution dist = new HashDistribution();
        dist.totalPositions = size;
        dist.usedPositions = 0;
        dist.emptyPositions = 0;
        
        int[] positionCounts = new int[100];
        
        for (int i = 0; i < size; i++) {
            int count = table[i].size();
            positionCounts[count]++;
            if (count > 0) {
                dist.usedPositions++;
            } else {
                dist.emptyPositions++;
            }
        }
        
        dist.emptyPercentage = (dist.emptyPositions * 100.0) / size;
        dist.distribution = positionCounts;
        
        dist.totalCollisions = 0;
        for (int i = 0; i < size; i++) {
            if (table[i].size() > 1) {
                dist.totalCollisions += table[i].size() - 1;
            }
        }
        
        if (dist.usedPositions > 0) {
            int totalItems = 0;
            for (int i = 0; i < size; i++) {
                totalItems += table[i].size();
            }
            dist.averageChainLength = (double) totalItems / dist.usedPositions;
        }
        
        return dist;
    }
    
    public int getNumElements() {
        return numElements;
    }
    
    public long getComparisons() {
        return comparisons;
    }
    
    public static class HashDistribution {
        int totalPositions;
        int usedPositions;
        int emptyPositions;
        double emptyPercentage;
        int[] distribution;
        int totalCollisions;
        double averageChainLength;
        
        @Override
        public String toString() {
            StringBuilder sb = new StringBuilder();
            sb.append("Hash Table Distribution Analysis\n");
            sb.append("================================\n");
            sb.append("Total Positions: ").append(totalPositions).append("\n");
            sb.append("Used Positions: ").append(usedPositions).append("\n");
            sb.append("Empty Positions: ").append(emptyPositions).append("\n");
            sb.append("Empty Percentage: ").append(String.format("%.2f", emptyPercentage)).append("%\n");
            sb.append("Total Collisions: ").append(totalCollisions).append("\n");
            sb.append("Average Chain Length: ").append(String.format("%.2f", averageChainLength)).append("\n\n");
            sb.append("Distribution by Items per Position:\n");
            sb.append("Items | Positions | Percentage\n");
            sb.append("------|-----------|------------\n");
            for (int i = 0; i < distribution.length && distribution[i] > 0; i++) {
                double pct = (distribution[i] * 100.0) / totalPositions;
                sb.append(String.format("  %2d  |  %5d    |  %6.2f%%\n", i, distribution[i], pct));
            }
            return sb.toString();
        }
    }
}