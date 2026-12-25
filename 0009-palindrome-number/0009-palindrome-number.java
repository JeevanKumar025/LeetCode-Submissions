class Solution {
    public boolean isPalindrome(int x) {
        if(x < 0) return false;
        if(x < 10) return true;
        int temp = x;
        int rem = 0;
        int rev = 0;
        int i = 0;
        int len = String.valueOf(x).length();
        while(temp>0){
            rem = temp%10;
            rev = rev * 10 + rem;
            len--;
            temp = temp / 10;
        }
        return x == rev;
    }
}