class Solution {
    public int majorityElement(int[] nums) {
        HashMap<Integer, Integer> map = new HashMap<>();
        for(int i=0; i<nums.length; i++){
            map.put(nums[i], map.getOrDefault(nums[i], 0) + 1);
        }
        int index = -1;
        int max = Collections.max(map.values());
        for(int i=0; i<nums.length; i++){
            if(max == map.get(nums[i])){
                return nums[i];
            }
        }
        return 0;
    }
}