class Solution {
    public int lengthOfLastWord(String s) {
        int n = s.length();
        int p1 = -1;
        int p2 = n-1;
        for (int i=n-1;i>=0;i--){
            if (s.charAt(i)!=' ') {
                p2 = i;
                break;
            }
        }
        for (int i=p2;i>=0;i--){
            if (s.charAt(i)==' '){
                p1 = i;
                break;
            }
        }
        return p2-p1;
    }
}