class Solution {
    public int[] smallestTrimmedNumbers(String[] nums, int[][] queries) {
        int n = nums.length;
        int strLen = nums[0].length();
        int qLen = queries.length;
        int[] ans = new int[qLen];
        Map<Integer, Integer[]> cache = new HashMap<>();
        for(int i = 0; i<qLen; i++){
            int k = queries[i][0];
            int trim = queries[i][1];
            if(!cache.containsKey(trim)){
                Integer[] indices = new Integer[n];
                for(int j = 0; j<n; j++){
                    indices[j] = j;
                }
                int start = strLen - trim;
                Arrays.sort(indices, (a, b) ->{
                    for(int pos = start; pos<strLen; pos++){
                        char c1 = nums[a].charAt(pos);
                        char c2 = nums[b].charAt(pos);
                        if(c1!=c2){
                            return c1-c2;
                        }
                    }
                    return Integer.compare(a, b);
                });
                cache.put(trim, indices);
            }
            ans[i] = cache.get(trim)[k-1];
        }
        return ans;
    }
}