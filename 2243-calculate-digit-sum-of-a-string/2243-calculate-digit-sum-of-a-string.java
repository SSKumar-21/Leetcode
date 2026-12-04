class Solution {
    public String digitSum(String s, int k) {
        int n = s.length();
        StringBuilder str = new StringBuilder(s);
        while (n > k) {
            StringBuilder res = new StringBuilder();
            for (int i = 0; i < n; i += k) {
                int sum = 0;
                for (int j = i; j < i + k && j < n; j++) {
                    sum += str.charAt(j) - '0';
                }
                res.append(sum);
            }
            str = res;
            n = str.length();
        }
        return str.toString();
    }
}