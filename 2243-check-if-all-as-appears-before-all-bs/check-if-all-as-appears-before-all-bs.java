class Solution {
    public boolean checkString(String s) {
        boolean sorted = true;

        for (int i = 0; i < s.length() - 1; i++) {
            if (s.charAt(i) > s.charAt(i + 1)) {
                sorted = false;
                break;
            }
        }
        return sorted;
    }
}