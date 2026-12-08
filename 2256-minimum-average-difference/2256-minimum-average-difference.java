class Solution {
    public int minimumAverageDifference(int[] nums) {
        if(nums.length==1) 
        {
            return 0;
        }
        
        long s=0;
        for (int i=0;i<nums.length;i++) 
        {
            s=s+nums[i];
        }
        long m=Long.MAX_VALUE,a=0;
        int r=0;
        for (int i=0;i<nums.length;i++) 
        {
            a=a+nums[i];
            long leftAvg=a/(i+1);
            long rightAvg=(i==nums.length-1)?0:(s-a)/(nums.length-i-1);
            long b=Math.abs(leftAvg-rightAvg);
            if (b<m) 
            {
                m=b;
                r=i;
            }
        }
        
        return r;
    }
}
