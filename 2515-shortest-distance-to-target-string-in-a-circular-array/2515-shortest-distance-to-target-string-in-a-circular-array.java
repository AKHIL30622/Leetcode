class Solution {
    public int closestTarget(String[] words, String target, int startIndex) {
        int n = words.length;
        int min = n;

        for (int i = 0; i < n; i++) {
            if (words[i].equals(target)) {
                int d = Math.abs(i - startIndex);
                min = Math.min(min, Math.min(d, n - d));
            }
        }

        if (min == n) {
            return -1;
        }

        return min;
    }
}