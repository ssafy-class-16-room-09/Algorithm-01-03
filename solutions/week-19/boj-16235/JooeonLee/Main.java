import java.util.*;
import java.io.*;

public class Main {
    static int N, M, K;
    static int[][] grid;
    static int[][] A;
    static Deque<Integer>[][] trees;

    static int[] dr = {-1, -1, -1, 0, 0, 1, 1, 1};
    static int[] dc = {-1, 0, 1, -1, 1, -1, 0, 1};

    public static void main(String[] args) throws IOException {
        FastReader fr = new FastReader();

        N = fr.nextInt();
        M = fr.nextInt();
        K = fr.nextInt();

        grid = new int[N][N];
        A = new int[N][N];
        trees = new Deque[N][N];

        for(int i=0; i<N; i++) {
            for(int j=0; j<N; j++) {
                A[i][j] = fr.nextInt();
                grid[i][j] = 5;
                trees[i][j] = new ArrayDeque<>();
            }
        }

        for(int i=0; i<M; i++) {
            int r = fr.nextInt()-1;
            int c = fr.nextInt()-1;
            int age = fr.nextInt();

            trees[r][c].offerLast(age);
        }

        for(int i=0; i<K; i++) {
            springAndSummer();
            fall();
            winter();
        }

        int answer = 0;

        for(int i=0; i<N; i++)
            for(int j=0; j<N; j++)
                answer += trees[i][j].size();

        System.out.println(answer);
    }

    static void springAndSummer() {
        for(int i=0; i<N; i++) {
            for(int j=0; j<N; j++) {
                int size = trees[i][j].size();
                int dead = 0;

                for(int k=0; k<size; k++) {
                    int age = trees[i][j].pollFirst();

                    if(grid[i][j] >= age) {
                        grid[i][j] -= age;
                        trees[i][j].offerLast(age+1);
                    }
                    else {
                        dead += age/2;
                    }
                }

                grid[i][j] += dead;
            }
        }
    }

    static void fall() {
        int[][] born = new int[N][N];

        for(int i=0; i<N; i++) {
            for(int j=0; j<N; j++) {
                int cnt = 0;

                for(int age : trees[i][j]) {
                    if(age%5 == 0)
                        cnt++;
                }

                if(cnt == 0)
                    continue;

                for(int d=0; d<8; d++) {
                    int nr = i+dr[d];
                    int nc = j+dc[d];

                    if(nr<0 || nr>=N || nc<0 || nc>=N)
                        continue;

                    born[nr][nc] += cnt;
                }
            }
        }

        for(int i=0; i<N; i++)
            for(int j=0; j<N; j++)
                for(int k=0; k<born[i][j]; k++)
                    trees[i][j].offerFirst(1);
    }

    static void winter() {
        for(int i=0; i<N; i++)
            for(int j=0; j<N; j++)
                grid[i][j] += A[i][j];
    }

    static class FastReader {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st;

        int nextInt() throws IOException {
            while(st == null || !st.hasMoreTokens())
                st = new StringTokenizer(br.readLine());

            return Integer.parseInt(st.nextToken());
        }
    }
}