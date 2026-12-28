import java.util.*;
import java.io.*;

public class Main {
  static int H=12, W=6;
  static char[][] field;
  static int[] dr = new int[] {-1, 1, 0, 0};
  static int[] dc = new int[] {0, 0, -1, 1};
  static ArrayDeque<Integer> queue;
  static boolean[] visited;

  public static void main(String[] args) throws IOException {
    BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

    field = new char[H][W];
    queue = new ArrayDeque<>();
    visited = new boolean[H*W];
    for(int r=H-1; r>=0; r--) field[r] = br.readLine().toCharArray();

    int answer = 0;
    while(true){
      if(!pop()) break;
      fall();
      answer++;
    }

    System.out.println(answer);
  }

  private static boolean pop(){
    boolean ret = false;

    queue.clear();
    Arrays.fill(visited, false);
    for(int r=0; r<H; r++){
      for (int c=0; c<W; c++){
        int p = r*W+c;
        if(field[r][c] == '.' || visited[p]) continue;
        for(int pos:bfs(p)) {
          field[pos/W][pos%W] = '.';
          ret = true;
        }
      }
    }
    return ret;
  }

  private static ArrayList<Integer> bfs(int pos){
    ArrayList<Integer> ret = new ArrayList<>();

    ret.add(pos);
    queue.offer(pos);
    visited[pos] = true;
    char ch = field[pos/W][pos%W];

    while(!queue.isEmpty()){
      int curr = queue.poll();
      int r = curr/W;
      int c = curr%W;
      for(int d=0; d<4; d++){
        int nr=r+dr[d], nc=c+dc[d];
        if(nr<0 || nr>=H || nc<0 || nc>=W) continue;
        int np = nr*W+nc;
        if(field[nr][nc] != ch || visited[np]) continue;
        visited[np] = true;
        queue.offer(np);
        ret.add(np);
      }
    }
    return ret.size() >= 4 ? ret : new ArrayList<>();
  }

  private static void fall(){
    for (int c=0; c<W; c++){
      ArrayList<Character> list = new ArrayList<>();
      for(int r=0; r<H; r++){
        if(field[r][c] == '.') continue;
        list.add(field[r][c]);
      }
      for(int r=0; r<H; r++){
        if(r >= list.size()) {
          field[r][c] = '.';
          continue;
        }
        field[r][c] = list.get(r);
      }
    }
  }
}

/*
아 바뀐열만 추적해서 바꾸게 하고싶은데 귀찮다

*/