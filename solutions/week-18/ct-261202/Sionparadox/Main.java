import java.util.*;
import java.io.*;

public class Main {
    static int W, H;
    //URDL
    static int[] dr = new int[] {-2, 0, 2, 0};
    static int[] dc = new int[] {0, 2, 0, -2};
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());
        H = Integer.parseInt(st.nextToken());
        W = Integer.parseInt(st.nextToken());
        char[][] grid = new char[H][W];

        ArrayDeque<Integer> queue = new ArrayDeque<>();
        boolean flag = false;
        for (int i = 0; i < H; i++) {
            String line = br.readLine();
            for (int j = 0; j < W; j++) {
                grid[i][j] = line.charAt(j);
                if(!flag && grid[i][j] == '#'){
                    flag = true;
                    queue.offer(i*W+j);
                }
            }
        }

        ArrayList<Integer> points = new ArrayList<>();
        int[] prev = new int[H*W];
        Arrays.fill(prev, -1);
        int start = queue.peek();
        prev[start] = start;
        while (!queue.isEmpty()){
            int curr = queue.poll();
            int r = curr / W;
            int c = curr % W;
            
            boolean isFinish = true;
            for (int d=0; d<4; d++){
                int nr=r+dr[d], nc=c+dc[d];
                int mr=r+dr[d]/2, mc=c+dc[d]/2;
                if(nr<0 || nr>=H || nc<0 || nc>= W) continue;
                int np = nr*W+nc;
                if(prev[np] != -1) continue;
                if(grid[nr][nc] != '#' || grid[mr][mc] != '#') continue;
                prev[np] = curr;
                queue.offer(np);
                isFinish = false;
            }
            if(isFinish) points.add(curr);
        }
        if(points.size() == 1) points.add(start);
        
        int point = Math.max(points.get(0), points.get(1));
        ArrayList<Integer> path1 = new ArrayList<>();
        // 경로 시작점에서 탐색 시작점까지 이동
        while(prev[point] != point){
            path1.add(getDir(point, prev[point]));
            point = prev[point];
        }
        
        //탐색 시작점에서 경로 끝점까지 이동
        point = Math.min(points.get(0), points.get(1));
        ArrayList<Integer> path2 = new ArrayList<>();
        while(prev[point] != point){
            //경로2 만들기
            path2.add((getDir(point, prev[point])+2)%4);
            point = prev[point];
        }
        
        //경로1 + 뒤집은 경로2
        Collections.reverse(path2);
        path1.addAll(path2);
        
        StringBuilder sb = new StringBuilder();
        int ans = Math.max(points.get(0), points.get(1));
        int dir = path1.get(0);
        sb.append(ans/W+1).append(" ").append(ans%W+1).append("\n");
        sb.append("^>v<".charAt(dir)).append("\n");
        sb.append('A');
        for(int i=1; i<path1.size(); i++){
            int nxt = path1.get(i);
            int rotate = (nxt-dir+4)%4;
            if(rotate == 1) sb.append('R');
            else if(rotate == 3) sb.append('L');
            sb.append('A');
            dir = nxt;
        }
        
        System.out.println(sb);

    }

    static private int getDir(int from, int to){
        int fr = from/W, fc = from%W;
        int tr = to/W, tc = to%W;

        if(fr==tr) return fc < tc ? 1 : 3;
        else return fr < tr ? 2 : 0;
    }
}

/*
무조건 사이클없이 끝이 나눠짐
URDL

nd - d
0 직진
1 우회전
2 뒤로돌아
3 좌회전


ARAAR ALAAA ALARA LAALA AARAL AAALA ALAALA
ARAAR ALAAA ALARA LAALA AARAL AALAR ALALAALA
*/