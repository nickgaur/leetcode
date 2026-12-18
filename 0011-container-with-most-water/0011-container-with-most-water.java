class Solution {
    public int maxArea(int[] height) {
        int n = height.length;
        int res = 0;
        // for(int i =0 ; i < n; i++){
        //     int curr = 0;
        //     for(int j = i + 1 ; j < n; j++){
        //         curr = Math.min(height[i], height[j]) * (j-i);
        //     res = Math.max(curr, res);
        //     }
        // }
        int left =0;
        int right = n - 1;
        while(left < right){
            res = Math.max(res, Math.min(height[left], height[right]) * (right - left));
            if(height[left] < height[right]){
                left++;
            }
            else{
                right--;
            }
        } 
        return res;
    }
}