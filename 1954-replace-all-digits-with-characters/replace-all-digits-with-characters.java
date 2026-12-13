class Solution {
    public char shift(char c, int x){
        int ascii = (int)c;
        ascii += x;
        return (char)ascii;
    }
    public String replaceDigits(String s) {
        int n = s.length();
        StringBuilder sb = new StringBuilder(s);
        for (int i=1;i<n;i+=2){
            char c = s.charAt(i-1);
            int x = s.charAt(i)-'0';
            sb.setCharAt(i,shift(c,x));
        }
        return sb.toString();
    }
}