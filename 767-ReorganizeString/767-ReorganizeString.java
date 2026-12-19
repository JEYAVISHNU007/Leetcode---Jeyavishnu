// Last updated: 19/12/2026, 21:39:53
class Solution {
    public String reorganizeString(String s) {
        int[] freq=new int[26];
        //count frrequency
        for(char c:s.toCharArray()){
            freq [c-'a']++;
        }
        PriorityQueue<int[]> pq =
            new PriorityQueue<>((a, b) -> b[1] - a[1]);
        for (int i = 0; i < 26; i++)
            if (freq[i] > 0)
                pq.add(new int[]{i, freq[i]});

        StringBuilder ans = new StringBuilder();
        int[] prev = null;

        while (!pq.isEmpty()) {
            int[] cur = pq.poll();

            ans.append((char)(cur[0] + 'a'));
            cur[1]--;

            if (prev != null && prev[1] > 0)
                pq.add(prev);

            prev = cur;
        }

        return prev != null && prev[1] > 0 ? "" : ans.toString();
    }
}
