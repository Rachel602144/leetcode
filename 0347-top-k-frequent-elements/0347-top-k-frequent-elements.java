class Solution {
    public int[] topKFrequent(int[] nums, int k) {
        HashMap<Integer,Integer> map=new HashMap<>();
        PriorityQueue<int[]> pq=new PriorityQueue<>((a,b)->a[0]-b[0]);
        //ArrayList<Integer> ans=new ArrayList<>();
        int[] ans=new int[k];
        int idx=0;
        int n=nums.length;
        for(int i=0;i<n;i++){
            map.put(nums[i],map.getOrDefault(nums[i],0)+1);
        }
        for(Map.Entry<Integer,Integer> entry:map.entrySet()) {
         pq.add(new int[] {entry.getValue(), entry.getKey()} );
         if(pq.size()>k){
            pq.poll();
         }
        }
        while(pq.size()>0){
            ans[idx]=pq.poll()[1];
            idx++;
        }
        return ans;
    }
}