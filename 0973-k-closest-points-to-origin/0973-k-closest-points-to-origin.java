class Solution {
    public int[][] kClosest(int[][] points, int k) {
        int[][] result=new int[k][2];
        boolean[] visited=new boolean[points.length];

        for (int a=0;a<k;a++) {

            int min=Integer.MAX_VALUE;
            int minIndex=-1;

            for (int i=0;i<points.length;i++) {
                if (visited[i] == false) {
                    int dist=points[i][0]*points[i][0]+points[i][1]*points[i][1];
                    if (dist<min) {
                        min=dist;
                        minIndex=i;
                    }
                }
            }

            visited[minIndex]=true;
            result[a]=points[minIndex];
        }
        return result;
    }
}