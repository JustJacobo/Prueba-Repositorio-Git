nums = [2,7,11,15]

class Solution:
    def twoSum(self, nums: list[int], target: int) -> list[int]:
        seen = {}
        for i, num in enumerate(nums):
            needed = target - num
            if needed in seen:
                return [seen[needed], i]
            seen[num] = i
        
print(Solution().twoSum(nums, 9))  
# Output: [0, 1]    