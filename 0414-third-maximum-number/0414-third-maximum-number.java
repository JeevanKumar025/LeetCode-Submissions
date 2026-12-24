class Solution {
    public int thirdMax(int[] nums) {
        long fmax = Long.MIN_VALUE,smax = Long.MIN_VALUE, tmax = Long.MIN_VALUE;
        for(int num : nums){
            if(num > fmax){
                tmax = smax;
                smax = fmax;
                fmax = num;
            }else if(num > smax && num < fmax){
                tmax = smax;
                smax = num;
            }else if(num > tmax && num < smax){
                tmax = num;
            }
        }
        if(tmax == Long.MIN_VALUE){
            return (int)fmax;
        }else{
            return (int)tmax;
        }
    }
}