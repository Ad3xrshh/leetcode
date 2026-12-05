class Solution {
    public String resultingString(String s) {
        StringBuilder stack = new StringBuilder();
        for (int i=0; i<s.length();i++){
            char ch = s.charAt(i);
            int n = stack.length();
            if (n>0){
                char top = stack.charAt(n-1);
                if (Math.abs(ch-top)==1||Math.abs(ch-top)==25){
                    stack.deleteCharAt(n-1);
                } else {
                    stack.append(ch);
                }
            } else {
                stack.append(ch);
            }
        }
        return stack.toString();
    }
}