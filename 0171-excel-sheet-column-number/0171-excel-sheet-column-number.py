class Solution:
    def titleToNumber(self, columnTitle: str) -> int:
        a = 0
        for i in range(len(columnTitle)):
            c = columnTitle[i]
            value = ord(c)-ord('A')+1
            a = a*26+value
        return a