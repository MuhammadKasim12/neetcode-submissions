class Solution {
    public int findMin(int [] nums) {
        // TODO: implement
        int left=0;
        int right=nums.length-1;
        if(nums.length<2){
            return nums[0];
        }

        while(left<right){
            int mid=left+(right-left)/2;
            if(nums[mid]<nums[right]){
                right=mid;
            }
            else{
                left=mid+1;
            }
        }
        return nums[left];
    }
}
