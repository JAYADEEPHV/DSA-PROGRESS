class Solution 
{
    public void sortColors(int[] nums) 
    {
        int r = 0;
        int w = 0;
        int b = nums.length - 1;

        while (w <= b) {
            if (nums[w] == 0) 
            {
                int t = nums[r];
                nums[r] = nums[w];
                nums[w] = t;
                
                r++;
                w++;
            } 
            else if (nums[w] == 1) 
            {
                w++;
            } else 
            {
                int t = nums[w];
                nums[w] = nums[b];
                nums[b] = t;
                
                b--;
            }
        }
    }
}
