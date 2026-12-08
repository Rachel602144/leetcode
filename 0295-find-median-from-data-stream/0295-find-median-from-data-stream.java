// class MedianFinder {
//     PriorityQueue<Integer> pq=new PriorityQueue<>();
    
//     public MedianFinder() {
        
//     }
    
//     public void addNum(int num) {
//         pq.add(num);
        
//     }
    
//     public double findMedian() {
//         int num1=0;
//         int n=1;
//         int num2=0;
//         double result=0;
//         PriorityQueue<Integer> temp = new PriorityQueue<>(pq);
//         if(pq.size() % 2 ==0){
//             n=pq.size();
//             while(temp.size()> 0){
//                 if(temp.size()==(n/2)+1 ){
//                     num1=temp.poll();
//                 }
//                 if(temp.size()==n/2){
//                     num2=temp.poll();
//                     result=(num1+num2)/2.0;
//                     break;
// }
//                 else{
//                     temp.poll();
//                 }
//             }
//         }
//         else{
//             n=pq.size();
//             while(temp.size()> 0){
//                 if(temp.size()==(n+1)/2){
//                   num1=temp.poll();
//                  result=num1;
//                  break;
// }
//                 else{
//                     temp.poll();
//                 }
//             }
//         }
//         return result;
//     }
// }


class MedianFinder {
    PriorityQueue<Integer> q1 = new PriorityQueue<>((a,b)->b-a);
    PriorityQueue<Integer> q2 = new PriorityQueue<>();

    public MedianFinder() {

    }

    public void addNum(int num) {
        if(q1.isEmpty() || q1.peek()>num){
            q1.add(num);
        }
        else{
            q2.add(num);
        }
        if(q1.size()>q2.size()+1) {
            q2.add(q1.peek());
            q1.poll();
        }
        else if(q2.size()>q1.size()+1) {
            q1.add(q2.peek());
            q2.poll();
        }
    }
    public double findMedian() {
        if(q1.size()==q2.size()){
            return (q1.peek()+q2.peek())/2.0;
        }
        else if(q1.size()>q2.size()) {
            return q1.peek();
        }
        else {
            return q2.peek();
        }
    }
}



/**
 * Your MedianFinder object will be instantiated and called as such:
 * MedianFinder obj = new MedianFinder();
 * obj.addNum(num);
 * double param_2 = obj.findMedian();
 */