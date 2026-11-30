class Solution {
    public List<Integer> findAnagrams(String s, String p) {
        List<Integer> res = new ArrayList<>();
        int n = s.length(), m = p.length();
        if(m > n) return res;

        int[] target = new int[26];
        int[] window = new int[26];
        
        for (int i = 0; i < m; i++) {
            target[p.charAt(i) - 'a']++;
        }

        for (int i = 0; i < m; i++) {
            window[s.charAt(i) - 'a']++;
        }

        if (Arrays.equals(target, window)) {
            res.add(0);
        }

        for(int i=m; i<n; i++){
            window[s.charAt(i-m)-'a']--;
            window[s.charAt(i)-'a']++;

            if (Arrays.equals(target, window)) {
                res.add(i-m+1);   
            }
        }
        return res;
    }
}