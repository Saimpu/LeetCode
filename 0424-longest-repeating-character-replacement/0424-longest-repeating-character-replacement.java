class Solution {
    public int characterReplacement(String s, int k) {
        int a[] = new int[26];
        int i = 0;
        int max = 0;
        int length = 0;
        for(int j = 0;j<s.length();j++){
            char ch = s.charAt(j);
            a[ch-'A']++;
            if(a[ch-'A']>max){
                max = a[ch - 'A'];
            }
            int size = j-i+1;
            while((size - max)>k){
                char r = s.charAt(i);
                a[r - 'A']--;
                max = Math.max(max,a[r-'A']);
                i++;
                size = j-i+1;
            }
            length = Math.max(length,j-i+1);
        }
        return length;
    }
}