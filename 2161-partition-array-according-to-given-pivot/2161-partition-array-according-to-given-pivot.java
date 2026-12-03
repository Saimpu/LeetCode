class Solution {
    public int[] pivotArray(int[] nums, int p) {
        int n = nums.length;
        int[] ans = new int[n];
        int j = 0;

        for (int i : nums)
            if (i < p)
                ans[j++] = i;

        for (int i : nums)
            if (i == p)
                ans[j++] = i;

        for (int i : nums)
            if (i > p)
                ans[j++] = i;

        return ans;

    }
}