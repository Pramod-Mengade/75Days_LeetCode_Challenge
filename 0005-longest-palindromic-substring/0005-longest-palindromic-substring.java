class Solution {
    int maxLength = 0;
    int start = 0;
    public String longestPalindrome(String s) {
        int i = 0;
        while(i < s.length()){
            expansion(s,i,i);
            expansion(s,i,i+1);

            i++;
        }
        return s.substring(start , start+maxLength);
    }

    public void expansion(String s, int left , int right){

        while(left >= 0 && right < s.length() && s.charAt(left) == s.charAt(right)){
            left--;
            right++;

            int length = right-left-1;

            if(length > maxLength){
                maxLength = length;
                start = left+1;
            }
        }
    }
}