class Solution {
    public int secondHighest(String s) {
        int f = Integer.MIN_VALUE;
        int sec = -1;
        int len = s.length();
        for(int i=0; i<len; i++){
            char ch = s.charAt(i);
            int num = ch - '0';
            if(num >= 0 && num <=9){
                if(num > f && f == Integer.MIN_VALUE){
                    f = num;
                }else if(num > f && f != Integer.MIN_VALUE){
                    sec = f;
                    f = num;
                }else if(num > sec && num < f){
                    sec = num;
                }
            }
        }
        return sec;
    }
}