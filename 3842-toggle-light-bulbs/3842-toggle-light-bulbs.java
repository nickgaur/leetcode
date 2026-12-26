class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
        int n = bulbs.size();
        List<Integer> res = new ArrayList<>();
        HashSet<Integer> set = new HashSet<>();
        for(int i = 0 ; i < n; i++){
            int count = 0;
            for(int j = 0; j < n; j++){
                if(bulbs.get(j) == bulbs.get(i)){
                    count++;
                }
            }
            if(count % 2 == 1){
                set.add(bulbs.get(i));
            }
        }
       for(int i: set){
res.add(i);
       }
        Collections.sort(res);
        return res;
    }
}