class Solution {
    public int[] twoSum(int[] nums, int target) {
        // lets convert nums into a hashmap
        Map<Integer, Integer> numsHash = new HashMap<>(nums.length);
        for (int i = 0; i < nums.length; i++) {
            numsHash.put(nums[i], i);
        }

        for (int i = 0; i < nums.length; i++) {
            int difference = target - nums[i];
        if (numsHash.containsKey(difference) && i!=numsHash.get(difference)) {
                
                return new int[]{i, numsHash.get(difference)};
            }
            numsHash.put(nums[i], i);
        }

        return null;
    }
}
