class Solution {
    public String replaceDigits(String s) {
        char[] a = s.toCharArray();
        for (int i = 1; i < a.length; i += 2)
            a[i] = (char) (a[i] + a[i - 1] - '0');
        return new String(a);
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna