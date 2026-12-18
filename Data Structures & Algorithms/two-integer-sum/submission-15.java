class Solution {
    public int[] twoSum(int[] nums, int target) {
        HashMap<Integer, Integer> numToIndex = new HashMap<>();

        for(int i = 0; i < nums.length; i++){
            int otherNumber = target - nums[i];
            if(numToIndex.get(otherNumber) != null) return new int[]{numToIndex.get(otherNumber), i};
            else numToIndex.put(nums[i], i);
        }

        return new int[]{-1, -1}; // Should not run
    }
}
