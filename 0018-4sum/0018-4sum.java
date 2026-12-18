class Solution {
    public List<List<Integer>> fourSum(int[] nums, int target) {
        int n = nums.length;
        List<List<Integer>> result = new ArrayList<>();
        Arrays.sort(nums);
        if((target < 0 && nums[0] > 0) || (target > 0 && nums[n-1] < 0)){
            return result;
        }
        for (int i = 0; i < n; i++) {
            if (i > 0 && nums[i] == nums[i - 1]) {
                continue;
            }
            for (int j = i + 1; j < n; j++) {
                if (j > i + 1 && nums[j] == nums[j - 1]) {
                    continue;
                }
                int p = j + 1;
                int q = n - 1;
                while (p < q) {
                    if(p > j + 1 && nums[p] == nums[p-1]){
                        p++;
                        continue;
                    }
                    List<Integer> list = new ArrayList<>();
                    int sum = nums[i] + nums[j] + nums[p] + nums[q];
                    if (sum == target) {
                        list.add(nums[i]);
                        list.add(nums[j]);
                        list.add(nums[p]);
                        list.add(nums[q]);
                        result.add(list);
                    }
                    if (sum > target) {
                        q--;
                    } else {
                        p++;
                    }

                }
            }
        }
        return result;
    }
}