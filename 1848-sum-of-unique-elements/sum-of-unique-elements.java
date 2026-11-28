class Solution {
    public int sumOfUnique(int[] nums) {
        int sum = 0;
        int[] count = new int[101]; 
        for (int num : nums) {
            count[num]++;
            if (count[num] == 1) {
                sum += num; 
            } else if (count[num] == 2) {
                sum -= num; 
            }
        }

        return sum;
    }
}
