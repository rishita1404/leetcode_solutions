
class Solution {
    public boolean canMakeSubsequence(String s, String t) {
        int m = s.length();
        int n = t.length();

        if (m > n) return false;

        int[] left = new int[m + 1];
        int[] right = new int[m + 1];

        Arrays.fill(left, -2);
        Arrays.fill(right, -2);

        left[0] = -1;
        int j = 0;
        for (int i = 0; i < m; i++) {
            while (j < n && t.charAt(j) != s.charAt(i)) {
                j++;
            }
            if (j == n) break;
            left[i + 1] = j;
            j++;
        }
        right[m] = n;

        j = n - 1;
        for (int i = m - 1; i >= 0; i--) {
            while (j >= 0 && t.charAt(j) != s.charAt(i)) {
                j--;
            }
            if (j < 0) break;
            right[i] = j;
            j--;
        }

        for (int i = 0; i < m; i++) {
            if (left[i] != -2 &&
                right[i + 1] != -2 &&
                left[i] + 1 < right[i + 1]) {
                return true;
            }
        }

        return false;
    }
}
