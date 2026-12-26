class Solution:
    def integerBreak(self, n: int) -> int:
        r = 1
        if n == 2:
            return 1
        elif n == 3:
            return 2
        else:
            while n > 4:
                r *= 3
                n = n-3
            return r*n