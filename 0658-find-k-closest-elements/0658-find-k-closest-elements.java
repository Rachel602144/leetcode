class Solution {
    public List<Integer> findClosestElements(int[] arr, int k, int x) {
        PriorityQueue<int[]> pq=new PriorityQueue<>((a,b)->{
            if(a[0]!=b[0]){
                return b[0]-a[0];
            }
            else{
                return b[1]-a[1];
            }
        });
        int n=arr.length;
        for(int i=0;i<n;i++){
            int diff=Math.abs(x-arr[i]);
            pq.add(new int[] {diff,arr[i]});
            if(pq.size()>k){
                pq.poll();
            }
        }
        ArrayList<Integer> list = new ArrayList<>();
        while(pq.size()>0){
            int[] p=pq.peek();
            list.add(p[1]);
            pq.poll();
        }
        Collections.sort(list);
        return list;
    }
}