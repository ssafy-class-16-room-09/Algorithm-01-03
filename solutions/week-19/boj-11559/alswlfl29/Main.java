import java.util.*;
import java.io.*;

public class Main {
    private static char[][] field = new char[6][12]; // 필드 정보
    private static int[] dr = {-1, 0, 1, 0};
    private static int[] dc = {0, -1, 0, 1};
    private static boolean boom;

    public static void main(String[] args) throws IOException {
      BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
  
      for(int r=0; r<12; r++) {
        char[] items = br.readLine().toCharArray();
        for(int c=0; c<6; c++) {
          field[c][12-r-1] = items[c];
        }
      }

      int round = 0;
      while(true) {
        boom = false;
        for(int c=0; c<6; c++) { // 인접한 칸이 4개 이상인 곳 찾아 터트리기
          for(int r=0; r<12; r++) {
            char color = field[c][r];
            if(color != '.') {
              bfs(c, r, color);
            }
          }
        }

        if(!boom) break;

        // 터진 곳 위에 뿌요들 내리기
        for(int c=0; c<6; c++) {
          ArrayList<Character> newField = new ArrayList<>();
          for(int r=0; r<12; r++) {
            if(field[c][r] != '.') {
              newField.add(field[c][r]);
            }
          }
          for(int i=0; i<newField.size(); i++) {
            field[c][i] = newField.get(i);
          }
          for(int i=newField.size(); i<12; i++) {
            field[c][i] = '.';
          }
        }

        round++;
      }
      System.out.println(round);
    }

    private static void bfs(int r, int c, char color) {
      ArrayDeque<int[]> deque = new ArrayDeque<>();
      ArrayDeque<int[]> pop = new ArrayDeque<>();
      boolean[][] visited = new boolean[6][12];
      deque.offer(new int[]{r, c});
      visited[r][c] = true;
      int count = 1;
      while(!deque.isEmpty()) {
        int[] current = deque.poll();
        pop.offer(current);
        for(int d=0; d<4; d++) {
          int nr = current[0] + dr[d];
          int nc = current[1] + dc[d];
          if(nr < 0 || nr >= 6 || nc < 0 || nc >= 12 
          || visited[nr][nc] || field[nr][nc] != color) continue;
          visited[nr][nc] = true;
          count++;
          deque.offer(new int[]{nr, nc});
        }
      }
      if(count >= 4) {
        boom = true;
        while(!pop.isEmpty()) {
          int[] item = pop.poll();
          field[item[0]][item[1]] = '.';
        }
      }   
    }
}