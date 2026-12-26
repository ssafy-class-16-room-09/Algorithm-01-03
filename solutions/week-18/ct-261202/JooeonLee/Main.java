import java.io.*;
import java.util.*;

public class Main {
    static int H, W;
    static char[][] grid;

    static int[] dr = {-1, 0, 1, 0};
    static int[] dc = {0, 1, 0, -1};
    static char[] directions = {'^', '>', 'v', '<'};

    public static void main(String[] args) throws IOException {
        FastReader fr = new FastReader();

        H = fr.nextInt();
        W = fr.nextInt();
        grid = new char[H][];

        for(int r = 0; r < H; r++) {
            grid[r] = fr.next().toCharArray();
        }

        int startR = 0;
        int startC = 0;

        findStart:
        for(int r = H - 1; r >= 0; r--) {
            for(int c = W - 1; c >= 0; c--) {
                if(grid[r][c] != '#') {
                    continue;
                }

                int neighbors = 0;
                for(int d = 0; d < 4; d++) {
                    if(isPath(r + dr[d], c + dc[d])) {
                        neighbors++;
                    }
                }

                if(neighbors <= 1) {
                    startR = r;
                    startC = c;
                    break findStart;
                }
            }
        }
        int r = startR;
        int c = startC;
        int startDir = 0;
        int dir = -1;
        StringBuilder commands = new StringBuilder();

        grid[r][c] = '.';

        while(true) {
            int nextDir = -1;

            for(int d = 0; d < 4; d++) {
                int midR = r + dr[d];
                int midC = c + dc[d];
                int nextR = r + 2 * dr[d];
                int nextC = c + 2 * dc[d];

                if(isPath(midR, midC) && isPath(nextR, nextC)) {
                    nextDir = d;
                    break;
                }
            }

            if(nextDir == -1) {
                break;
            }

            if(dir == -1) {
                startDir = nextDir;
            } else if(nextDir == (dir + 1) % 4) {
                commands.append('R');
            } else if(nextDir != dir) {
                commands.append('L');
            }

            commands.append('A');
            dir = nextDir;

            grid[r + dr[dir]][c + dc[dir]] = '.';
            r += 2 * dr[dir];
            c += 2 * dc[dir];
            grid[r][c] = '.';
        }

        System.out.println((startR + 1) + " " + (startC + 1));
        System.out.println(directions[startDir]);
        System.out.println(commands);
    }

    static boolean isPath(int r, int c) {
        return r >= 0 && r < H && c >= 0 && c < W && grid[r][c] == '#';
    }

    static class FastReader {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st;

        String next() throws IOException {
            while(st == null || !st.hasMoreTokens()) {
                st = new StringTokenizer(br.readLine());
            }
            return st.nextToken();
        }

        int nextInt() throws IOException {
            return Integer.parseInt(next());
        }
    }
}