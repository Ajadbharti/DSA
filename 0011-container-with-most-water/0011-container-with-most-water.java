class Solution {
    public int maxArea(int[] height) {

        int n=height.length;
        int max=0;
        int s=0;
        int e=n-1;
    
        while(s<= e){
            int b=e-s;
            int l=Math.min(height[s],height[e]);
            int area=b*l;
            max=Math.max(area,max);
           if(height[s] < height[e]){
            s++;
            } 
            else{
                e--;
            }  
            

        }

        return max;
    }
}