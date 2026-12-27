import java.util.*;
import java.io.*;

class Tree {
  int pos, age;
  Tree(int pos, int age) {
    this.pos = pos;
    this.age = age;
  }
}

public class Main {
  private static int[] dr = {-1, 0, 1, 0, -1, -1, 1, 1};
  private static int[] dc = {0, -1, 0, 1, -1, 1, -1, 1};

  private static int N, M, K;
  private static int[] A;
  private static int[] nourishment; // 각 칸의 양분
  private static List<Tree> trees; // 나무 정보
  public static void main(String[] args) throws IOException {
    BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
    StringTokenizer st = new StringTokenizer(br.readLine());
    N = Integer.parseInt(st.nextToken()); // NxN
    M = Integer.parseInt(st.nextToken()); // 처음 심어져있는 나무 수
    K = Integer.parseInt(st.nextToken()); // 년도

    A = new int[N*N]; // 각 칸에 추가되는 양분의 양
    for(int i=0; i<N; i++) {
      st = new StringTokenizer(br.readLine());
      for(int j=0; j<N; j++) {
        A[matrixToArr(i, j)] = Integer.parseInt(st.nextToken());
      }
    }

    nourishment = new int[N*N]; // 초기 영양분
    for(int i=0; i<N*N; i++) {
      nourishment[i] = 5; // 가장 처음에 양분은 5만큼씩 있음
    }

    trees = new ArrayList<>(); // 초기 땅 위 나무 정보
    for(int m=0; m<M; m++) {
      st = new StringTokenizer(br.readLine());
      int x = Integer.parseInt(st.nextToken()) - 1;
      int y = Integer.parseInt(st.nextToken()) - 1;
      int z = Integer.parseInt(st.nextToken()); // 높이
      trees.add(new Tree(matrixToArr(x, y), z));
    }

    for(int k=0; k<K; k++) { // K년 동안 반복
      Collections.sort(trees, (t1, t2) -> {
        if(t1.pos != t2.pos) return Integer.compare(t1.pos, t2.pos);
        return Integer.compare(t1.age, t2.age);
      });

      springAndSummer(); // 봄, 여름
      fall(); // 가을
      winter(); // 겨울
    }

    System.out.println(trees.size());

    br.close();
  }

  // 봄: 자신의 나이만큼 양분 먹고, 나이 1 증가
  // - 나무가 있는 1x1 크기의 칸에 있는 양분만 먹을 수 있음
  // - 한 칸에 여러 개 나무 존재 시, 어린 나무부터 양분 먹음
  // - 땅에 양분 부족해서 자신의 나이만큼 양분 못먹을 시 죽음
  private static void springAndSummer() {
    List<Tree> aliveTrees = new ArrayList<>(); // 살아남는 나무들
    Deque<Tree> dieTrees = new ArrayDeque<>(); // 죽는 나무들
    for(int t=0; t<trees.size(); t++) {
      Tree tree = trees.get(t);
      if(nourishment[tree.pos] < tree.age) { // 나이만큼 양분 못 먹는 경우
        dieTrees.offer(tree);
        continue;
      }
      nourishment[tree.pos] -= tree.age; // 나무가 양분 먹음
      tree.age+=1;
      aliveTrees.add(tree);
    }

    // 여름: 봄에 죽은 나무가 양분으로 변함
    // - 죽은 나무마다 나이를 2로 나눈 값이 양분 추가됨(소수점 버림)
    for(Tree tree : dieTrees) { // 봄에 죽은 나무가 존재하면
      nourishment[tree.pos] += (tree.age / 2);
    }

    trees = aliveTrees;
  }

  // 가을: 나무 번식(나이가 5의 배수이어야 번식 가능)
  // - 인접합 8개 칸에 나이가 1인 나무가 생김
  // - 땅 벗어나는 칸에는 나무 안생김
  private static void fall() {
    int size = trees.size();
    for(int t=0; t<size; t++) {
      Tree tree = trees.get(t);
      int r = tree.pos / N;
      int c = tree.pos % N;
      if(tree.age % 5 == 0) { // 나이가 5의 배수이어야 번식 가능
        for(int d=0; d<8; d++) {
          int nr = r + dr[d];
          int nc = c + dc[d];
          if(nr < 0 || nc < 0 || nr >= N || nc >= N) continue; // 땅 벗어난 칸은 번식 X
          trees.add(new Tree(matrixToArr(nr, nc), 1)); // 나이가 1인 나무 생김
        }
      }
    }
  }
  // 겨울: S2D2(로봇)가 땅 돌아다니면서 땅에 양분 추가
  // - 각 칸에 추가되는 양분의 양은 A[r][c]
  private static void winter() {
    for(int n=0; n<N*N; n++) {
      nourishment[n] += A[n];
    }
  }

  private static int matrixToArr(int r, int c) {
    return r * N + c;
  }
}