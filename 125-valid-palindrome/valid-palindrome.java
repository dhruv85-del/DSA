class Solution {
    public boolean isPalindrome(String s) {
        s=s.toLowerCase().replaceAll("[^a-z0-9]","");
        int left=0;
        int right=s.length()-1;
        boolean isPallindrome=true;
        while(left<right){
            if(s.charAt(left)==s.charAt(right)){
                left++;
                right--;
            }else {
                isPallindrome=false;
                return isPallindrome;
            }
        }
        return isPallindrome;
    }
}