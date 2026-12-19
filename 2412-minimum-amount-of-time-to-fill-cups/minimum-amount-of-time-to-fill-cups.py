class Solution(object):
    def fillCups(self, amount):
        time = 0
        while amount[0] + amount[1] + amount[2] > 0:
            amount.sort()
            if amount[1] > 0:
                amount[2] -= 1
                amount[1] -= 1
            else:
                amount[2] -= 1

            time += 1
        return time