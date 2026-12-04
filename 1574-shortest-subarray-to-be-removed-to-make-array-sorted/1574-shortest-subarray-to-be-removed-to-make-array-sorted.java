
class Solution {
    public int findLengthOfShortestSubarray(int[] a) {
        int n = a.length;
        int left = 1;

        while (left < n && a[left - 1] <= a[left]) {
            left++;
        }
        if (left == n) {
            return 0;
        }
        int right = n - 1;

        while (right > 0 && a[right - 1] <= a[right]) {
            right--;
        }
        int ans = Math.min(n - left, right);
        int i = 0;
        int j = right;

        while (i < left && j < n) {

            if (a[i] <= a[j]) {

                ans = Math.min(ans, j - i - 1);

                i++;

            } else {

                j++;
            }
        }

        return ans;
    }
}
