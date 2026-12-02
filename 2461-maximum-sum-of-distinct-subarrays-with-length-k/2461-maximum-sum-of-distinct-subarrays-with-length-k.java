class Solution {
    public long maximumSubarraySum(int[] nums, int k) {
        int size = nums.length;
        int left = 0;
        int right = 0;

        long windowSum = 0;
        long maxSum = 0;

        HashSet<Integer> set = new HashSet<>();

        while (right < size){

            while(set.contains(nums[right])){
                set.remove(nums[left]);
                windowSum -= nums[left];
                left++;
            }

            set.add(nums[right]);
            windowSum += nums[right];
            
            if (right-left+1 < k){
                right++;
            }
            else if (right-left+1 == k){
                maxSum = Math.max(maxSum, windowSum);
                set.remove(nums[left]);
                windowSum -= nums[left];
                left++;
                right++;
            }
        }
        return maxSum;
    }
}