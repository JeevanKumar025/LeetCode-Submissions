class Solution {
    public int[] twoSum(int[] nums, int target) {
        int output[] = new int[2];
        int n = nums.length;
        int sum = 0;
        for(int i=0; i<n; i++){
            for(int j=i+1; j<n; j++){
                sum = nums[i] + nums[j];
                if(sum==target){
                    output[0] = i;
                    output[1] = j;
                }
            }
        }
        return output;
    }
}