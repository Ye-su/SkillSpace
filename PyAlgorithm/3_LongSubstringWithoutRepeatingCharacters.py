# 暴力解法
class Solution:
    def lengthOfLongestSubstring(self, s: str) -> int:
        res = 0;
        for i in range(len(s)):
            my_set = set();
            str_len = 0;
            for char in s[i:]:
                if char in my_set:
                    break;
                str_len += 1;
                my_set.add(char);
            res = max(res,str_len);
        return res;

class Solution1:
    def lengthOfLongestSubstring(self, s: str) -> int:
        return None;
s1 = Solution();
print(s1.lengthOfLongestSubstring('123455567'));