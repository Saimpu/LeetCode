class Solution {
    public int[] sortedSquares(int[] nums) {
        int i = 0;
        int k = nums.length-1;
        int j = nums.length-1;
        int a[] = new int[nums.length];
        while(i<=j){
            int m1 = nums[j]*nums[j];
            int m2 = nums[i]*nums[i];
            if(m1 > m2){
                a[k--] = m1;
                j--;
            }else{
                a[k--] = m2;
                i++;
            }

        }
        return a;
    }
}