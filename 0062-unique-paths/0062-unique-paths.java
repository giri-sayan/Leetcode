class Solution {
    // public int uniquePaths(int m, int n) {
    //     if(n==1||m==1)return 1;
    //     return uniquePaths(m,n-1) + uniquePaths(m-1,n);
    // }
    
    public int uniquePaths(int m, int n){
        if(n==1 && m==1)return 1;
        if(n==0 || m==0)return 0;
        return uniquePaths(m,n-1)+uniquePaths(m-1,n);
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna