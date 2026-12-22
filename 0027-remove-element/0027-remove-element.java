import java.util.Arrays;
class Solution {
    public int removeElement(int[] nums, int val) {
        Arrays.sort(nums);
        int j = nums.length-1;
        int i = 0;
        while(i<nums.length){
            if(nums[i] == val){
                nums[i] = nums[j];
                j--;
            }
            i++;
        }
        return j+1;
    }
}