class Solution {
    public List<String> topKFrequent(String[] words, int k) {
        HashMap<String,Integer> map = new HashMap<>();

        for(String s : words){
            map.put(s,map.getOrDefault(s,0)+1);
        }
        PriorityQueue<String> pq = new PriorityQueue<>((a,b) -> {
            if(!map.get(b).equals(map.get(a))){
                return Integer.compare(map.get(a),map.get(b));
            }
            return b.compareTo(a);
        });

        for(String word : map.keySet()){
            pq.add(word);

            if(pq.size()>k){
                pq.poll();
            }
        }

        List<String> ans = new ArrayList<>();

        while(!pq.isEmpty()){
            ans.add(pq.poll());
        }

        Collections.reverse(ans);

        return ans;
    }
}