class Solution {
    public int longestConsecutive(int[] nums) {
        Set<Integer> seq = new HashSet<>();
        for (int values : nums) {
            seq.add(values);
        }
        int longest = 0;
        for (int values : seq) {
            if (seq.contains(values - 1))
                continue;
            int current = 1;
            int next = values + 1;
            while (seq.contains(next)) {
                next++;
                current++;
            }
            longest = Math.max(longest, current);
        }
        return longest;
    }
}