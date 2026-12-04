class Solution {
    public boolean canAliceWin(int n) {
        boolean res = false;
        int c = 10;
        while(n >= c) {
            n -= c;
            c--;
            res = !res ;
        }
        return res;
    }
}