class Solution {
    public int[] sortArray(int[] nums) {
        int n=nums.length;

      //  int [] res= new int[n];
        int temp=0;
        for(int i=0; i<n-1; i++){
            for(int j=i+1; j<n; j++){
                if(nums[i]>nums[j]){
                 temp=nums[i];
                 nums[i]=nums[j];
                 nums[j]=temp;
                }
            }
        }

        return nums;
    }
}