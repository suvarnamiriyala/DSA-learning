class Solution {
    public int[] leftRightDifference(int[] nums) {
        int n = nums.length;
        int[] l = new int[n];
        int[] r = new int[n];
        int[] d = new int[n];
        int s = 0;
        for(int i = 0 ; i < n ; i++){
            l[i] = s;
            s+=nums[i];
        }
        int s1 = 0;
        for(int j = n-1 ; j >= 0 ; j--){
            r[j] = s1;
            s1+=nums[j];
        }
        for(int k = 0 ; k < n ; k++){
            d[k] = Math.abs(l[k]-r[k]);
        }
        return d;
    }
}