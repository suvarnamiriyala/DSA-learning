class Solution:
    def longestPalindrome(self, s: str) -> int:
        hm = set()
        for i in s:
            if i not in hm:
                hm.add(i)
            else:
                hm.remove(i)
        if len(hm) != 0:
            return len(s)-len(hm)+1
        else:
            return len(s)