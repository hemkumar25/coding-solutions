class Solution {
    public boolean rotateString(String s, String goal) {
       if (s.length() != goal.length()) {
            return false;
        }
 
        // Two empty strings already match.
        if (s.isEmpty()) {
            return true;
        }
 
        int n = s.length();
 
        // Try every possible starting position.
        for (int shift = 0; shift < n; shift++) {
            // Move the part before the cut to the end.
            String rotated =
                s.substring(shift) + s.substring(0, shift);
 
            if (rotated.equals(goal)) {
                return true;
            }
        }
 
        // No rotation matched the target.
        return false;
    }
}