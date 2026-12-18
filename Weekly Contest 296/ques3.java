class Solution {
    public int[] arrayChange(int[] nums, int[][] operations) {
        int[] pos = new int[1000001];

        for(int i=0;i<nums.length;i++)
        {
            pos[nums[i]]=i;
        }

        for(int i=0;i<operations.length;i++)
        {
            int old=operations[i][0];
            int newVal=operations[i][1];

            int index=pos[old];

            nums[index]=newVal;

            pos[newVal]=index;
            pos[old]=0;
        }

        return nums;
    }
}

   