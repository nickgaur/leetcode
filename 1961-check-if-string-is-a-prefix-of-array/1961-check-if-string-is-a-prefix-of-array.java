class Solution {
    public boolean isPrefixString(String s, String[] words) {
        int n = words.length;
        int m = s.length();
        // StringBuilder sb = new StringBuilder();
        // for(int i =0 ; i < n; i++){
        //     sb.append(words[i]);
        //     if(sb.toString().equals(s)){
        //         return true;
        //     }
        // }
        int i = 0;
        int j =0;
        while(i < m && j < n){
            // if(i >= s.length()){
            //     return true;
            // }
            if(s.length() - i < words[j].length()){
                return false;
            }
            String str = s.substring(i, i + words[j].length());
            if(!str.equals(words[j])){
                return false;
            }
            i+=words[j].length();
            j++;

        }
        if(i < s.length()){
            return false;
        }
        return true;
    }
}