class Solution {
    public int[] topKFrequent(int[] nums, int k) {
        HashMap <Integer,Integer> map = new HashMap<>();

        for(int num : nums){
            map.put(num, map.getOrDefault(num,0)+1);
        }

        PriorityQueue <Integer> heap = new PriorityQueue<>((a,b) -> 
            Integer.compare(map.get(a), map.get(b))
        );

        for(int num : map.keySet()){
            heap.offer(num);

            if(heap.size() > k) heap.poll();
        }

        int[]out = new int[k];
        int i = 0;
        while(!heap.isEmpty()){
            out[i++] = heap.poll();
        }

        reverse(out);
        return out;
    }

    void reverse(int[] nums){
        int l = 0;
        int r = nums.length-1;

        while(l < r){
            int t = nums[l];
            nums[l] = nums[r];
            nums[r] = t;
            l++;
            r--;
        }
    }
}
