class Solution {
    public boolean isPrefixString(String s, String[] words) {
        int  i;
        String s1="";
        for(i=0; i<words.length; i++)
        {
            s1+=words[i];
            if(s1.equals(s))
            return true;
            if(s1.length()>=s.length())
            return false;
        }
        return false;
    }
}