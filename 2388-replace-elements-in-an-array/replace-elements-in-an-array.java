class Solution {
    public int[] arrayChange(int[] nums, int[][] operations) {
        int n = nums.length;
        HashMap<Integer,Integer> map = new HashMap<>();
        for (int i=0;i<n;i++){
            map.put(nums[i],i);
        }
        for (int i=0;i<operations.length;i++){
            int oldValue = operations[i][0];
            int newValue = operations[i][1];
            int index = map.get(oldValue);
            nums[index] = newValue;
            map.remove(oldValue);
            map.put(newValue,index);
        }
        return nums;
    }
}