class Solution {
    public int[] frequencySort(int[] nums) {
        PriorityQueue<int[]> pq=new PriorityQueue<>((a,b)->{
            if(a[0]!=b[0]){
                return a[0]-b[0];
            }
            else{
                return b[1]-a[1];
            }
        });
        HashMap<Integer,Integer> map=new HashMap<>();
        int n=nums.length;
        int[] ans=new int[n];
        int idx=0;
        for(int i=0;i<n;i++){
            map.put(nums[i],map.getOrDefault(nums[i],0)+1);
        }
        for(Map.Entry<Integer,Integer> entry:map.entrySet()){
            pq.add(new int[] {entry.getValue(), entry.getKey()});
        }
        while(pq.size()>0){
            int freq=pq.peek()[0];
            int ele=pq.peek()[1];
            for(int i=idx;i<idx+freq;i++){
                ans[i]=ele;
            }
            pq.poll();
            idx=idx+freq;
        }
        return ans;
    }
}