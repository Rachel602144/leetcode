// class Solution {
//     public int[] arrayChange(int[] nums, int[][] operations) {
//         int n=operations.length;
//         for(int i=0;i<n;i++){
//             for(int j=0;j<nums.length;j++){
//                 int num=nums[j];
//                 if(num==operations[i][0]){
//                     nums[j]=operations[i][1];
//                 }
//             }
//         }
//         return nums;
//     }
// }



class Solution {
    public int[] arrayChange(int[] nums, int[][] operations) {
        int n=operations.length;
        HashMap<Integer,Integer> map=new HashMap<>();
        for(int j=0;j<nums.length;j++){
            map.put(nums[j],j);
        }
        for(int i=0;i<n;i++){
            int num=operations[i][0];
            int j=map.get(num);
            nums[j]=operations[i][1];
            map.remove(num);
            map.put(operations[i][1],j);
        }
        return nums;
    }
}
