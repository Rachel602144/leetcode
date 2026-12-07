// class Solution {
//     public int[][] kClosest(int[][] points, int k) {
//         int[][] result=new int[k][2]; //
//         boolean[] visited=new boolean[points.length];//[f,f,f]
//         for(int i=0;i<k;i++){
//             int min=Integer.MAX_VALUE;
//             int idx=-1;
//                 for(int j=0;j<points.length;j++){
//                     if(visited[j]==false){
//                     int dist=points[j][0]*points[j][0]+points[j][1]*points[j][1];
//                     if(dist<min){
//                         min=dist;
//                         idx=j;
//                     }
//                 }
//             }
//             visited[idx]=true;
//             result[i]=points[idx];
//         }
//         return result;
//     }
// }



class Solution {
    public int[][] kClosest(int[][] points, int k) {
        PriorityQueue<int[]> pq=new PriorityQueue<>((a,b)->b[0]-a[0]);
        for(int i=0;i<points.length;i++){
            int dist=points[i][0]*points[i][0]+points[i][1]*points[i][1];
            pq.add(new int[]{dist,points[i][0],points[i][1]});
            if(pq.size()>k){
                pq.poll();
            }
        }
        int[][] ans=new int[k][2];
        int j=0;
        while(pq.size()>0){
            int[] p=pq.peek();
            ans[j][0]=p[1];
            ans[j][1]=p[2];
            pq.poll();
            j++;
        }
        return ans;
    }
}