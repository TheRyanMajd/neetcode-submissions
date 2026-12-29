// import java.util.HashSet;
// import java.util.Set;
class Solution {
    public boolean hasDuplicate(int[] nums) {
        // build something in O(n) time
        Set<Integer> seen = new HashSet<>();

        for (int num : nums) {
            if (!seen.add(num)) {
                return true;
            }
        }
        return false;

    }
}