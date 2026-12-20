class Solution {
    public long extremumRatioSum(int[] nums) {
        long count=1;
        long sum=0;
        for (int i=1;i<nums.length;i++){
            if (nums[i]==nums[i-1]){
                count++;
            } else {
                sum += count*(count+1)/2;
                count = 1;
            }
        }
        sum += count*(count+1)/2;
        return sum;
    }
}