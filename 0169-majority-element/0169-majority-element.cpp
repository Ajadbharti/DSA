class Solution {
public:
    int majorityElement(vector<int>& nums) {
        map<int,int>map;
        int n=nums.size();
        for(int i=0;i<n;i++){
            map[nums[i]]++;

        }
        int ans=-1;
        for(auto x:map){
            if(x.second > n/2){
                ans=x.first;
            }
        }
        return ans;
    }
};