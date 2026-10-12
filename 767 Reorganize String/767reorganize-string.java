class Solution {
    public String reorganizeString(String s) {
        int[] arr = new int[26];

        for (char c : s.toCharArray()) {
            arr[c - 'a']++;
        }

        PriorityQueue<Character> pq = new PriorityQueue<>(
            (a, b) -> Integer.compare(arr[b - 'a'], arr[a - 'a'])
        );

        for (int i = 0; i < 26; i++) {
            if (arr[i] > 0) {
                pq.offer((char) ('a' + i));
            }
        }

        StringBuilder res = new StringBuilder();
        Character prev = null;

        while (!pq.isEmpty()) {
            char current = pq.poll();
            res.append(current);
            arr[current - 'a']--;

            // Reinsert the previously used character
            // only after selecting a different character.
            if (prev != null && arr[prev - 'a'] > 0) {
                pq.offer(prev);
            }

            // Hold the current character aside.
            prev = arr[current - 'a'] > 0 ? current : null;
        }

        return res.length() == s.length() ? res.toString() : "";
    }
}