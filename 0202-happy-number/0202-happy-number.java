class Solution {
    public boolean isHappy(int n) {
        HashSet<Integer> set = new HashSet<>();
        while(n != 1 && !set.contains(n)){
            set.add(n);
            int sum = 0;
            int digit = 0;
            while(n > 0){
                digit = n%10;
                n = n / 10;
                sum += digit*digit;
            }
            n = sum;
        }
        if(n == 1){
            return true;
        }
        return false;
    }
}