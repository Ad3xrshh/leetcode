class Solution {
    public int maxArea(int[] height) {
        int n = height.length;
        int max = 0;
        int p1 = 0;
        int p2 = n-1;
        while (p1<p2){
            int area = (p2-p1)*Math.min(height[p1],height[p2]);
            if (height[p1]<height[p2]) {
                p1++;
            } else {
                p2--;
            }
            max = Math.max(area,max);
        }
        return max;
    }
}