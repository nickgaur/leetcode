class Solution {
    public int minDeletion(String s, int k) {
        int chars[] = new int[26];
        for (int i = 0; i < s.length(); i++) {
            char ch = s.charAt(i);
            chars[ch - 'a']++;
        }
        ArrayList<Integer> list = new ArrayList<>();
        for (int i = 0; i < 26; i++) {
            if (chars[i] > 0) {
                list.add(chars[i]);
            }
        }
        
        if (list.size() <= k) {
            return 0;
        }
        Collections.sort(list);
        int res = 0;
        for (int i = 0; i < list.size() - k; i++) {
            res += list.get(i);
        }
        return res;

    }
}