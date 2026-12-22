class Solution {
    public int[] searchRange(int[] arr, int target) {
        int ans[] = new int[2];
        int n = arr.length;
        int start = 0 , end = n-1;
        int first = -1 , last = -1;
        while(start<=end){
            int mid = start + (end-start)/2;
            if(arr[mid]==target){
                first = mid;
                end = mid-1;
            }
            else if(arr[mid]<target){
                start = mid+1;
            }
            else
                end = mid-1;
        }
        start = 0 ;
        end = n-1;
        while(start<=end){
            int mid = start + (end-start)/2;
            if(arr[mid]==target){
                last = mid;
                start = mid+1;
            }
            else if(arr[mid]<target){
                start = mid+1;
            }
            else
            end = mid-1;
        }
        ans[0] = first;
        ans[1] = last;
        return ans;
    }
}