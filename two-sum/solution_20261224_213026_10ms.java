class Solution {
    public int[] twoSum(int[] nums, int target) {
        ArrayList<Integer> arr = new ArrayList<>();
        for(int i = 0 ; i<nums.length ; i++){
            arr.add(nums[i]);
        }
        arr.sort(null);
        int n = arr.size();
        int start = 0 , end = n-1;
        int ans[] = new int[2];
        while(start<end){
           int sum = arr.get(start) + arr.get(end);
           if(sum==target){
            ans[0] = arr.get(start);
            ans[1] = arr.get(end);
            break;
           }
           else if(sum>target){
            end--;
           }
           else{
            start++;
           }
        }
        for(int i = 0 ; i<nums.length ; i++){
            if(ans[0]==nums[i]){
                ans[0] = i;
                break;
            }
        }
        for(int i = 0 ; i<nums.length ; i++){
            if(ans[1]==nums[i]&&i!=ans[0]){
                ans[1] = i;
                break;
            }
        }
        return ans;
    }
}