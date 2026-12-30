class Solution {
    public String longestCommonPrefix(String[] strs) {
        StringBuilder result = new StringBuilder(strs[0]);
        for(int i=1; i<strs.length; i++){
            int j = 0;
            while(j < result.length() && j < strs[i].length() && result.charAt(j) == strs[i].charAt(j)){
                j++;
            }
            result.setLength(j);
        }
        return String.valueOf(result);
    }
}