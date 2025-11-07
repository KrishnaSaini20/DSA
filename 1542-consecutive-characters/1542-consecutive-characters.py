class Solution(object):
    def maxPower(self, s):
        """
        :type s: str
        :rtype: int
        """
        max_len = 1
        current_len = 1
        for i in range(1, len(s)):
            if s[i] == s[i - 1]:
                current_len += 1
                if current_len > max_len:
                    max_len = current_len
            else:
                current_len = 1
        return (max_len)
    

