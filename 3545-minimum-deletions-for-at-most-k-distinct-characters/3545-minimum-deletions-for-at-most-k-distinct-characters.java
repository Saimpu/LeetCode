class Solution {
    public int minDeletion(String s, int k) {
        HashMap<Character,Integer> map = new HashMap<>();
        for(int i = 0;i<s.length();i++){
            char ch = s.charAt(i);
            map.put(ch,map.getOrDefault(ch,0)+1);
        }
        if(k == map.size()){
            return 0;
        }
        int c = 0;
        while(k < map.size()){
            int min = Integer.MAX_VALUE;
            char key = ' ';
            for(char ch : map.keySet()){
                if(min>map.get(ch)){
                    min = map.get(ch);
                    key = ch;
                }
            }
            c += map.get(key);
            map.remove(key);
        }
        return c;
    }
}