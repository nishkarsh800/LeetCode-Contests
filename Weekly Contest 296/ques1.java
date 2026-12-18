class ques1 {
    public int minMaxGame(int[] nums) {
        while(nums.length>1)
        {
        int n=nums.length;
        int[] arr=new int[n/2];

        for(int i=0;i<n/2;i++)
        {
            int a=nums[2*i];
            int b=nums[2*i+1];

            if(i%2==0)
            {
                if(a<b)
                { 
                    arr[i]=a;
                }
                else
                {
                    arr[i]=b;
                }
            }
            else
            {
                if(a<b)
                {
                    arr[i]=b;
                }
                else
                {
                    arr[i]=a;
                }
            }
        }

            nums=arr;
        }
        return nums[0];
    }
}
