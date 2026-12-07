class Solution {
    public long shadowPairs(int[] nums) {
        Deque<int[]> stack = new ArrayDeque<>();
        long count = 0;
        long total = 0;
        for (int i = 0; i < nums.length; i++) {
            int curr = nums[i];
            while (!stack.isEmpty() && stack.peek()[0] > curr) {
                total -= stack.pop()[1];
            }

            if (!stack.isEmpty() && stack.peek()[0] == curr) {
                int[] group = stack.pop();
                count += total - group[1];
                group[1]++;
                total++;
                stack.push(group);
            } else {
                count += total;
                stack.push(new int[]{curr, 1});
                total++;
            }
        }
        return count;
    }
}
