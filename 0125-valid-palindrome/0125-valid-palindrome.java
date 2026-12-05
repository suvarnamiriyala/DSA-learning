class Solution {
    public boolean isPalindrome(String s) {
        if(s.isEmpty()){
            return true;
        }
        int st = 0;
        int l = s.length()-1;
        while(st <= l){
            char f = s.charAt(st);
            char e = s.charAt(l);
            if(!Character.isLetterOrDigit(f)){
                st++;
            }
            else if(!Character.isLetterOrDigit(e)){
                l--;
            }
            else{
                if(Character.toLowerCase(f) != Character.toLowerCase(e)){
                    return false;
                }
                st++;
                l--;
            }
        }
        return true;
    }
}