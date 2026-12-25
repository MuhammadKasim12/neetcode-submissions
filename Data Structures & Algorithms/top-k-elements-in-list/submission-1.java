class Solution {
    public int[] topKFrequent(int[] nums, int k) {

        Map<Integer, Integer> map = new HashMap<>();
        for (int i : nums) {
            map.put(i, map.getOrDefault(i, 0) + 1);
        }


        Queue<Integer> queue = new PriorityQueue<>((a,b) -> map.get(a)-map.get(b));
        for (int n:map.keySet()) {
            queue.offer(n);
            if(queue.size()>k){
                queue.poll();
            }
        }

        return queue.stream().mapToInt(Integer::intValue).toArray();
    }

}
