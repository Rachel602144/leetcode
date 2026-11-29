// class Solution {
//     public List<Integer> countSmaller(int[] nums) {
//         List<Integer>list=new ArrayList<>();
//         Stack<Integer> st=new Stack<>();
//         int c=0;
//         int n=nums.length;
//         for(int i=n-1;i>=0;i--){
//             c=0;
//             if(st.size()==0){
//                 list.add(c);
//             }
//             else if(st.size()>0 && st.peek()<nums[i]){
//                 st.pop();
//                 c=1;
//                 while(st.size()>0 && st.peek()<nums[i]){
//                     c++;
//                 }
//                 if(st.size()==0){
//                     list.add(c);
//                 }
//                 else{
//                     list.add(c);
//                 }
//             }
//             else if(st.size()>0 && st.peek()>nums[i]){
//                 st.pop();
//                 while(st.size()>0 && st.peek()>nums[i]){
//                     st.pop();
//                 }
//                 if(st.size()==0){
//                     list.add(c);
//                 }
//                 else{
//                     list.add(c);
//                 }
//             }
//         }
//         return list;
//     }
// }



class Solution {
    int[] count;
    int[] index;
    int[] temp;

    public List<Integer> countSmaller(int[] nums) {
        int n = nums.length;

        count = new int[n];
        index = new int[n];
        temp = new int[n];

        for (int i = 0; i < n; i++) {
            index[i] = i;
        }

        mergeSort(nums, 0, n - 1);

        List<Integer> list = new ArrayList<>();

        for (int x : count) {
            list.add(x);
        }

        return list;
    }

    public void mergeSort(int[] nums, int left, int right) {
        if (left >= right) {
            return;
        }

        int mid = left + (right - left) / 2;

        mergeSort(nums, left, mid);
        mergeSort(nums, mid + 1, right);

        merge(nums, left, mid, right);
    }

    public void merge(int[] nums, int left, int mid, int right) {
        int i = left;
        int j = mid + 1;
        int k = left;

        int rightCount = 0;

        while (i <= mid && j <= right) {
            if (nums[index[j]] < nums[index[i]]) {
                temp[k++] = index[j];
                rightCount++;
                j++;
            } else {
                count[index[i]] += rightCount;
                temp[k++] = index[i];
                i++;
            }
        }

        while (i <= mid) {
            count[index[i]] += rightCount;
            temp[k++] = index[i];
            i++;
        }

        while (j <= right) {
            temp[k++] = index[j];
            j++;
        }

        for (int x = left; x <= right; x++) {
            index[x] = temp[x];
        }
    }
}