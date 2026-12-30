class Solution {
    public int[] maxKDistinct(int[] nums, int k) {
        HashSet<Integer> h = new HashSet<>();
        int[] m = new int[nums.length];
        for(int i = 0 ; i < nums.length ; i++){
            m[i] = nums[i];
        }
        for(int i = 0 ; i < nums.length ; i++){
            h.add(m[i]);
        }
        List<Integer> l = new ArrayList<>(h);
        int[] r = new int[l.size()];
        for(int i = 0 ; i < r.length ; i++){
            r[i] =l.get(i);
        } 
        Arrays.sort(r);
        int[] arr = new int[Math.min(k, r.length)];
        for(int o = 0 ; o < arr.length ; o++){
         arr[o] = r[r.length-1-o];
        }
        return arr;
    }
}