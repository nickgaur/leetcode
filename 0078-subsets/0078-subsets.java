class Solution {
    static List<List<Integer>> helper(int[] nums, int index) {
        List<List<Integer>> result = new ArrayList<>();
        if (index >= nums.length) {
            result.add(new ArrayList<>());
            return result;
        }
        result = helper(nums, index + 1);
        List<List<Integer>> finalResult = new ArrayList<>();
        for (List<Integer> list : result) {
            finalResult.add(list);
            List<Integer> temp = new ArrayList<>();
            temp.add(nums[index]);
            for (int i : list) {
                temp.add(i);
            }
            finalResult.add(temp);
        }
        return finalResult;
    }

    public List<List<Integer>> subsets(int[] nums) {
        List<List<Integer>> result = new ArrayList<>();
        result = helper(nums, 0);
        return result;
    }
}