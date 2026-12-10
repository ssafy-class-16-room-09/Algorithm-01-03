import java.util.*;
import java.io.*;

public class Main {
  private static int[] dr = {-1, 0, 1, 0};
  private static int[] dc = {0, -1, 0, 1};

  private static int N, M; // 세로, 가로
  private static char[] maze; // 미로
  private static boolean[][] visited; // 방문배열(현재위치, 획득키)
  private static int answer = -1;
  
  public static void main(String[] args) throws IOException {
    BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
    StringTokenizer st = new StringTokenizer(br.readLine());
    N = Integer.parseInt(st.nextToken());
    M = Integer.parseInt(st.nextToken());
    maze = new char[N*M];
    visited = new boolean[N*M][(1<<6)];

    int startPos = 0; // 시작 위치
    for(int n=0; n<N; n++) {
      String row = br.readLine();
      for(int m=0; m<M; m++) {
        int pos = changePos(n, m);
        if(row.charAt(m) == '0') startPos = pos;
        maze[pos] = row.charAt(m);
      }
    }

    bfs(startPos);
    System.out.println(answer);
    br.close();
  }

  private static void bfs(int startPos) {
    ArrayDeque<int[]> queue = new ArrayDeque<>();
    queue.offer(new int[] {startPos, 0, 0});
    visited[startPos][0] = true;
    while(!queue.isEmpty()) {
      int[] current = queue.poll(); // 현재 위치
      if(maze[current[0]] == '1') { // 미로 탈출 지점
        answer = current[2];
        break;
      }

      int r = current[0] / M;
      int c = current[0] % M;

      for(int d=0; d<4; d++) {
        int nr = r + dr[d];
        int nc = c + dc[d];
        int nextPos = changePos(nr, nc);
        if(nr < 0 || nc < 0 || nr >= N || nc >= M || maze[nextPos] == '#') continue;
        if(maze[nextPos] == '.' || maze[nextPos] == '0' || maze[nextPos] == '1') { // 그냥 가도 되는 곳 혹은 시작점
          if(!visited[nextPos][current[1]]) { // 이전에 동일하지 않은 키 상태로 방문한 경우
            queue.offer(new int[] {nextPos, current[1], current[2]+1});
            visited[nextPos][current[1]] = true;
          }
        } else if(maze[nextPos] >= 'a' && maze[nextPos] <= 'z') { // 키 획득 구간
          int index = maze[nextPos] - 'a';
          // System.out.println("index: " + index);
          int newVisited = current[1] | (1 << index);
          if(!visited[nextPos][newVisited]) {
            queue.offer(new int[] {nextPos, newVisited, current[2]+1});
            visited[nextPos][newVisited] = true;
          }
        } else if(maze[nextPos] >= 'A' && maze[nextPos] <= 'Z') { // 키 사용 구간
          int index = maze[nextPos] - 'A';
          if((current[1] & (1 << index)) == 0 || visited[nextPos][current[1]]) continue;
          queue.offer(new int[] {nextPos, current[1], current[2]+1});
          visited[nextPos][current[1]] = true;
        }
      }
    }
  }

  private static int changePos(int r, int c) {
    return r * M + c;
  }
}

/*
미탈 > 비트마스킹 + bfs
visited => [현재위치][획득키]


*/