class Solution {
    public int strStr(String haystack, String needle) {
        int index = -1;
        int n = needle.length();
        int h = haystack.length();
        if(h == n && haystack.equals(needle)){
            return 0;
        }
        for(int i=0; i<=h-n; i++){
            if(haystack.substring(i,i+n).equals(needle)){
                return i;
            }
        }
        return index;
    }
}

