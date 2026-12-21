class Solution:
    def threeSum(self, nums: List[int]) -> List[List[int]]:
        nums.sort()
        threesums=[]
        for i in range(len(nums)-2):
            if (i>0 and nums[i]==nums[i-1]):
                continue
            left=i+1
            right=len(nums)-1
            
            while(left<right):
                threesum=nums[i]+nums[left]+nums[right]
                if(threesum==0):
                    threesums.append([nums[i],nums[left],nums[right]])
                    right-=1
                    left+=1
                    while left < right and nums[left] == nums[left - 1]:
                        left += 1
                if(threesum>0):
                    right-=1
                if(threesum<0):
                    left+=1

        return threesums
