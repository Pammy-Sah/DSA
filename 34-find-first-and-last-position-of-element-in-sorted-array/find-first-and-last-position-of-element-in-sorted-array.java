class Solution {
    public int[] searchRange(int[] nums, int target) {
    int first=findFirst(nums,target);
    int last = lastFind(nums,target);

    return new int [] {first,last};
    }

    public int findFirst(int nums[],int target){
        int ans =-1;
        int low=0;
        int high=nums.length-1;

        while(low<=high){
            int mid = ((low+high)/2);

            if(nums[mid]==target){
                ans=mid;
                high=mid-1;
            }
            else if(nums[mid]<target){
                low=mid+1;
            }
            else{
                high=mid-1;
            }
        }
        return ans;
    }

    public int lastFind(int nums[],int target){
        int ans=-1;
        int low=0;
        int high=nums.length-1;

        while(low<=high){
            int mid = ((low+high)/2);

            if(nums[mid]==target){
                ans=mid;
                low=mid+1;
            }
            else if(nums[mid]<target){
                low=mid+1;
            }else{
                high=mid-1;
            }
        }
        return ans;
    }
};