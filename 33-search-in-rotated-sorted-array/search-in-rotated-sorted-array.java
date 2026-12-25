class Solution {
    int findMinValue(int nums[],int n)
    {
        int s=0,l=n-1;
        while(s<=l)
        {
            int mid=s+(l-s)/2;
            if((mid+1==n || nums[mid]<nums[mid+1]) && (mid-1<0 || nums[mid-1]>nums[mid]))
                return mid;
            else if(nums[l]>nums[mid])
                l=mid-1;
            else
                s=mid+1;
        }
        return 0;
    }
    int search(int nums[], int i,int j,int target)
    {
        while(i<=j)
        {
            int mid=i+(j-i)/2;
            if(nums[mid]==target)
                return mid;
            else if(nums[mid]<target)
            i=mid+1;
            else
            j=mid-1;
        }
        return -1;
    }
    public int search(int[] nums, int target) {
        int n=nums.length;
        int id_0=findMinValue(nums,n);
        // System.out.println(id_0);
        return Math.max(search(nums,0,id_0-1,target),search(nums,id_0,n-1,target));
    }
}