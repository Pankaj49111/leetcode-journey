class Solution {
    public int numMatchingSubseq(String s, String[] words) {
        Map<Character, List<Integer>> positions = new HashMap<>();

        for (int i = 0; i < s.length(); i++) {
            char ch = s.charAt(i);
            positions.computeIfAbsent(ch, k -> new ArrayList<>()).add(i);
        }

        int count = 0;
        for (String word : words) {

            int prevIndex = -1;
            boolean isSubsequence = true;

            for (char ch : word.toCharArray()) {
                List<Integer> indexes = positions.get(ch);

                if (indexes == null) {
                    isSubsequence = false;
                    break;
                }
                int nextIndex = upperBound(indexes, prevIndex);

                if (nextIndex == indexes.size()) {
                    isSubsequence = false;
                    break;
                }
                prevIndex = indexes.get(nextIndex);
            }
            if (isSubsequence) {
                count++;
            }
        }
        return count;
    }

    private int upperBound(List<Integer> list, int target) {
        int left = 0;
        int right = list.size();

        while (left < right) {

            int mid = left + (right - left) / 2;

            if (list.get(mid) <= target) {
                left = mid + 1;
            } else {
                right = mid;
            }
        }
        return left;
    }
}
