class Solution {
    public int secondHighest(String s) {
        int n = s.length();
        int largest = -1;
        int secondLargest = -1;
        for (int i=0;i<n;i++){
            if (s.charAt(i)>='0' && s.charAt(i)<='9'){
                int d = s.charAt(i)-'0';
                if (d>largest){
                    secondLargest = largest;
                    largest = d;
                } else if(d<largest && d>secondLargest){
                    secondLargest = d;
                }
            }
        }
        return secondLargest;
    }
}