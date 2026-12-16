class Solution {
    public List<Integer> getRow(int rowIndex) {
        int i;
        long res=1L;
        List<Integer> ans=new ArrayList<>();
        ans.add((int)res);
        for(i=1;i<=rowIndex; i++)
        {
            res+=res *(rowIndex-i);
            res/=i;
            ans.add((int)res);
        }
        return ans;
    }
}