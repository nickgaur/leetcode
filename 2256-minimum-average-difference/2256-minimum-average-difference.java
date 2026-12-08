class Solution {
    public int minimumAverageDifference(int[] nums) {
        int n = nums.length;
        int res = -1;
        long minVal = Integer.MAX_VALUE;
        // NAIVE APPROACH
        // for (int i = 0; i < n; i++) {
        //     int absDiff = 0;
        //     for (int j = 0; j < i+1; j++) {
        //         absDiff += nums[j];
        //     }
        //     int sum = 0;
        //     for (int j = i+1; j < n; j++) {
        //         sum += nums[j];
        //     }
        //     absDiff = (absDiff / (i + 1));
        //     sum = i == n-1 ? 0 : sum/(n-i-1);
        //     if(Math.abs(absDiff - sum) < minVal){
        //         minVal = Math.abs(absDiff - sum);
        //         res = i;
        //     }
        // }
        // return res;

        long prefixSum[] = new long[n];
        prefixSum[0] = nums[0];
        for (int i = 1; i < n; i++) {
            prefixSum[i] = prefixSum[i - 1] + nums[i];
        }
        long leftAbsDiff = 0;
        long rightAbsDiff = 0;
        for (int i = n; i >= 1; i--) {
            leftAbsDiff = Math.round((long)(prefixSum[i - 1]) / (long)(i));
            if (i == n) {
                rightAbsDiff = 0;
            } else {
                rightAbsDiff = Math.round((long)(prefixSum[n - 1] - prefixSum[i - 1]) / (long)(n - i));
            }
            long currAvg = Math.abs(leftAbsDiff - rightAbsDiff);
            if (currAvg <= minVal) {
                minVal = currAvg;
                res = i - 1;
                System.out.println("minVal: " + minVal);
                System.out.println("res: " + res);
            }
        }
        return res;
    }
}