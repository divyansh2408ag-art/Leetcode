class Solution {
    public String sortSentence(String s) {
        // Split the sentence into an array of shuffled words
        String[] words = s.split(" ");
        String[] sorted = new String[words.length];
        
        for (String word : words) {
            // Extract the trailing digit and convert it to a 0-based index
            int index = word.charAt(word.length() - 1) - '1';
            
            // Store the word without its trailing digit at the target index
            sorted[index] = word.substring(0, word.length() - 1);
        }
        
        // Reconstruct the sentence with single spaces
        return String.join(" ", sorted);
    }
}
