class Solution {
    public int lastStoneWeight(int[] stones) {
        //max heap
        PriorityQueue<Integer> pq=new PriorityQueue<>((a,b)->b-a);
        int n=stones.length;
        // 8 7 4 2 1 1
        for(int i=0;i<n;i++){
            pq.add(stones[i]);
        }
        while(pq.size()>1){
            int y=pq.poll();
            int x=pq.poll();
            if(x==y){
                continue;
            }
            else{
                pq.add(y-x);
            }
        }
        if(pq.size()==1){
            return pq.poll();
        }
        else{
            return 0;
        }
    }
}