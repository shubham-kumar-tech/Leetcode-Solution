class Solution {
    public int binary(int nums[],int target,int start,int end)
    {
        int left=start;
        int right=end;
        while(left<=right)
        {
            int mid=left+(right-left)/2;
            if(nums[mid]==target)
            {
                return mid;
            }
            else if(nums[mid]<target)
            {
                left=mid+1;
            }
            else
            {
                right=mid-1;
            }
        }
        return -1;
    }
    public int minimum(int nums[])
    {
        int left =0;
        int right=nums.length-1;
        int last=nums[nums.length-1];
        int index=-1;
        while(left<=right){
            int mid = left+(right-left)/2;
            if(nums[mid]<=last)
            {
                index=mid;
                right=mid-1;
            }
            else
            {
                left=mid+1;
            }
        }
        return index;
    }
    public int search(int[] nums, int target) {
        int pivot=minimum(nums);
        int ans1=binary(nums,target,0,pivot-1);
        int ans2=binary(nums,target,pivot,nums.length-1);
        if(ans1==-1)
        {
            return ans2;
        }
        if(ans2==-1)
        {
            return ans1;
        }
        return -1;
    }
}