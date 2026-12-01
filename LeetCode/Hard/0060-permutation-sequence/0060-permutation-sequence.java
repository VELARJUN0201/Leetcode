class Solution {
    public String getPermutation(int n, int k) {
        List<Integer> numbers = new ArrayList<>();
        int[] factorial = new int[n + 1];
        factorial[0] = 1;

        for (int i = 1; i <= n; i++) {
            numbers.add(i);
            factorial[i] = factorial[i - 1] * i;
        }

        k--;
        StringBuilder result = new StringBuilder();

        for (int remaining = n; remaining > 0; remaining--) {
            int index = k / factorial[remaining - 1];
            result.append(numbers.remove(index));
            k %= factorial[remaining - 1];
        }

        return result.toString();
    }
}