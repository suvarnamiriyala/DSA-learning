class Solution {
    public String reverseVowels(String s) {
       char a[] = s.toCharArray();
       int st = 0;
       int e = a.length-1;
       String vowels = "aeiouAEIOU";
       while(st < e){
        while(st < e && vowels.indexOf(a[st])==-1){
            st++;
        }
        while(st < e && vowels.indexOf(a[e]) == -1){
            e--;
        }
        char temp = a[st];
        a[st] = a[e];
        a[e] = temp;
        st++;
        e--;
       } 
       String r = new String(a);
       return r;
    }
}