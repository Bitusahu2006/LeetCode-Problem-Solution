class Solution {
    public boolean isPowerOfTwo(int n) {
        // Base Case
        if (n == 1) {
            return true;
        }
        if (n <= 0 || n % 2 != 0) {
            return false;
        }
        // Recursive Call
        return isPowerOfTwo(n / 2);
    }
}
