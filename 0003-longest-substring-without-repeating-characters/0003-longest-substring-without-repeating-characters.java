class Solution {
    public int lengthOfLongestSubstring(String s) {
        int n=s.length();
        int max=-1;
        if(s.isEmpty()){
            return 0;
        }

        for(int i=0;i<n;i++){
            HashSet<Character> set =new HashSet<>();
            for(int j=i;j<n;j++){
                char ch=s.charAt(j);
                if(set.contains(ch)){
                    break;
                }
                set.add(ch);
                int len=j-i+1;

                if(len > max){
                    max=len;
                }

            }
        }
        return max;
        
    }
}