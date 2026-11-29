class Solution {
    public int[] twoSum(int[] nums, int target) {
        int i=0;
        int j=i+1;
        while(i!=nums.length-1){
            if(j==nums.length){
                i++;
                j=i+1;
            }
            int sum = nums[i] + nums[j];
            if(sum == target) return new int[]{i, j};
            j++;
        }
        return new int[]{};
    }
}