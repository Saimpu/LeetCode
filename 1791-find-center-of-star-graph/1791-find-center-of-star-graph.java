class Solution {
    public int findCenter(int[][] edges) {
        int[] a = new int[2];
        a[0] = edges[0][0];
        a[1] = edges[0][1];
        int c1 = 1;
        int c2 = 1;
        for(int i = 1;i<edges.length;i++){
            if(edges[i][0] == a[0] || edges[i][1] == a[0]){
                c1++;
            }
            if(edges[i][1] == a[1] || edges[i][0] == a[1]){
                c2++;
            }
        }
        int ans = 0;
        if(c1 == edges.length){
            ans = a[0];
        }
        if(c2 == edges.length){
            ans = a[1];
        }
        return ans;
    }
}