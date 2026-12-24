import java.util.Arrays;
class Solution {
    public int thirdMax(int[] nums) {
        int n = nums.length;
        HashMap<Integer, Integer> map = new HashMap<>();
        Arrays.sort(nums);
        int j = 0;
        for(int i=0; i<n; i++){
            if(!map.containsValue(nums[i])){
                map.put(j, nums[i]);
                j++;
            }
        }
        if(map.size() < 3){
            return map.get(map.size()-1);
        }else{
            return map.get(map.size()-3);
        }
    }
}