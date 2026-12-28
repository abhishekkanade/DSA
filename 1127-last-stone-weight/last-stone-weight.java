class Solution {
    public int lastStoneWeight(int[] stones) {
        PriorityQueue<Integer> pq = new PriorityQueue<>(Collections.reverseOrder());
        for(int i=0; i<stones.length; i++){
            pq.add(stones[i]);
        }

        while(pq.size()>1){
            int n1=pq.poll();
            int n2=pq.poll();
            int ans = n1-n2;

            if(ans!=0) pq.add(ans);
        }

        if(pq.size()!=0) return pq.poll();
        else return 0;
    }
}