class Solution {
    public boolean isPalindrome(int x) {
        if (palin(x) == x)
            return true;
        else
            return false;

    }

    int palin(int x) {
        int rev=0;
         while(x > 0) {
            int rem = x % 10;
            rev = rev * 10 + rem;
            x = x / 10;
        }
        return rev;
    }
}