class Solution {
    public int repeatedStringMatch(String a, String b) {
        int count = 0;
        int n = a.length();
        int m = b.length();
        if(n==0){
            return -1;
        }
        if(m==0){
            return 0;
        }
        StringBuilder sb = new StringBuilder();
        while(sb.length()<=m+n){
            sb.append(a);
            count++;
            if(sb.toString().contains(b)){
                return count;
            }
        }
        return -1;
    }
}