import java.io.*;
import java.util.*;

public class Main {
    static int N, M;
    static char[][] grid;
    static int[] dr = {0, 1, 0, -1};
    static int[] dc = {1, 0, -1, 0};

    static class State {
        int r, c, dist;
        String keys;

        public State(int r, int c, int dist, String keys) {
            this.r = r;
            this.c = c;
            this.dist = dist;
            this.keys = keys;
        }
    }

    public static void main(String[] args) throws IOException {
        FastReader fr = new FastReader();

        N = fr.nextInt();
        M = fr.nextInt();
        grid = new char[N][M];

        int startR = 0;
        int startC = 0;

        for(int r = 0; r < N; r++) {
            grid[r] = fr.next().toCharArray();

            for(int c = 0; c < M; c++) {
                if(grid[r][c] == '0') {
                    startR = r;
                    startC = c;
                }
            }
        }

        System.out.println(bfs(startR, startC));
    }

    static int bfs(int startR, int startC) {
        List<Set<String>> visited = new ArrayList<>(N * M);
        for(int i = 0; i < N * M; i++)
            visited.add(new HashSet<>());

        ArrayDeque<State> q = new ArrayDeque<>();
        String startKeys = "000000";

        visited.get(startR * M + startC).add(startKeys);
        q.offerLast(new State(startR, startC, 0, startKeys));

        while(!q.isEmpty()) {
            State curr = q.pollFirst();

            if(grid[curr.r][curr.c] == '1')
                return curr.dist;

            for(int d = 0; d < 4; d++) {
                int nr = curr.r + dr[d];
                int nc = curr.c + dc[d];

                if(nr < 0 || nr >= N || nc < 0 || nc >= M)
                    continue;

                char next = grid[nr][nc];
                if(next == '#')
                    continue;

                if('A' <= next && next <= 'F') {
                    if(curr.keys.charAt(next - 'A') == '0')
                        continue;
                }

                String nextKeys = curr.keys;

                if('a' <= next && next <= 'f') {
                    int keyIdx = next - 'a';

                    if(nextKeys.charAt(keyIdx) == '0') {
                        char[] keys = nextKeys.toCharArray();
                        keys[keyIdx] = '1';
                        nextKeys = new String(keys);
                    }
                }

                if(visited.get(nr * M + nc).add(nextKeys))
                    q.offerLast(new State(nr, nc, curr.dist + 1, nextKeys));
            }
        }

        return -1;
    }

    static class FastReader {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st;

        String next() throws IOException {
            while(st == null || !st.hasMoreTokens())
                st = new StringTokenizer(br.readLine());

            return st.nextToken();
        }

        int nextInt() throws IOException {
            return Integer.parseInt(next());
        }
    }
}