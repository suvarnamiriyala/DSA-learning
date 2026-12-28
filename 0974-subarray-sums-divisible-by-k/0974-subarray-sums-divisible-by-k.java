class Solution {
    public int subarraysDivByK(int[] nums, int k) {
        HashMap<Integer,Integer> hm = new HashMap<>();
        hm.put(0 , 1);
        int s = 0 ;
        int c = 0;
        for(int i = 0 ; i < nums.length ; i++){
        s+=nums[i];
        int r = s%k;
        if(r < 0){
            r+=k;
        }
        if(hm.containsKey(r)){
            c+=hm.get(r);
            hm.put(r , hm.get(r)+1);
        }
        else{
            hm.put(r , 1);
        }
        }
        return c;
    }
}