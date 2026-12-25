class Solution {
    public List<List<Integer>> threeSum(int[] nums) {
        // TODO: implement
        Arrays.sort(nums);
        if(nums.length<3){
            return new ArrayList<>();
        }
        List<List<Integer>> result = new ArrayList<>();
        for (int i=0;i< nums.length-2 ;i++){
            if(nums[i]>0){
                break;
            }
            if (i > 0 && nums[i] == nums[i - 1]) {
                continue;
            }
            int j = i + 1;
            int k=nums.length-1;
            while (j < k) {
                int threeSum = nums[i]+nums[j]+nums[k];
                if(threeSum>0){
                    k--;
                }
                else if(threeSum<0){
                    j++;
                }
                else{
                    result.add(List.of(nums[i],nums[j],nums[k]));
                    while(j<k && nums[j]==nums[j+1]){
                        j++;
                    }
                    while(j<k && nums[k]==nums[k-1]){
                        k--;
                    }
                    j++;
                    k--;
                }
            }

        }
        return result;
    }
}
