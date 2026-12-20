class Solution {
    public int findMin(int[] nums) {
        int low=0; int high=nums.length-1; int mid;
        while(low<=high){
            mid=(low+high)/2;
            if(nums[low]<=nums[high]) {return nums[low];}
            else{
                if(nums[mid]>=nums[high]){
                low=mid+1;}
                 else{
                     high=mid;
                }
            
            }
            // else if(nums[low]==nums[high]){return nums[low];}
            }
            return nums[low];
        } 
    }
