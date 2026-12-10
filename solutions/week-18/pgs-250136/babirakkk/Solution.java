import java.util.*;

class Solution {
    
    int[] dr = { -1, 1, 0, 0 };
    int[] dc = { 0, 0, -1, 1 };
    
    public int solution(int[][] land) {
        int n = land.length;
        int m = land[0].length;
        int[] rows = new int[m];
        
        boolean[] visited = new boolean[n * m];
        ArrayDeque<Integer> dq = new ArrayDeque<>();
        boolean[] isRowIncluded = new boolean[m];
        for (int i = 0; i < n * m; i++) {
            if (!visited[i] && land[i / m][i % m] == 1) {
                Arrays.fill(isRowIncluded, false);
                isRowIncluded[i % m] = true;
                visited[i] = true;
                dq.offerLast(i);
                int currSize = 1;
                while (!dq.isEmpty()) {
                    int curr = dq.pollFirst();
                    for (int d = 0; d < 4; d++) {
                        int nr = curr / m + dr[d];
                        int nc = curr % m + dc[d];
                        if (nr < 0 || nr >= n || nc < 0 || nc >= m) continue;
                        if (visited[nr * m + nc] || land[nr][nc] == 0) continue;
                        
                        visited[nr * m + nc] = true;
                        isRowIncluded[nc] = true;
                        dq.offerLast(nr * m + nc);
                        currSize++;
                    }
                }
                for (int j = 0; j < m; j++) {
                    if (isRowIncluded[j]) {
                        rows[j] += currSize;
                    }
                }
            }
        }
        
        int maxSize = 0;
        for (int i = 0; i < m; i++) {
            maxSize = Math.max(maxSize, rows[i]);
        }
        
        return maxSize;
    }
}