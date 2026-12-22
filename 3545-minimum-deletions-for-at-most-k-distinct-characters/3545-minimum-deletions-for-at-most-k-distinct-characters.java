class Solution {
    public int minDeletion(String s, int k) {
        int[] alpha = new int[26];
        for (char c : s.toCharArray())
            alpha[c - 'a']++;
        Arrays.sort(alpha);
        return Arrays.stream(alpha, 0, 26 - k).sum();
    }
}