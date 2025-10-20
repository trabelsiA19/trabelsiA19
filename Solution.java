class Solution {
    public int solution(int[] A) {
        int n = A.length;
        boolean[] present = new boolean[n + 1];
        
        // Mark which positive integers are present
        for (int num : A) {
            if (num > 0 && num <= n) {
                present[num] = true;
            }
        }
        
        // Find the first missing positive integer
        for (int i = 1; i <= n; i++) {
            if (!present[i]) {
                return i;
            }
        }
        
        // If all numbers 1 to n are present, return n+1
        return n + 1;
    }
}