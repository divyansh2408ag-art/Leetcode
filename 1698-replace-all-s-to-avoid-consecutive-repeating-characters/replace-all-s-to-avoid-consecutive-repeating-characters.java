class Solution {
    public String modifyString(String s) {
        char[] arr = s.toCharArray();
        
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] == '?') {
                for (char c = 'a'; c <= 'c'; c++) {
                    boolean sameAsPrev = (i > 0 && arr[i - 1] == c);
                    boolean sameAsNext = (i < arr.length - 1 && arr[i + 1] == c);
                    
                    if (!sameAsPrev && !sameAsNext) {
                        arr[i] = c;
                        break;
                    }
                }
            }
        }
        
        return new String(arr);
    }
}
