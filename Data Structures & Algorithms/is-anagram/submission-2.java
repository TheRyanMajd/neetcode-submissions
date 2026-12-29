class Solution {
    public boolean isAnagram(String s, String t) {
        if (s.length() != t.length()) {
            return false;
        } // base case if the length isn't the same
        int[] counts = new int[26];
        for (int i = 0; i < s.length(); i++) {
            counts[(s.charAt(i) - 'a')] += 1;
            counts[(t.charAt(i) - 'a')] -= 1;
    // Increment the count for s.charAt(i)
    // Decrement the count for t.charAt(i)
        }
        for (int n : counts) {
            if (n != 0) return false;
        }
        return true;
    }
}


