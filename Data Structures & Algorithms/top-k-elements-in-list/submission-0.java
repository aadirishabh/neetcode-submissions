class Solution {
    public int[] topKFrequent(int[] nums, int k) {
        HashMap<Integer, Integer> numOccurrence = new HashMap<>();
        for(int i : nums) {
            numOccurrence.put(i, numOccurrence.getOrDefault(i, 0) + 1);
        }

        List<Integer>[] buckets = new List[nums.length + 1];

        for(Map.Entry<Integer, Integer> e  : numOccurrence.entrySet()) {
            int frequency = e.getValue();
            if(buckets[frequency] == null) {
                buckets[frequency] = new ArrayList<>();
            }
            buckets[frequency].add(e.getKey());
        }

        int[] result = new int[k];
        int idx = 0;
        for(int i = buckets.length - 1;i>0 && idx <k;i--) {
            if (buckets[i] == null) continue;
            for (int num : buckets[i]) {
                result[idx++] = num;
                if (idx == k) break;
            }
        }

        return result;
    }
}
