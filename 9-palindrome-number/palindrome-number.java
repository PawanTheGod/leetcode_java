class Solution {
    public boolean isPalindrome(int n) {

        int num = Math.abs(n);
        int reverse = 0;
        while(num!= 0)
        {
        int lastDigit = num%10;
        reverse = reverse*10 + lastDigit ;
        num = num/10;
        }
        if(reverse == n){
            return true;
        }else{
            return false;
        }
    }
}