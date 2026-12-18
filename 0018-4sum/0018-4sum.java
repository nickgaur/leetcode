class Solution {
    public List<List<Integer>> fourSum(int[] nums, int target) {
        int n = nums.length;
        List<List<Integer>> result = new ArrayList<>();
        Arrays.sort(nums);
        for (int i = 0; i < n-3; i++) {
            if (i > 0 && nums[i] == nums[i - 1]) {
                continue;
            }
            for (int j = i + 1; j < n-2; j++) {
                if (j > i + 1 && nums[j] == nums[j - 1]) {
                    continue;
                }
                long temp = nums[i] + nums[j];
                int p = j + 1;
                int q = n - 1;
                while (p < q) {
                    if(p > j + 1 && nums[p] == nums[p-1]){
                        p++;
                        continue;
                    }
                    long sum = nums[p] + nums[q];
                    if (sum + temp == target) {
                    List<Integer> list = new ArrayList<>();
                        list.add(nums[i]);
                        list.add(nums[j]);
                        list.add(nums[p]);
                        list.add(nums[q]);
                        result.add(list);
                        p++;
                    }
                    else if (sum + temp > target) {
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