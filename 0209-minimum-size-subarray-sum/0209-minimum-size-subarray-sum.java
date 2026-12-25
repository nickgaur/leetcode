class Solution {
    public int minSubArrayLen(int target, int[] arr) {
        int n = arr.length;
        int res = Integer.MAX_VALUE;
        int curr = 0;
        // for(int i =0 ; i < n; i++){
        //     int sum = 0;
        //     for(int j = i ; j < n ;j++){
        //         sum += nums[j];
        //         if(sum >= target){
        //             res = Math.min(res, j-i + 1);
        //         }
        //     }
        // }
        // if(res == Integer.MAX_VALUE){
        //     return 0;
        // }
        // return res;

        // int i = 0 ;
        int j = 0;
        int sum = 0;
        for (int i = 0; i < n; i++) {
            sum = sum + arr[i];
            if (sum >= target) {
                res = Math.min(res, i - j + 1);
                while (sum >= target) {
                    sum = sum - arr[j];
                    j++;
                    if (sum >= target) {
                        res = Math.min(res, i - j + 1);
                    }
                }
            }
        }
        if (res == Integer.MAX_VALUE) {
            return 0;
        }
        return res;
    }
}