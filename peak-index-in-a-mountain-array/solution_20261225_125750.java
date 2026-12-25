class Solution {
    public int peakIndexInMountainArray(int[] arr) {
        int n = arr.length;
        int start = 0  ,end = n-1;
        int ans = 0;
        while(start<=end){
            int mid= end + (start-end)/2;
            int value = arr[mid];
            if(value>arr[mid-1]&&value>arr[mid+1]){
              ans = mid;
              break;
            }
            else if(value<arr[mid-1]){
                end = mid-1;
            }
            else{
                start = mid+1;
            }
        }
        return ans;
    }
}