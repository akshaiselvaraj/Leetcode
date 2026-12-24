import java.util.*;

class Solution {

    class Pair {
        int i;
        int j;

        Pair(int i, int j) {
            this.i = i;
            this.j = j;
        }
    }

    public List<List<Integer>> kSmallestPairs(int[] nums1, int[] nums2, int k) {

        List<List<Integer>> ans = new ArrayList<>();

        PriorityQueue<Pair> pq = new PriorityQueue<>(
            (a, b) -> Long.compare(
                (long) nums1[a.i] + nums2[a.j],
                (long) nums1[b.i] + nums2[b.j]
            )
        );

        // Step 1: Insert the first pair from each row
        for (int i = 0; i < Math.min(nums1.length, k); i++) {
            pq.add(new Pair(i, 0));
        }
        while (k > 0 && !pq.isEmpty()) {

            Pair p = pq.poll();

            int i = p.i;
            int j = p.j;

            ans.add(Arrays.asList(nums1[i], nums2[j]));
            if (j + 1 < nums2.length) {
                pq.add(new Pair(i, j + 1));
            }

            k--;
        }

        return ans;
    }
}