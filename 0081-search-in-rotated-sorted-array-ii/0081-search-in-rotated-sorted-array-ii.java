class Solution {
    public boolean search(int[] nums, int target) {
        int low=0; int high=nums.length-1;
        while(low<=high){
            int mid=(low+high)/2;
            if(nums[mid]==target || nums[low]==target || nums[high]==target) return true;
            if(nums[low]==nums[mid]){low++; continue;}
            if(nums[low]>nums[mid]){
                if(nums[mid]<target && nums[high]>target){
                    low=mid+1;
                }
                else high=mid-1;
            }
            else{
                if(nums[low]<target && nums[mid]>target){
                    high=mid-1;
                }
                else low=mid+1;
            }
        }
        return false;
    }
}