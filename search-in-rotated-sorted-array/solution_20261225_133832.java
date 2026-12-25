class Solution {
    public int search(int[] arr, int target) {
        int n = arr.length;
        int start = 0 , end = n-1;
        int ans = -1;
        while(start<=end){
            int mid = start + (end-start)/2;
            int value = arr[mid];
            if(value==target){
                ans = mid;
                break;
            }
            // Now checks that array is left side sorted or right side sorted:
            // value>arr[start]--> left side sorted
            else if(value>=arr[start]){
                // checks that target value comes in range of left sorted array:
                // if  arr[start]<=target<=arr[mid]  --> the end = mid-1
                if(target>=arr[start]&&target<=arr[mid]){
                    end = mid-1;
                }
                // else start = mid+1;
                else{
                    start = mid+1;
                }

            }
            // else if it is right side sorted then :
            else{
                // Now checks that target comes in range of right side sorted array or not:
                // if arr[mid+1]<=target<=arr[end] then start = mid+1
                if(target>=arr[mid+1]&&target<=arr[end]){
                    start = mid+1;
                }
                // else end = mid-1;
                else{
                    end = mid-1;
                }
            }
        }
        return ans;
        
    }
}