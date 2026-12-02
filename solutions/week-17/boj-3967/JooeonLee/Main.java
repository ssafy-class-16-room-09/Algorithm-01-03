import java.io.*;
import java.util.*;

public class Main {
    static final int[][] LINES = {
        {1, 2, 3, 4},
        {7, 8, 9, 10},
        {0, 2, 5, 7},
        {0, 3, 6, 10},
        {1, 5, 8, 11},
        {4, 6, 9, 11}
    };

    static final String[] SHAPE = {
        "....x....",
        ".x.x.x.x.",
        "..x...x..",
        ".x.x.x.x.",
        "....x...."
    };

    static int[] values = new int[12];
    static boolean[] used = new boolean[13];
    static int[] blanks = new int[12];
    static int blankCnt;

    public static void main(String[] args) throws IOException {
        FastReader fr = new FastReader();

        int pos = 0;
        for(int r = 0; r < 5; r++) {
            String row = fr.next();

            for(int c = 0; c < 9; c++) {
                char ch = row.charAt(c);
                if(ch == '.') continue;

                if(ch == 'x') {
                    blanks[blankCnt++] = pos;
                } else {
                    int value = ch - 'A' + 1;
                    values[pos] = value;
                    used[value] = true;
                }

                pos++;
            }
        }

        if(!dfs(0)) return;

        StringBuilder sb = new StringBuilder();
        pos = 0;

        for(String row : SHAPE) {
            for(int c = 0; c < 9; c++) {
                if(row.charAt(c) == '.') {
                    sb.append('.');
                }
                else {
                    sb.append((char)('A' + values[pos++] - 1));
                }
            }
            sb.append('\n');
        }

        System.out.print(sb);
    }

    static boolean dfs(int depth) {
        if(depth == blankCnt)
            return true;

        int pos = blanks[depth];

        for(int value = 1; value <= 12; value++) {
            if(used[value])
                continue;

            values[pos] = value;
            used[value] = true;

            if(isPossible() && dfs(depth + 1))
                return true;

            values[pos] = 0;
            used[value] = false;
        }

        return false;
    }

    static boolean isPossible() {
        for(int[] line : LINES) {
            int sum = 0;
            int empty = 0;

            for(int pos : line) {
                sum += values[pos];
                if(values[pos] == 0)
                    empty++;
            }

            if(empty == 0) {
                if(sum != 26) 
                    return false;
            }
            else {
                if(sum + empty >= 26)
                    return false;
            }
        }

        return true;
    }

    static class FastReader {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st;

        String next() throws IOException {
            while(st==null || !st.hasMoreTokens()) {
                st = new StringTokenizer(br.readLine());
            }
            return st.nextToken();
        }
    }
}