class Solution {
    public int compareVersion(String version1, String version2) {
        String[] a = version1.split("\\.");
        String[] b = version2.split("\\.");
        int len = Math.max(version1.length(), version2.length());
        int c = 0;
        int d = 0;
        for (int i = 0; i < len; i++) {
            if (i < a.length) {
                c += Integer.parseInt(a[i]);
            }
            if (i < b.length) {
                d += Integer.parseInt(b[i]);
            }
            if (c < d) {
                return -1;
            } 
            else if (d < c) {
                return 1;
            }
        }

        return 0;
    }
}