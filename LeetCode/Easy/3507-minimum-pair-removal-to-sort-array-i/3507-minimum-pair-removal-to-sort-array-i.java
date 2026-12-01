class Solution {
    public int minimumPairRemoval(int[] nums) {
        int[] arr = nums.clone();
        int operations = 0;

        while (!isNonDecreasing(arr)) {
            int index = 0;

            for (int i = 1; i < arr.length - 1; i++) {
                if ((long) arr[i] + arr[i + 1]
                        < (long) arr[index] + arr[index + 1]) {
                    index = i;
                }
            }

            arr[index] += arr[index + 1];

            int[] next = new int[arr.length - 1];
            System.arraycopy(arr, 0, next, 0, index + 1);
            System.arraycopy(arr, index + 2, next, index + 1,
                    arr.length - index - 2);
            arr = next;

            operations++;
        }

        return operations;
    }

    private boolean isNonDecreasing(int[] nums) {
        for (int i = 1; i < nums.length; i++) {
            if (nums[i - 1] > nums[i]) {
                return false;
            }
        }
        return true;
    }
}