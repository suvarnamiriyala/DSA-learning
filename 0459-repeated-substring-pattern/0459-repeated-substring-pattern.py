class Solution:
    def repeatedSubstringPattern(self, s: str) -> bool:
        hm = (s+s)[1:-1]
        return s in hm