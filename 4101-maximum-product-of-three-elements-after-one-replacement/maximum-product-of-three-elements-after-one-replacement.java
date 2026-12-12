class Solution {
    public long maxProduct(int[] nums) {
        for(int i=0;i<nums.length;i++)
        {
            if(nums[i]<0)
            {
                nums[i]=nums[i]*(-1);
            }
        }
        int lindex=0;
        for(int i=0;i<nums.length;i++)
        {
            if(nums[i]>nums[lindex])
            {
                lindex=i;
            }
        }
        int temp = nums[nums.length-1];
         nums[nums.length-1] = nums[lindex];
        nums[lindex] = temp;
        int slindex=0;
        for(int i=0;i<nums.length-1;i++)
        {
            if(nums[i]>nums[slindex])
            {
                slindex=i;
            }
        }

        long ans= (long)nums[nums.length-1]*nums[slindex];
        if(ans>0)
        {
            return ans*100000;
        }
        else
        {
            return ans*(-100000);
        }

    }
}