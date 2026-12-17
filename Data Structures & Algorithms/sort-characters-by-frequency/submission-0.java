class Solution {
    public String frequencySort(String s) {
        HashMap <Character,Integer> map = new HashMap<>();
        
        for(char c : s.toCharArray()){
            map.put(c, map.getOrDefault(c,0)+1);
        }


        PriorityQueue <Character> heap = new PriorityQueue<>((a,b)->{
            return Integer.compare(map.get(a),map.get(b));
        });

        StringBuilder sub = new StringBuilder();

        for(char x : map.keySet()){
            heap.offer(x);
        }

        while(!heap.isEmpty()){
            char c = heap.poll();
            int freq = map.get(c);

            for(int i = 0; i<freq; i++){
                sub.append(c);
            }
        }

        sub.reverse();
        return sub.toString();
    }
}