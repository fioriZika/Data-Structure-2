import java.util.List;

/**
 * Main class - Entry point for the Data Structures Performance Analysis project.
 */
public class Main {
    
    public static void main(String[] args) {
        System.out.println("=".repeat(60));
        System.out.println("DATA STRUCTURES PERFORMANCE ANALYSIS");
        System.out.println("DSSPRING26 - Project Part 2");
        System.out.println("=".repeat(60));
        
        // Step 1: Extract words from file
        System.out.println("\n[1] Extracting words from text file...");
        List<String> words = WordExtractor.extractWords("words.txt");
        System.out.println("Total words extracted: " + words.size());
        
        java.util.Set<String> uniqueSet = new java.util.HashSet<>(words);
        System.out.println("Unique words: " + uniqueSet.size());
        
        System.out.print("First 20 words: ");
        for (int i = 0; i < Math.min(20, words.size()); i++) {
            System.out.print(words.get(i) + " ");
        }
        System.out.println("\n");
        
        // Step 2: Run performance tests
        System.out.println("[2] Running performance tests...");
        PerformanceTester tester = new PerformanceTester(words);
        
        tester.testBST();
        tester.testAVL();
        tester.testHashTable();
        
        // Step 3: Generate and print report
        System.out.println("\n[3] Generating performance report...");
        String report = tester.generateReport();
        System.out.println(report);
        
        System.out.println("\n" + "=".repeat(60));
        System.out.println("TESTING COMPLETE");
        System.out.println("=".repeat(60));
    }
}