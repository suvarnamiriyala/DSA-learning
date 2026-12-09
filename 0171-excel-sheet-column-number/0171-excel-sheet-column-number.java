class Solution {
    public int titleToNumber(String columnTitle) {
        int a = 0;
        for(int i = 0 ; i < columnTitle.length() ; i++){
            char c = columnTitle.charAt(i);
            int value = c-'A'+1;
            a = a*26+value;
        }
        return a;
    }
}