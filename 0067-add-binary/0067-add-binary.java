class Solution {
    public String addBinary(String a, String b) {
        
        int m = a.length() - 1;
        int n = b.length() - 1;
        int carry = 0;
        StringBuilder res = new StringBuilder();
        while (m >= 0 && n >= 0) {
            int sum = a.charAt(m) - '0' + b.charAt(n) - '0' + carry;
            if (sum > 1) {
                carry = 1;
                res.append(sum % 2);
            } else {
                res.append(sum);
                carry = 0;
            }
            m--;
            n--;
        }
        while (m >= 0) {
            int sum = a.charAt(m) - '0' + carry;
            if (sum > 1) {
                carry = 1;
                res.append(sum % 2);
            } else {
                res.append(sum);
                carry = 0;
            }
            m--;
        }
        while (n >= 0) {
            int sum = b.charAt(n) - '0' + carry;
            if (sum > 1) {
                carry = 1;
                res.append(sum % 2);
            } else {
                res.append(sum);
                carry = 0;
            }
            n--;
        }
        if(carry == 1){
            res.append(1);
        }
        String finalRes = res.reverse().toString();
        return finalRes;
    }
}