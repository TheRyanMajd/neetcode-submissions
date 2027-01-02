class Solution {
    public int[] countBits(int n) {
        if (n == 0) {
            int[] ans = new int[1];
            ans[0] = 0;
            return ans;
        }
        int[] ans = new int[n+1];
        ans[0] = 0;
        for (int i = 1; i <= n; i++) {
            ans[i] = computeBitsAndCountOnes(i);
        }
        return ans;
    }


    public int computeBitsAndCountOnes(int n) {
        String binary = Integer.toBinaryString(n); 
        int ans = 0;
        for (char c : binary.toCharArray()) {
            if (c == '1') ans++;
        }
    return ans;
    }
}

