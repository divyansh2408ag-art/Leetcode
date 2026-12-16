class Solution {
    public List<List<Integer>> generate(int numRows) {
        List<List<Integer>> triangle = new ArrayList<>();
        
        for (int row = 1; row <= numRows; row++) {
            List<Integer> currentRow = new ArrayList<>();
            long res = 1; // Use long to prevent integer overflow on larger rows
            currentRow.add(1); // Every row starts with 1
            
            for (int col = 1; col < row; col++) {
                res = res * (row - col);
                res = res / col;
                currentRow.add((int) res);
            }
            
            triangle.add(currentRow);
        }
        
        return triangle;
    }
}
