from typing import List

# Violent Solution
class Solution:
    def twoSum(self, nums: List[int], target: int) -> List[int]:
        for index_outer, item1 in enumerate(nums):
            for index_inner, item2 in enumerate(nums):
                if index_inner == index_outer:
                    continue
                if item1 + item2 == target:
                    return [index_inner,index_outer]
        return [];
# use hashMap
class Solution:
    def twoSum(self, nums: List[int], target: int) -> List[int]:
        my_dict = {};
        for index,item in enumerate(nums):
            if target - item in my_dict:
                return [index, my_dict[target - item]];
            my_dict[item] = index;
        return [];

if __name__ == "__main__":
    # 测试用例
    solution = Solution();
    
    # 示例 1
    nums1 = [2, 7, 11, 15];
    target1 = 9;
    print(solution.twoSum(nums1, target1));