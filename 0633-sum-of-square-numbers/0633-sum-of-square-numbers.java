class Solution {
    public boolean judgeSquareSum(int c) {
        int s = 0;
        int e = (int)Math.sqrt(c);
        while(s <= e){
            int sum = s*s+e*e;
            if(sum == c){
                return true;
            }
            else if(sum < c){
                s++;
            }
            else{
                e--;
            }
        }
        return false;
    }
}