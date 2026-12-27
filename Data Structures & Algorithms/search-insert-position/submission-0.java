class Solution {
    public int searchInsert(int[] nums, int target) {

        int n=nums.length;
        int res=n;
        int low=0, high=n-1;

        while(low<=high){
            int mid=low +(high-low)/2;

            if(nums[mid]==target){
                res=mid;
                return res;
            } else if(nums[mid]>=target){
                res=mid;
                high=mid-1;
            }else{
                low=mid+1;
            }
        }
        return res;
    }
}