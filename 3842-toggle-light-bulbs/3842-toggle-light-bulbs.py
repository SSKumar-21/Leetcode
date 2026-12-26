class Solution:
    def toggleLightBulbs(self, bulbs: list[int]) -> list[int]:
        res = []
        for i in bulbs:
            if bulbs.count(i) % 2 != 0:
                res.append(i)
        res = set(res)
        res = list(res)
        res.sort()
        return res