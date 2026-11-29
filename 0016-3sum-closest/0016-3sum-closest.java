class Solution {
    public int threeSumClosest(int[] nums, int target) {
        Arrays.sort(nums);
        int n = nums.length;
        // if (target < nums[0] && nums[n - 1] > 0) {
        //     return nums[0] + nums[1] + nums[2];
        // }
        // if (target < nums[0] && nums[n - 1] < 0) {
        //     return nums[n - 1] + nums[n - 2] + nums[n - 3];
        // }
        // if(target > nums[n-1]){
        //     return nums[n-1] + nums[n-2] + nums[n-3];
        // }
        int res = nums[0] + nums[1] + nums[2];
        for (int i = 0; i < n; i++) {
            int j = i + 1;
            int k = n - 1;
            while (j < k) {
                int temp = nums[i] + nums[j] + nums[k];
                if(Math.abs(target - temp) < Math.abs(target - res)){
                    res = temp;
                }
                if (temp == target) {
                    return target;
                } else if (temp > target) {
                    k--;
                } else {
                    j++;
                }
                // res = temp;
            }
        }
        return res;
    }
}