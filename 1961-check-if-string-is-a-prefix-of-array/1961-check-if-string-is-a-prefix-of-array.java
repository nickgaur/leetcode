class Solution {
    public boolean isPrefixString(String s, String[] words) {
        int n = words.length;
        // StringBuilder sb = new StringBuilder();
        // for(int i =0 ; i < n; i++){
        //     sb.append(words[i]);
        //     if(sb.toString().equals(s)){
        //         return true;
        //     }
        // }
        int i = 0;
        for (int j = 0; j < n; j++) {
            // System.out.println(i);
            if(i >= s.length()){
                return true;
            }
            if(s.length() - i < words[j].length()){
                return false;
            }
            String str = s.substring(i, i + words[j].length());
            // System.out.println(str);
            // System.out.println(words[j]);
            if(!str.equals(words[j])){
            // System.out.println("hellp");

                return false;
            }
            i+=words[j].length();
        }
        if(i < s.length()){
            return false;
        }
        return true;
    }
}