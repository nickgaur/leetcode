class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
        int n = bulbs.size();
        List<Integer> res = new ArrayList<>();
        int arr[] = new int[101];
        for (int i = 0; i < n; i++) {
            arr[bulbs.get(i)]++;
        }
        for(int i = 0; i <= 100 ; i++){
            if(arr[i] % 2 == 1){
                res.add(i);
            }
        }
        return res;
    }
}