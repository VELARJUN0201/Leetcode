class Solution {
    public int numRabbits(int[] answers) {
          Map<Integer, Integer> count = new HashMap<>();
        int total = 0;

        for (int answer : answers) {
            int groupSize = answer + 1;
            int seen = count.getOrDefault(answer, 0);

            if (seen % groupSize == 0) {
                total += groupSize;
            }

            count.put(answer, seen + 1);
        }

        return total;
    }
}