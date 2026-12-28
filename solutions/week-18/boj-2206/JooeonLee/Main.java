import java.io.*;
import java.util.*;

public class Main {
    static int[][] grid;
    static boolean[][][] visited; 
    static int[] dr = {0, 1, 0, -1};
    static int[] dc = {1, 0, -1, 0};
    
    public static void main(String[] args) {
        FastReader fr = new FastReader();

        int N = fr.nextInt();
        int M = fr.nextInt();
        grid = new int[N][M];
        visited = new boolean[N][M][2];
        

        for(int i=0; i<N; i++) {
            String line = fr.next();
            for(int j=0; j<M; j++) {
                grid[i][j] = line.charAt(j) - '0';
            }
        }
        
        // r, c, dis, broken 
        ArrayDeque<int[]> q = new ArrayDeque<>();
        q.offerLast(new int[]{0, 0, 1, 0});
        visited[0][0][0] = true;
        
        int answer = -1;
        
        while(!q.isEmpty()) {
            int[] curr = q.pollFirst();
            
            if(curr[0]==N-1 && curr[1]==M-1) {
                answer = curr[2];
                break;
            }
            
            for(int i=0; i<4; i++) {
                int nr = curr[0] + dr[i];
                int nc = curr[1] + dc[i];
                int dis = curr[2];
                int broken = curr[3];
                
                if(nr<0 || nr>=N || nc<0 || nc>=M)
                    continue;
                if(visited[nr][nc][broken])
                    continue;
                if(grid[nr][nc] == 1) {
                    if(broken == 1)
                        continue;
                    q.offerLast(new int[]{nr, nc, dis+1, 1});
                    visited[nr][nc][1] = true;
                }
                else {
                    q.offerLast(new int[]{nr, nc, dis+1, broken});
                    visited[nr][nc][broken] = true;
                }
            }
        }
        
        System.out.println(answer);
    }

    static class FastReader {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st;

        String next() {
            while(st == null || !st.hasMoreTokens()) {
                try {
                    String line = br.readLine();
                    if(line == null)
                        throw new NoSuchElementException("End of input");

                    st = new StringTokenizer(line);
                } catch(IOException e) {
                    throw new UncheckedIOException(e);
                }
            }

            return st.nextToken();
        }

        int nextInt() {
            return Integer.parseInt(next());
        }

        long nextLong() {
            return Long.parseLong(next());
        }
    }
}