class Solution {
    public int secondHighest(String s) {
        PriorityQueue<Integer> pq = new PriorityQueue<>();
        HashSet<Integer> set = new HashSet<>();
        for(char c: s.toCharArray()) {
            if(Character.isDigit(c) && !set.contains(c - '0')) {
                pq.add(c - '0');
                set.add(c - '0');
                if(pq.size() > 2) {
                    pq.poll();
                }
            }
        }
        return pq.size() == 2 ? pq.poll() : -1;
    }
}