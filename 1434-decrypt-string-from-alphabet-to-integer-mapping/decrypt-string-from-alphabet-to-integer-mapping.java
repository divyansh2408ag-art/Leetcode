class Solution {
    public String freqAlphabets(String s) {
        int n = s.length();
        char[] res = new char[n];
        int idx = 0;

        for (int i = 0; i < n; ) {
            if (i + 2 < n && s.charAt(i + 2) == '#') {
                int num = (s.charAt(i) - '0') * 10 + (s.charAt(i + 1) - '0');
                res[idx++] = (char) ('a' + num - 1);
                i += 3;
            } else {
                int num = s.charAt(i) - '0';
                res[idx++] = (char) ('a' + num - 1);
                i += 1;
            }
        }

 
        return new String(res, 0, idx);
    }
}
