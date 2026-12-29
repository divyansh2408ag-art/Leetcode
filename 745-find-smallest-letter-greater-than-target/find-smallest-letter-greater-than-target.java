class Solution {
    public char nextGreatestLetter(char[] letters, char target) {
        int start = 0, end = letters.length - 1, mid;
        
        while (start <= end) {
            mid = start + (end - start) / 2;
            
            if (letters[mid] > target) {
                end = mid - 1;
            } else {
                start = mid + 1;
            }
        }
        
        // If start reaches letters.length, wrap around to 0 using modulo
        return letters[start % letters.length];
    }
}
