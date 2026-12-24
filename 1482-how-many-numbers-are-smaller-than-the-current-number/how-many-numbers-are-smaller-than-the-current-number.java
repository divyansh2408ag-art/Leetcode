class Solution {
    public int[] smallerNumbersThanCurrent(int[] nums) {
        // Constraints state 0 <= nums[i] <= 100
        int[] count = new int[102];
        
        // 1. Store frequency of each number shifted by 1 index
        for (int num : nums) {
            count[num + 1]++;
        }
        
        // 2. Compute prefix sum so count[i] holds the count of numbers < i
        for (int i = 1; i < count.length; i++) {
            count[i] += count[i - 1];
        }
        
        // 3. Populate result array
        int[] result = new int[nums.length];
        for (int i = 0; i < nums.length; i++) {
            result[i] = count[nums[i]];
        }
        
        return result;
    }
}
