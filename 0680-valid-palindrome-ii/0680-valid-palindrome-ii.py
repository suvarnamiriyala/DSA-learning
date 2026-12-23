class Solution:
    def validPalindrome(self, s: str) -> bool:
        i = 0
        j = len(s)-1
        while i < j:
            if s[i] == s[j]:
                i+=1
                j-=1
            else:
                l = i+1
                r = j
                while l < r:
                    if s[l]!=s[r]:
                        break
                    l+=1
                    r-=1
                if l >= r:
                    return True
                l = i
                r = j-1
                while l < r:
                    if s[l] != s[r]:
                        break
                    l+=1
                    r-=1
                if l >= r:
                    return True
                else:
                    return False
        return True