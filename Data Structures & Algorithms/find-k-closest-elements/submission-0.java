class Solution {
    public List<Integer> findClosestElements(int[] arr, int k, int x) {
        PriorityQueue <Integer> heap = new PriorityQueue<>((a,b)->{
            long d1 = Math.abs((long)a-x);
            long d2 = Math.abs((long)b-x);

            if(d1 != d2){
                return Long.compare(d2,d1);
            }
            return Integer.compare(b,a);
        });

        for(int num : arr){
            heap.offer(num);

            if(heap.size() > k) heap.poll();
        }

        List <Integer> list = new ArrayList<>(heap);

        Collections.sort(list);
        return list;
    }
}