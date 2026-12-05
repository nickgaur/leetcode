class Solution {
    public String resultingString(String s) {
        int n = s.length();
        // StringBuilder sb = new StringBuilder(s);
        // int i = 0;
        // while (i < n-1 && sb.length() > 1) {
        //     int val = Math.abs(sb.charAt(i) - sb.charAt(i + 1));
        //     if (val == 1 || val == 25) {
        //         sb.replace(i, i + 2, "");
        //         i = 0;
        //     } else {
        //         i++;
        //     }

        //     n = sb.length();
        // }
        // return sb.toString();
        StringBuilder sb = new StringBuilder();
        for(char ch: s.toCharArray()){
            if(sb.length() > 0){
                int val = Math.abs(sb.charAt(sb.length() - 1) - ch);
                if(val == 1 || val == 25){
                    sb.delete(sb.length() - 1, sb.length());
                    continue;
                }
            }
            sb.append(ch);
        }

        return sb.toString();
    }
}