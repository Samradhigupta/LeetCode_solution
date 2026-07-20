class Solution {
    public boolean isPalindrome(int x) {
        if (x < 0) return false;

        int original = x;
        int reverse = 0;

        while (x != 0) {
            int digit = x % 10;
            reverse = reverse * 10 + digit;
            x /= 10;
        }

        return original == reverse;
    }
public static void main(String[] args) {
        Solution solution = new Solution();
        int number = 121; 
        boolean result = solution.isPalindrome(number);
        System.out.println(number + " is a palindrome: " + result);
    }



}