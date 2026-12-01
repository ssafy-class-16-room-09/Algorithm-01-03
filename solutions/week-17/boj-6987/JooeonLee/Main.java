import java.util.*;
import java.io.*;

public class Main {
    static int[][] arr;
    static int[][] matches = new int[15][2];
    static boolean possible;

    public static void main(String[] args) {
        FastReader fr = new FastReader();
        StringBuilder sb = new StringBuilder();

        int idx = 0;
        for(int i=0; i<6; i++) {
            for(int j=i+1; j<6; j++) {
                matches[idx][0] = i;
                matches[idx][1] = j;
                idx++;
            }
        }

        for(int t=0; t<4; t++) {
            arr = new int[6][3];
            possible = false;
            boolean valid = true;

            for(int i=0; i<6; i++) {
                int sum = 0;

                for(int j=0; j<3; j++) {
                    arr[i][j] = fr.nextInt();
                    sum += arr[i][j];
                }

                if(sum != 5)
                    valid = false;
            }

            if(valid)
                dfs(0);

            sb.append(possible ? 1 : 0).append(' ');
        }

        System.out.println(sb);
    }

    static void dfs(int depth) {
        if(possible)
            return;

        if(depth == 15) {
            possible = true;
            return;
        }

        int a = matches[depth][0];
        int b = matches[depth][1];

        // a 승리, b 패배
        if(arr[a][0] > 0 && arr[b][2] > 0) {
            arr[a][0]--;
            arr[b][2]--;

            dfs(depth + 1);

            arr[a][0]++;
            arr[b][2]++;
        }

        // a 무승부, b 무승부
        if(arr[a][1] > 0 && arr[b][1] > 0) {
            arr[a][1]--;
            arr[b][1]--;

            dfs(depth + 1);

            arr[a][1]++;
            arr[b][1]++;
        }

        // a 패배, b 승리
        if(arr[a][2] > 0 && arr[b][0] > 0) {
            arr[a][2]--;
            arr[b][0]--;

            dfs(depth + 1);

            arr[a][2]++;
            arr[b][0]++;
        }
    }

    static class FastReader {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st;

        String next() {
            while(st == null || !st.hasMoreTokens()) {
                try {
                    st = new StringTokenizer(br.readLine());
                } catch(IOException e) {
                    throw new RuntimeException(e);
                }
            }
            return st.nextToken();
        }

        int nextInt() {
            return Integer.parseInt(next());
        }
    }
}