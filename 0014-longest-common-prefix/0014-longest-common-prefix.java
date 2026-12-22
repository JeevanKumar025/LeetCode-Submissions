class Solution {
    public String longestCommonPrefix(String[] strs) {
        StringBuilder sb = new StringBuilder(strs[0]);
        for (int i = 1; i < strs.length; i++) {
            String temp = sb.toString();
            int minLength = Math.min(temp.length(), strs[i].length());
            for (int j = 0; j < minLength; j++) {
                if (temp.charAt(j) != strs[i].charAt(j)) {
                    sb.setLength(j);
                    break;
                }
            }
            if (sb.length() > minLength) {
                sb.setLength(minLength);
            }
        }
        return sb.toString();
    }
}