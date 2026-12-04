class Solution {
    public int firstMatchingIndex(String s) {
        int i = 0;
        int j = s.length()-1;
        while(i<=j){
            char chi = s.charAt(i);
            char chj = s.charAt(j);
            if(chi == chj){
                return i;
            }
            i++;
            j--;
        }
        return -1;
    }
}