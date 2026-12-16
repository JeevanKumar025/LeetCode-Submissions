class Solution {
    public boolean repeatedSubstringPattern(String s) {
        String sub = String.valueOf(s.charAt(0));
        int n = s.length();
        int m = sub.length();
        int i=0;
        while(m*2<=n){
            if(n%m==0){
                int mul = n/m;
                String temp = sub.repeat(mul);
                if(temp.equals(s)){
                    return true;
                }
            }
            i++;
            if(i>=s.length()){
                return false;
            }
            sub = new StringBuilder(sub).append(s.charAt(i)).toString();
            m = sub.length();
        }
        return false;
    }
}