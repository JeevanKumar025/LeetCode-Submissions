class Solution {
    public String longestCommonPrefix(String[] strs) {
        StringBuilder sb = new StringBuilder(strs[0]);
        for(int i=1; i<strs.length; i++){
            String temp = sb.toString();
            int minLength = Math.min(temp.length(), strs[i].length());
            sb.setLength(0);
            int j = 0;
            for(int k = 0; k<minLength; k++){
                if(temp.charAt(j) == strs[i].charAt(j)){
                    sb.append(temp.charAt(j));
                    j++;
                }else{
                    break;
                }
            }
        }
        return sb.toString();
    }
}