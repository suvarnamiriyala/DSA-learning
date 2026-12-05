class Solution {
    public char findTheDifference(String s, String t) {
    int ts = 0;
    for(int i = 0 ; i < t.length() ; i++){
        ts+=t.charAt(i);
    }
    int ss = 0;
    for(int i = 0 ; i < s.length() ; i++){
        ss+=s.charAt(i);
    }
    return (char)(ts-ss);
    }
}