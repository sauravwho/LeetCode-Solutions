class Solution {
    public int kthLargestValue(int[][] matrix, int k) {
        int m = matrix.length;
        int n = matrix[0].length;
        int[][] prefixXor = new int[m+1][n+1];
        PriorityQueue<Integer> minHeap = new PriorityQueue<>(k + 1);
        for(int i = 1; i <=m; i++){
            for(int j =1; j<=n; j++){
                prefixXor[i][j] = matrix[i-1][j-1]^prefixXor[i-1][j]^prefixXor[i][j-1]^prefixXor[i-1][j-1];
                minHeap.offer(prefixXor[i][j]);
                if(minHeap.size()>k) minHeap.poll();
            }
        }
        return minHeap.peek();
    }
}