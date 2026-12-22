class Solution {
    public int minDeletion(String s, int k) {
        int chars[] = new int[26];
        for (int i = 0; i < s.length(); i++) {
            char ch = s.charAt(i);
            chars[ch - 'a']++;
        }
        Arrays.sort(chars);
        int res = 0;
        for (int i = 0; i < 26 - k; i++) {
            res += chars[i];
        }
        return res;

    }
}