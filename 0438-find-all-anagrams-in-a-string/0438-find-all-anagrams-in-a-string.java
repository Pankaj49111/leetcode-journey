class Solution {
    public List<Integer> findAnagrams(String s, String p) {
        List<Integer> res = new ArrayList<>();
        int n = s.length(), m = p.length();
        if(m > n) return res;

        int[] freq = new int[26];
        for(char c: p.toCharArray()) freq[c-'a']++;

        for(int i=0; i<=n-m; i++){
            int[] win = new int[26];

            for(int j=i; j<i+m; j++){
                win[s.charAt(j)-'a']++;
            }

            if(Arrays.equals(win, freq)) res.add(i);
        }
        return res;
    }
}