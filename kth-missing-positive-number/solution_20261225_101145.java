class Solution {
    public int findKthPositive(int[] arr, int k) {
        int n = arr.length;
        int start = 0 , end = n-1;
        int index = n;
        while(start<=end){
            int mid = start + (end-start)/2;
            int num = arr[mid]-mid-1;
            if(num==k||num>k){
                index = mid;
                end = mid-1;
            }
            else{
                start = mid+1;
            }
        }
        return index + k;
    }
}