class Solution {
    public int minDeletion(String s, int k) {
        HashMap<Character, Integer> map = new HashMap<>();
        int minVal = Integer.MAX_VALUE;
        for (int i = 0; i < s.length(); i++) {
            char ch = s.charAt(i);
            if (map.containsKey(ch)) {
                map.put(ch, map.get(ch) + 1);
            }
            else{
                map.put(ch, 1);
            }
        }
        int arr[] = new int[map.size()];
        int i = 0;
        for(char ch: map.keySet()){
            arr[i++] = map.get(ch);
        }
        if(map.size() <= k){
            return 0;
        }
        Arrays.sort(arr);
        int res = 0;
        for(i = 0 ; i < arr.length - k; i++){
res += arr[i];
        }
        return res;

        
    }
}