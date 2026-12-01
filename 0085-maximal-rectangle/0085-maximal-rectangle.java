class Solution {
        static int MAH(int[] heights){
        int n=heights.length;
        int[] left=new int[n];
        Stack <int[]> st1=new Stack<>();
        int pseudo1=-1;
        for(int i=0;i<n;i++){
            if(st1.size()==0){
                left[i]=pseudo1;
            }
            else if(st1.size()>0 && st1.peek()[0]<heights[i]){
                left[i]=st1.peek()[1];
            }
            else if(st1.size()>0 && st1.peek()[0]>=heights[i]){
                while(st1.size()>0 && st1.peek()[0]>=heights[i]){
                    st1.pop();
                }
                if(st1.size()==0){
                    left[i]=pseudo1;
                }
                else{
                    left[i]=st1.peek()[1];
                }
            }
            st1.push(new int[] {heights[i],i});
        }


        int[] right=new int[n];
        Stack <int[]> st2=new Stack<>();
        int pseudo2=n;
        for(int i=n-1;i>=0;i--){
            if(st2.size()==0){
                right[i]=pseudo2;
            }
            else if(st2.size()>0 && st2.peek()[0]<heights[i]){
                right[i]=st2.peek()[1];
            }
            else if(st2.size()>0 && st2.peek()[0]>=heights[i]){
                while(st2.size()>0 && st2.peek()[0]>=heights[i]){
                    st2.pop();
                }
                if(st2.size()==0){
                    right[i]=pseudo2;
                }
                else{
                    right[i]=st2.peek()[1];
                }
            }
            st2.push(new int[] {heights[i],i});
        }
    int[] width=new int[n];
    for(int i=0;i<n;i++){
        width[i]=right[i]-left[i]-1;
    }
    int[] area=new int[n];
    for(int i=0;i<n;i++){
        area[i]=heights[i]*width[i];
    }
    int max=0;
    for(int i=0;i<n;i++){
        if(area[i]>max){
            max=area[i];
        }
    }
    return max;
    }


    public int maximalRectangle(char[][] matrix) {
        int n=matrix.length;
        int m=matrix[0].length;
        int[] ans=new int[m];
        for(int j=0;j<m;j++){
            ans[j]=matrix[0][j]-'0';
        }


    int mx=MAH(ans);
    for(int i=1;i<n;i++){
        for(int j=0;j<m;j++){
            if(matrix[i][j]=='0'){
                ans[j]=0;
            }
            else{
                ans[j]+=matrix[i][j]-'0';
            }
        }
        mx=Math.max(mx,MAH(ans));
    }
    return mx;
    }
}