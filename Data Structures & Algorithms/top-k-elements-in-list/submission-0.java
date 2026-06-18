class Solution {
    public static int[] topKFrequent(int[] nums, int k) {

        Map<Integer, Integer> countMap = new HashMap<>();
        int maxFreq = 0;

        // Count frequencies
        for (int i = 0; i < nums.length; i++) {
            int freq = countMap.getOrDefault(nums[i], 0) + 1;
            countMap.put(nums[i], freq);

            maxFreq = Math.max(maxFreq, freq);
        }

        // Create buckets
        List<Integer>[] bucket = new List[maxFreq + 1];

        for (int n : countMap.keySet()) {
            int freq = countMap.get(n);

            if (bucket[freq] == null) {
                bucket[freq] = new ArrayList<>();
            }

            bucket[freq].add(n);
        }

        int[] res = new int[k];
        int counter = 0;

        // Pick top k frequent elements
        for (int i = bucket.length - 1; i >= 0 && k > 0; i--) {
            if (bucket[i] != null) {
                for (int num : bucket[i]) {
                    res[counter++] = num;
                    k--;

                    if (k == 0) {
                        break;
                    }
                }
            }
        }

        return res;
    }
}