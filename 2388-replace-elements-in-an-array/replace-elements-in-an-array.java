class Solution {
    public int[] arrayChange(int[] nums, int[][] operations) {
        int n = nums.length;
        HashMap<Integer, Integer> map = new HashMap<>();
        for(int i = 0; i < n; i++) {
            map.put(nums[i], i);
        }
        for(int[] pair : operations) {
            int num = pair[0];
            int idx = map.get(num);
            nums[idx] = pair[1]; 
            map.remove(num);
            map.put(pair[1], idx); 
        }
        return nums;
    }
}