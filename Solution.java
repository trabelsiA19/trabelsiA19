class Solution {
    public int solution(int[] A) {
        int n = A.length;
        
        // Step 1: Mark presence of positive integers using array indices
        // We only care about numbers 1 to n+1, so we can use the array itself
        for (int i = 0; i < n; i++) {
            // If current element is positive and within range [1, n]
            if (A[i] > 0 && A[i] <= n) {
                // Mark the presence by making the value at index (A[i] - 1) negative
                int index = A[i] - 1;
                if (A[index] > 0) {
                    A[index] = -A[index];
                }
            }
        }
        
        // Step 2: Find the first positive element
        // This means the corresponding positive integer is missing
        for (int i = 0; i < n; i++) {
            if (A[i] > 0) {
                return i + 1;
            }
        }
        
        // If all numbers 1 to n are present, return n+1
        return n + 1;
    }
}