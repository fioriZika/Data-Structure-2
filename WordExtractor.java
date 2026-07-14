import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

/**
 * WordExtractor - Extracts words from a text file.
 * Reads the file, splits by whitespace, removes punctuation,
 * converts to lowercase, and filters non-alphabetic tokens.
 */
public class WordExtractor {
    
    /**
     * Extracts words from the specified file.
     * @param filename Path to the text file
     * @return List of extracted words
     */
    public static List<String> extractWords(String filename) {
        List<String> words = new ArrayList<>();
        
        try (BufferedReader reader = new BufferedReader(new FileReader(filename))) {
            String line;
            while ((line = reader.readLine()) != null) {
                // Split by whitespace
                String[] tokens = line.split("\\s+");
                for (String token : tokens) {
                    // Remove punctuation and convert to lowercase
                    String cleaned = token.replaceAll("[^a-zA-Z]", "").toLowerCase();
                    if (!cleaned.isEmpty()) {
                        words.add(cleaned);
                    }
                }
            }
        } catch (IOException e) {
            System.err.println("Error reading file: " + e.getMessage());
        }
        
        return words;
    }
    
    public static void main(String[] args) {
        List<String> words = extractWords("words.txt");
        System.out.println("Total words extracted: " + words.size());
        
        // Count unique words
        java.util.Set<String> unique = new java.util.HashSet<>(words);
        System.out.println("Unique words: " + unique.size());
        
        // Print first 20 words
        System.out.println("First 20 words:");
        for (int i = 0; i < Math.min(20, words.size()); i++) {
            System.out.print(words.get(i) + " ");
        }
        System.out.println();
    }
}