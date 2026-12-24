class Solution {
    public int searchInsert(int[] arr, int target) {
        int index = arr.length;
        int n = arr.length;
        int start = 0  , end = n-1;
        while(start<=end){
            int mid = start + (end-start)/2;
            if(arr[mid]==target){
                index = mid;
                break;
            }
            else if(arr[mid]>target){
                index = mid;
                end = mid-1;
            }
            else{
                start = mid+1;
            }
        }
        return index;

    }
}