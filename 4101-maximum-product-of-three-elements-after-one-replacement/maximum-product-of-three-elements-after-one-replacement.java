class Solution {
    public long maxProduct(int[] nums) {
        Arrays.sort(nums);
        int n = nums.length;
        long a = (long) nums[0]*nums[1];
        long b = (long) nums[n-1]*nums[n-2];
        long c = (long) nums[0]*nums[n-1];
        long ans = Math.max(Math.abs(a),Math.max(Math.abs(b),Math.abs(c)));
        ans = ans*100000;

        if (n>=4){
            long p1 = (long) nums[n-1]*nums[n-2]*nums[n-3];
            long p2 = (long) nums[0]*nums[1]*nums[n-1];
            ans = Math.max(ans,Math.max(p1,p2));
        }

        return ans;
    }
}