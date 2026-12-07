class Solution {
    public void moveZeroes(int[] nums) {
        int n=nums.length;
        // int i=0;
        // int j=1;
        // while(i< n && j< n){
        //     if(nums[i] == 0 && nums[j] == 0){
        //         j++;
        //     }
        //     else{
        //         int t=nums[i];
        //         nums[i]=nums[j];
        //         nums[j]=t;
        //         i++;
        //     }
        // }
       
       int x = 0;
       for(int i=0;i<n;i++){
        if(nums[i] != 0){
            nums[x] = nums[i];
            x++;
        }
       }

       while(x<n){
        nums[x]=0;
        x++;
       }
       return;
        
    }
}