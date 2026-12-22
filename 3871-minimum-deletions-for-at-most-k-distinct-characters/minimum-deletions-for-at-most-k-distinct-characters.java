import java.util.Arrays;

class Solution {
    public int minDeletion(String s, int k) {
        // Store frequencies of all 26 lowercase English letters
        int[] freq = new int[26];
        for (char c : s.toCharArray()) {
            freq[c - 'a']++;
        }

        // Sort frequencies in ascending order
        Arrays.sort(freq);

        // Keep the k most frequent characters (at the end of the sorted array)
        // Delete all remaining (26 - k) least frequent characters
        int deletions = 0;
        for (int i = 0; i < 26 - k; i++) {
            deletions += freq[i];
        }

        return deletions;
    }
}
