// class Solution {
//     public int[][] kClosest(int[][] points, int k) {
//         int[][] result=new int[k][2];
//         boolean[] visited=new boolean[points.length];
//         for (int a=0;a<k;a++) {
//             int min=Integer.MAX_VALUE;
//             int minIndex=-1;
//             for (int i=0;i<points.length;i++) {
//                 if (visited[i]==false) {
//                     int dist=points[i][0]*points[i][0]+points[i][1]*points[i][1];
//                     if (dist<min) {
//                         min=dist;
//                         minIndex=i;
//                     }
//                 }
//             }
//             visited[minIndex]=true;
//             result[a]=points[minIndex];
//         }
//         return result;
//     }
// }



class Solution {
    public int[][] kClosest(int[][] points, int k) {
        int[][] result=new int[k][2]; //
        boolean[] visited=new boolean[points.length];//[f,f,f]
        for(int i=0;i<k;i++){
            int min=Integer.MAX_VALUE;
            int idx=-1;
                for(int j=0;j<points.length;j++){
                    if(visited[j]==false){
                    int dist=points[j][0]*points[j][0]+points[j][1]*points[j][1];
                    if(dist<min){
                        min=dist;
                        idx=j;
                    }
                }
            }
            visited[idx]=true;
            result[i]=points[idx];
        }
        return result;
    }
}