class Solution {
    public int[] arrayChange(int[] nums, int[][] operations) {
        int n = nums.length;
        int m = operations.length;
        // NAIVE APPROACH
        // for(int i = 0 ; i < n; i++){
        //     for(int j = 0 ; j < m ; j++){
        //         if(nums[i] == operations[j][0]){
        //             nums[i] = operations[j][1];
        //         }
        //     }
        // }

        // EFFICIENT APPROACH
        HashMap<Integer, Integer> map = new HashMap<>();
        for (int i = 0; i < n; i++) {
            map.put(nums[i], i);
        }
        for (int i = 0; i < m; i++) {
            if(map.containsKey(operations[i][0])){
                int index = map.get(operations[i][0]);
                nums[index] = operations[i][1];
                map.put(operations[i][1], index);
            }
        }
        return nums;
    }
}