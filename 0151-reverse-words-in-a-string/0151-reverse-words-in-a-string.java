class Solution {
    public String reverseWords(String s) {
        String[] s1 = s.trim().split("\\s+");
        StringBuilder r = new StringBuilder();
        for(int i = s1.length-1 ; i >= 0 ; i--){
            r.append(s1[i]);
            if(i > 0){
                r.append(" ");
            }
        }
        return r.toString();
    }
}