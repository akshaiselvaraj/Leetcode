class Solution {
    public int nthUglyNumber(int n) {
        PriorityQueue<Long> pq = new PriorityQueue<>();
        HashSet<Long> set = new HashSet<>();
        pq.add(1L);
        set.add(1L);
        long current = 0;
        for(int i=0; i<n; i++){
            current = pq.poll();
            long a = current*2;
            long b = current*3;
            long c = current*5;

            if(set.add(a)){
                pq.add(a);
            }
            if(set.add(b)){
                pq.add(b);
            }
            if(set.add(c)){
                pq.add(c);
            }
        }
        return (int) current;

    }
}