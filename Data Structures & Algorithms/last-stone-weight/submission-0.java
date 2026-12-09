class Solution {
    public int lastStoneWeight(int[] stones) {
        PriorityQueue <Integer> heap = new PriorityQueue<Integer>();

        for(int num : stones){
            heap.offer(-num);
        }

        while(heap.size() > 1){
            int first = heap.poll();
            int second = heap.poll();

            if(second > first){
                heap.offer(first - second);
            }
        }

        heap.offer(0);
        return heap.peek()*-1;
    }
}
