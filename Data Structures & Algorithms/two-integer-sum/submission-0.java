class Solution {
    public int[] twoSum(int[] nums, int target) {
        HashMap<Integer, Integer> traversed = new HashMap<>();
        int[] res = new int[2];
        for (int i = 0; i < nums.length; i++) {
            int lookingFor = target - nums[i];
            if (traversed.containsKey(lookingFor)){
                res[0] = traversed.get(lookingFor);
                res[1] = i;
            }
            else
                traversed.put(nums[i], i);
        }
        return res;
    }
}
