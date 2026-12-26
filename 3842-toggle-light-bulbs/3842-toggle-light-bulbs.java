class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
        List<Integer> res = new ArrayList<>();
        boolean[] sw = new boolean[101];
        for (int i = 0; i < bulbs.size(); i++)
            sw[bulbs.get(i)] = !sw[bulbs.get(i)];

        for (int i = 0; i < 101; i++)
            if (sw[i])
                res.add(i);

        return res;
    }
}