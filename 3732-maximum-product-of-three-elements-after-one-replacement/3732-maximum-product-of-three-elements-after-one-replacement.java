class Solution {
    public long maxProduct(int[] nums) {
        int n = nums.length;
        int largest = nums[0] < 0 ? -nums[0] : nums[0];
        int second = -1;
        for (int i = 1; i < n; i++) {
            if (nums[i] < 0) {
                nums[i] *= -1;
            }
            System.out.println(nums[i]);
            if (nums[i] >= largest) {
                second = largest;
                largest = nums[i];
            } else {
                if (second == -1) {
                    second = nums[i];
                } else if (nums[i] > second) {
                    second = nums[i];
                }
            }
        }
        System.out.println(largest + ":" + second);
        // Arrays.sort(nums);
        long res = (long) (largest) * (long) (second) * (long) (100000);
        return res;

    }
}