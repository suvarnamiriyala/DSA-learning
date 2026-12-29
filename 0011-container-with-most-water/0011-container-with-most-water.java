class Solution {
    public int maxArea(int[] height) {
        int l = 0;
        int r = height.length-1;
        int m = 0;
        while(l < r){
            int a = (r-l)*Math.min(height[l],height[r]);
        if(height[l] < height[r]){
            l++;
        }
        else{
        r--;
        }
    if(a > m){
        m = a;
    }
        }
        return m;
    }
}