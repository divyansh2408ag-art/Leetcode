class Solution {
    public String thousandSeparator(int n) {
        String s = "" + n, s1 = "";
        int f = 0;
        
        for (int i = s.length() - 1; i >= 0; i--) {
            f++;
            if (f == 4) {
                s1 = "." + s1;
                f = 1;
            }
            s1 = s.charAt(i) + s1;
        }
        
        return s1;
    }
}
