class Solution {
    public boolean isvowel(char ch){
        return "aeiouAEIOU".indexOf(ch) != -1;
    }
    public String reverseVowels(String s) {
        char[] arr=s.toCharArray();

        int st=0;
        int e = arr.length-1;

        while(st <= e){
            while(st < e && !isvowel(arr[st])){
                st++;
            }
            while(st < e && !isvowel(arr[e])){
                e--;
            }
            char temp=arr[st];
            arr[st]=arr[e];
            arr[e]=temp;
            e--;
            st++;
        }
        return new String(arr);

    }
}