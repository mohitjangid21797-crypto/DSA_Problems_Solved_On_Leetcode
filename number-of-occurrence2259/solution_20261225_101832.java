class Solution {
    int countFreq(int[] arr, int target) {
        // code here
        int n = arr.length , start = 0 , end = n-1 , first = -1 , last = -1;
        while(start<=end){
            int mid = start + (end-start)/2;
            int value = arr[mid];
            if(value==target){
                first = mid;
                end = mid-1;
            }
            else if(value>target){
                end = mid-1;
            }
            else{
               start = mid+1; 
            }
        }
        start = 0;
        end = n-1;
         while(start<=end){
            int mid = start + (end-start)/2;
            int value = arr[mid];
            if(value==target){
                last = mid;
                start = mid+1;
            }
            else if(value>target){
                end = mid-1;
            }
            else{
               start = mid+1; 
            }
        }
        return last-first+1;
    }
}
