# 알고리즘 스터디

문제 링크를 이슈로 등록하면(여러 개 한 번에 가능), 문제마다 하위 이슈가 자동으로 만들어지고
풀이 폴더 생성부터 제출 검사·현황 집계까지 GitHub Actions가 처리합니다.

- 플랫폼: SWEA, 프로그래머스, 코드트리, 백준, 정올
- 언어: Java
- 구조: 주차별 폴더

## 어떻게 돌아가나요

```
① 문제 등록 (Issue)              ② 풀이 제출 (PR)              ③ 머지
──────────────────────          ─────────────────────────    ──────────────────────
주차 이슈에 링크 입력       →    solutions/week-01/           →  그 문제의 하위 이슈 체크리스트 체크
(한 줄에 하나, 여러 개 가능)       swea-1859/{내아이디}/           전원 제출 시 하위 이슈 자동 닫힘
   ↓ 자동                             ↓ 자동                        ↓ 자동
문제마다 하위 이슈 생성           경로 규칙 검사                 README 현황판 갱신
(Sub-issues로 주차 이슈에 연결)    javac 컴파일 검사              하위 이슈 전부 닫히면
문제별 폴더 + README 생성        주차/플랫폼 라벨 부여            주차 이슈도 자동 닫힘
문제별 제출 체크리스트 댓글
```

## 참여 방법

### 1. 문제 등록 (누구나)

[Issues → New issue → 📌 알고리즘 문제 등록](../../issues/new?template=problem.yml)에서
`주차`와 `문제 목록`을 입력하고 등록합니다. `문제 목록`은 한 줄에 문제 하나, `|`로 구분해서 여러 개를 한 번에 등록할 수 있습니다.

```
링크 | 제목(선택) | 번호(선택) | 난이도(선택) | 마감일(선택)
```

> 플랫폼은 링크 도메인(swexpertacademy.com · programmers.co.kr · codetree.ai · acmicpc.net · jungol.co.kr)으로 자동 판별합니다.
> SWEA는 링크에 문제 번호가 없어서 `번호`를 직접 입력해야 합니다. 프로그래머스·백준·정올은 비워 두면 링크에서 자동으로 추출하고, 코드트리는 링크에서 문제 슬러그를 자동으로 추출합니다.
> **제목도 프로그래머스·백준은 비워 두면 문제 페이지에서 자동으로 가져옵니다** — 이 두 곳은 링크 한 줄이면 충분합니다.
> SWEA·코드트리는 로그인이 필요한 페이지라, 정올은 GitHub Actions에서 페이지 접근이 막혀서 제목을 직접 입력해야 합니다. 예) `https://jungol.co.kr/problem/1101 | 신기한 수열`

이 이슈가 **주차 이슈(부모)**가 되고, 문제마다 **하위 이슈(자식)**가 하나씩 만들어져
[Sub-issues](https://docs.github.com/en/issues/tracking-your-work-with-issues/using-issues/adding-sub-issues)로 연결됩니다.
잠시 뒤 각 하위 이슈에 문제 폴더 경로와 참여 방법이 댓글로 달립니다.

### 2. 풀이 제출

```bash
git switch main && git pull
git switch -c solve/week-01-swea-1859-내아이디

mkdir -p solutions/week-01/swea-1859/내아이디
# solutions/week-01/swea-1859/내아이디/Solution.java 작성

git add . && git commit -m "solve: SWEA 1859 백만 장자 프로젝트"
git push -u origin HEAD
```

PR을 열면 봇이 경로 규칙과 컴파일을 검사하고 결과를 댓글로 남깁니다.

### 3. 리뷰 & 머지

리뷰어 승인 후 머지하면 해당 문제의 하위 이슈 체크리스트에 자동으로 체크되고,
전원이 제출하면 그 하위 이슈가 닫힙니다. 주차 이슈에 연결된 하위 이슈가 모두 닫히면
주차 이슈도 자동으로 닫힙니다.

## 디렉터리 규칙

```
solutions/
└── week-01/
    └── swea-1859/                ← {플랫폼}-{문제번호 또는 슬러그}
        ├── .problem.json         ← 워크플로가 생성 (건드리지 마세요)
        ├── README.md             ← 워크플로가 생성
        ├── JooeonLee/
        │   ├── v1/Solution.java   ← 풀이 여러 개는 하위 폴더로 (선택)
        │   └── v2/Solution.java
        └── another-member/
            └── Solution.java      ← 하나면 폴더에 바로
```

- 플랫폼 접두사: SWEA → `swea`, 프로그래머스 → `pgs`, 코드트리 → `ct`, 백준 → `boj`, 정올 → `jungol`
- 코드트리는 문제 번호 대신 링크의 슬러그를 씁니다. 예) `ct-codetree-omakase`
- 사람마다 폴더를 나눕니다. Java 풀이는 클래스명이 대부분 `Solution`(백준·정올은 `Main`)이라
  한 폴더에 모으면 컴파일이 깨집니다.
- 한 문제에 풀이를 여러 개 내려면 본인 폴더 아래 하위 폴더(`v1`, `bfs` 등)로 나눕니다. 폴더마다 따로 컴파일됩니다.
- 폴더 이름은 **본인 GitHub 아이디**와 정확히 같아야 합니다. 다르면 PR 검사에서 막힙니다.

자세한 규칙은 [CONTRIBUTING.md](CONTRIBUTING.md)를 참고하세요.

## 스터디원 관리

[`.github/study-members.yml`](.github/study-members.yml)에 GitHub 아이디를 추가하면
다음 문제부터 체크리스트에 포함됩니다. 파일을 지우면 레포 콜라보레이터 목록을 대신 사용합니다.

## 📊 스터디 현황

<!-- algo-study:board:start -->

> 마지막 갱신: 2026-12-28 · 등록된 문제 96개

### 🏆 제출 순위

| 순위 | 스터디원 | 푼 문제 | 진행률 |
| --- | --- | --- | --- |
| 🥇 | [@Sionparadox](https://github.com/Sionparadox) | 82 / 96 | 85% |
| 🥈 | [@alswlfl29](https://github.com/alswlfl29) | 80 / 96 | 83% |
| 🥉 | [@babirakkk](https://github.com/babirakkk) | 80 / 96 | 83% |
| 4 | [@JooeonLee](https://github.com/JooeonLee) | 80 / 96 | 83% |

### 📚 주차별 문제

<details open>
<summary><b>week-20</b> (5문제)</summary>

| 문제 | 이슈 | 제출 | 제출자 |
| --- | --- | --- | --- |
| [백준 15961 · 회전 초밥](https://acmicpc.net/problem/15961) | [#530](https://github.com/ssafy-class-16-room-09/Algorithm-01-03/issues/530) | 0 | - |
| [백준 16197 · 두 동전](https://acmicpc.net/problem/16197) | [#531](https://github.com/ssafy-class-16-room-09/Algorithm-01-03/issues/531) | 0 | - |
| [백준 16985 · Maaaaaaaaaze](https://acmicpc.net/problem/16985) | [#532](https://github.com/ssafy-class-16-room-09/Algorithm-01-03/issues/532) | 0 | - |
| [백준 2023 · 신기한 소수](https://acmicpc.net/problem/2023) | [#533](https://github.com/ssafy-class-16-room-09/Algorithm-01-03/issues/533) | 0 | - |
| [백준 28325 · 호숫가의 개미굴](https://acmicpc.net/problem/28325) | [#529](https://github.com/ssafy-class-16-room-09/Algorithm-01-03/issues/529) | 0 | - |

</details>

<details>
<summary><b>week-19</b> (5문제)</summary>

| 문제 | 이슈 | 제출 | 제출자 |
| --- | --- | --- | --- |
| [백준 11559 · Puyo Puyo](https://acmicpc.net/problem/11559) | [#501](https://github.com/ssafy-class-16-room-09/Algorithm-01-03/issues/501) | 0 | - |
| [백준 16137 · 견우와 직녀](https://acmicpc.net/problem/16137) | [#498](https://github.com/ssafy-class-16-room-09/Algorithm-01-03/issues/498) | 0 | - |
| [백준 16235 · 나무 재테크](https://acmicpc.net/problem/16235) | [#499](https://github.com/ssafy-class-16-room-09/Algorithm-01-03/issues/499) | 0 | - |
| [코드트리 26121101 · 출퇴근길](https://www.codetree.ai/ko/frequent-problems/hsat/problems/commute/description) | [#500](https://github.com/ssafy-class-16-room-09/Algorithm-01-03/issues/500) | 0 | - |
| [코드트리 26121102 · 외판원 순회 2](https://www.codetree.ai/ko/trails/complete/curated-cards/intro-traveling-salesman-problem-2/description) | [#502](https://github.com/ssafy-class-16-room-09/Algorithm-01-03/issues/502) | 0 | - |

</details>

<details>
<summary><b>week-18</b> (5문제)</summary>

| 문제 | 이슈 | 제출 | 제출자 |
| --- | --- | --- | --- |
| [백준 1194 · 달이 차오른다, 가자.](https://acmicpc.net/problem/1194) | [#464](https://github.com/ssafy-class-16-room-09/Algorithm-01-03/issues/464) | 4 | [@JooeonLee](https://github.com/JooeonLee), [@Sionparadox](https://github.com/Sionparadox), [@alswlfl29](https://github.com/alswlfl29), [@babirakkk](https://github.com/babirakkk) |
| [백준 17490 · 일감호에 다리 놓기](https://acmicpc.net/problem/17490) | [#465](https://github.com/ssafy-class-16-room-09/Algorithm-01-03/issues/465) | 4 | [@JooeonLee](https://github.com/JooeonLee), [@Sionparadox](https://github.com/Sionparadox), [@alswlfl29](https://github.com/alswlfl29), [@babirakkk](https://github.com/babirakkk) |
| [백준 2206 · 벽 부수고 이동하기](https://acmicpc.net/problem/2206) | [#463](https://github.com/ssafy-class-16-room-09/Algorithm-01-03/issues/463) | 4 | [@JooeonLee](https://github.com/JooeonLee), [@Sionparadox](https://github.com/Sionparadox), [@alswlfl29](https://github.com/alswlfl29), [@babirakkk](https://github.com/babirakkk) |
| [코드트리 261202 · 로봇이지나간경로](https://www.codetree.ai/ko/frequent-problems/hsat/problems/robot-passed-path/description) | [#466](https://github.com/ssafy-class-16-room-09/Algorithm-01-03/issues/466) | 0 | - |
| [프로그래머스 250136 · [PCCP 기출문제] 2번 / 석유 시추](https://school.programmers.co.kr/learn/courses/30/lessons/250136) | [#462](https://github.com/ssafy-class-16-room-09/Algorithm-01-03/issues/462) | 4 | [@JooeonLee](https://github.com/JooeonLee), [@Sionparadox](https://github.com/Sionparadox), [@alswlfl29](https://github.com/alswlfl29), [@babirakkk](https://github.com/babirakkk) |

</details>

<details>
<summary><b>week-17</b> (5문제)</summary>

| 문제 | 이슈 | 제출 | 제출자 |
| --- | --- | --- | --- |
| [백준 18809 · Gaaaaaaaaaarden](https://acmicpc.net/problem/18809) | [#431](https://github.com/ssafy-class-16-room-09/Algorithm-01-03/issues/431) | 4 | [@JooeonLee](https://github.com/JooeonLee), [@Sionparadox](https://github.com/Sionparadox), [@alswlfl29](https://github.com/alswlfl29), [@babirakkk](https://github.com/babirakkk) |
| [백준 20208 · 진우의 민트초코우유](https://acmicpc.net/problem/20208) | [#432](https://github.com/ssafy-class-16-room-09/Algorithm-01-03/issues/432) | 4 | [@JooeonLee](https://github.com/JooeonLee), [@Sionparadox](https://github.com/Sionparadox), [@alswlfl29](https://github.com/alswlfl29), [@babirakkk](https://github.com/babirakkk) |
| [백준 2811 · 상범이의 우울](https://acmicpc.net/problem/2811) | [#430](https://github.com/ssafy-class-16-room-09/Algorithm-01-03/issues/430) | 4 | [@JooeonLee](https://github.com/JooeonLee), [@Sionparadox](https://github.com/Sionparadox), [@alswlfl29](https://github.com/alswlfl29), [@babirakkk](https://github.com/babirakkk) |
| [백준 3967 · 매직 스타](https://acmicpc.net/problem/3967) | [#428](https://github.com/ssafy-class-16-room-09/Algorithm-01-03/issues/428) | 4 | [@JooeonLee](https://github.com/JooeonLee), [@Sionparadox](https://github.com/Sionparadox), [@alswlfl29](https://github.com/alswlfl29), [@babirakkk](https://github.com/babirakkk) |
| [백준 6987 · 월드컵](https://acmicpc.net/problem/6987) | [#429](https://github.com/ssafy-class-16-room-09/Algorithm-01-03/issues/429) | 4 | [@JooeonLee](https://github.com/JooeonLee), [@Sionparadox](https://github.com/Sionparadox), [@alswlfl29](https://github.com/alswlfl29), [@babirakkk](https://github.com/babirakkk) |

</details>

<details>
<summary><b>week-16</b> (5문제)</summary>

| 문제 | 이슈 | 제출 | 제출자 |
| --- | --- | --- | --- |
| [백준 10986 · 나머지 합](https://acmicpc.net/problem/10986) | [#387](https://github.com/ssafy-class-16-room-09/Algorithm-01-03/issues/387) | 4 | [@JooeonLee](https://github.com/JooeonLee), [@Sionparadox](https://github.com/Sionparadox), [@alswlfl29](https://github.com/alswlfl29), [@babirakkk](https://github.com/babirakkk) |
| [백준 11062 · 카드 게임](https://acmicpc.net/problem/11062) | [#386](https://github.com/ssafy-class-16-room-09/Algorithm-01-03/issues/386) | 0 | - |
| [백준 2696 · 중앙값 구하기](https://acmicpc.net/problem/2696) | [#385](https://github.com/ssafy-class-16-room-09/Algorithm-01-03/issues/385) | 4 | [@JooeonLee](https://github.com/JooeonLee), [@Sionparadox](https://github.com/Sionparadox), [@alswlfl29](https://github.com/alswlfl29), [@babirakkk](https://github.com/babirakkk) |
| [백준 3474 · 교수가 된 현우](https://acmicpc.net/problem/3474) | [#389](https://github.com/ssafy-class-16-room-09/Algorithm-01-03/issues/389) | 4 | [@JooeonLee](https://github.com/JooeonLee), [@Sionparadox](https://github.com/Sionparadox), [@alswlfl29](https://github.com/alswlfl29), [@babirakkk](https://github.com/babirakkk) |
| [백준 7432 · 디스크 트리](https://acmicpc.net/problem/7432) | [#388](https://github.com/ssafy-class-16-room-09/Algorithm-01-03/issues/388) | 4 | [@JooeonLee](https://github.com/JooeonLee), [@Sionparadox](https://github.com/Sionparadox), [@alswlfl29](https://github.com/alswlfl29), [@babirakkk](https://github.com/babirakkk) |

</details>

<details>
<summary><b>week-15</b> (5문제)</summary>

| 문제 | 이슈 | 제출 | 제출자 |
| --- | --- | --- | --- |
| [코드트리 261112123 · 이진 트리 최대 경로 합](https://www.codetree.ai/ko/trails/complete/curated-cards/challenge-binary-tree-maximum-path-sum/description) | [#372](https://github.com/ssafy-class-16-room-09/Algorithm-01-03/issues/372) | 4 | [@JooeonLee](https://github.com/JooeonLee), [@Sionparadox](https://github.com/Sionparadox), [@alswlfl29](https://github.com/alswlfl29), [@babirakkk](https://github.com/babirakkk) |
| [코드트리 261112456 · 로봇의 이동](https://www.codetree.ai/ko/frequent-problems/acpc/problems/1-1783051346/description) | [#373](https://github.com/ssafy-class-16-room-09/Algorithm-01-03/issues/373) | 4 | [@JooeonLee](https://github.com/JooeonLee), [@Sionparadox](https://github.com/Sionparadox), [@alswlfl29](https://github.com/alswlfl29), [@babirakkk](https://github.com/babirakkk) |
| [코드트리 261112789 · 인접하지 않게 색칠하기](https://www.codetree.ai/ko/trails/complete/curated-cards/challenge-coloring-not-adjacently/description) | [#375](https://github.com/ssafy-class-16-room-09/Algorithm-01-03/issues/375) | 2 | [@Sionparadox](https://github.com/Sionparadox), [@alswlfl29](https://github.com/alswlfl29) |
| [프로그래머스 136797 · 숫자 타자 대회](https://school.programmers.co.kr/learn/courses/30/lessons/136797) | [#374](https://github.com/ssafy-class-16-room-09/Algorithm-01-03/issues/374) | 4 | [@JooeonLee](https://github.com/JooeonLee), [@Sionparadox](https://github.com/Sionparadox), [@alswlfl29](https://github.com/alswlfl29), [@babirakkk](https://github.com/babirakkk) |
| [프로그래머스 389480 · 완전 범죄](https://school.programmers.co.kr/learn/courses/30/lessons/389480) | [#371](https://github.com/ssafy-class-16-room-09/Algorithm-01-03/issues/371) | 4 | [@JooeonLee](https://github.com/JooeonLee), [@Sionparadox](https://github.com/Sionparadox), [@alswlfl29](https://github.com/alswlfl29), [@babirakkk](https://github.com/babirakkk) |

</details>

<details>
<summary><b>week-14</b> (5문제)</summary>

| 문제 | 이슈 | 제출 | 제출자 |
| --- | --- | --- | --- |
| [코드트리 261105 · 빙하](https://www.codetree.ai/ko/trails/complete/curated-cards/challenge-glacier/description) | [#343](https://github.com/ssafy-class-16-room-09/Algorithm-01-03/issues/343) | 4 | [@JooeonLee](https://github.com/JooeonLee), [@Sionparadox](https://github.com/Sionparadox), [@alswlfl29](https://github.com/alswlfl29), [@babirakkk](https://github.com/babirakkk) |
| [프로그래머스 12979 · 기지국 설치](https://school.programmers.co.kr/learn/courses/30/lessons/12979) | [#341](https://github.com/ssafy-class-16-room-09/Algorithm-01-03/issues/341) | 4 | [@JooeonLee](https://github.com/JooeonLee), [@Sionparadox](https://github.com/Sionparadox), [@alswlfl29](https://github.com/alswlfl29), [@babirakkk](https://github.com/babirakkk) |
| [프로그래머스 12987 · 숫자 게임](https://school.programmers.co.kr/learn/courses/30/lessons/12987) | [#342](https://github.com/ssafy-class-16-room-09/Algorithm-01-03/issues/342) | 4 | [@JooeonLee](https://github.com/JooeonLee), [@Sionparadox](https://github.com/Sionparadox), [@alswlfl29](https://github.com/alswlfl29), [@babirakkk](https://github.com/babirakkk) |
| [프로그래머스 150365 · 미로 탈출 명령어](https://school.programmers.co.kr/learn/courses/30/lessons/150365) | [#344](https://github.com/ssafy-class-16-room-09/Algorithm-01-03/issues/344) | 4 | [@JooeonLee](https://github.com/JooeonLee), [@Sionparadox](https://github.com/Sionparadox), [@alswlfl29](https://github.com/alswlfl29), [@babirakkk](https://github.com/babirakkk) |
| [프로그래머스 468370 · 중요한 단어를 스포 방지](https://school.programmers.co.kr/learn/courses/30/lessons/468370) | [#340](https://github.com/ssafy-class-16-room-09/Algorithm-01-03/issues/340) | 4 | [@JooeonLee](https://github.com/JooeonLee), [@Sionparadox](https://github.com/Sionparadox), [@alswlfl29](https://github.com/alswlfl29), [@babirakkk](https://github.com/babirakkk) |

</details>

<details>
<summary><b>week-13</b> (5문제)</summary>

| 문제 | 이슈 | 제출 | 제출자 |
| --- | --- | --- | --- |
| [코드트리 2026222 · 식량 보급](https://www.codetree.ai/ko/frequent-problems/samsung-sw/problems/commissariat/description) | [#319](https://github.com/ssafy-class-16-room-09/Algorithm-01-03/issues/319) | 4 | [@JooeonLee](https://github.com/JooeonLee), [@Sionparadox](https://github.com/Sionparadox), [@alswlfl29](https://github.com/alswlfl29), [@babirakkk](https://github.com/babirakkk) |
| [프로그래머스 150366 · 표 병합](https://school.programmers.co.kr/learn/courses/30/lessons/150366) | [#321](https://github.com/ssafy-class-16-room-09/Algorithm-01-03/issues/321) | 4 | [@JooeonLee](https://github.com/JooeonLee), [@Sionparadox](https://github.com/Sionparadox), [@alswlfl29](https://github.com/alswlfl29), [@babirakkk](https://github.com/babirakkk) |
| [프로그래머스 1829 · 카카오프렌즈 컬러링북](https://school.programmers.co.kr/learn/courses/30/lessons/1829) | [#322](https://github.com/ssafy-class-16-room-09/Algorithm-01-03/issues/322) | 4 | [@JooeonLee](https://github.com/JooeonLee), [@Sionparadox](https://github.com/Sionparadox), [@alswlfl29](https://github.com/alswlfl29), [@babirakkk](https://github.com/babirakkk) |
| [프로그래머스 64064 · 불량 사용자](https://school.programmers.co.kr/learn/courses/30/lessons/64064?utm_source=chatgpt.com) | [#323](https://github.com/ssafy-class-16-room-09/Algorithm-01-03/issues/323) | 4 | [@JooeonLee](https://github.com/JooeonLee), [@Sionparadox](https://github.com/Sionparadox), [@alswlfl29](https://github.com/alswlfl29), [@babirakkk](https://github.com/babirakkk) |
| [SWEA 4070 · [Professional] 타일링](https://swexpertacademy.com/main/code/problem/problemDetail.do?problemLevel=5&problemLevel=6&contestProbId=AWI8A_hqZ70DFAUH&categoryId=AWI8A_hqZ70DFAUH&categoryType=CODE&problemTitle=&orderBy=PASS_RATE&selectCodeLang=JAVA&select-1=6&pageSize=10&pageIndex=2&problemLevel=5%2C6&&&&&&&&&) | [#320](https://github.com/ssafy-class-16-room-09/Algorithm-01-03/issues/320) | 4 | [@JooeonLee](https://github.com/JooeonLee), [@Sionparadox](https://github.com/Sionparadox), [@alswlfl29](https://github.com/alswlfl29), [@babirakkk](https://github.com/babirakkk) |

</details>

<details>
<summary><b>week-12</b> (5문제)</summary>

| 문제 | 이슈 | 제출 | 제출자 |
| --- | --- | --- | --- |
| [코드트리 12001 · 배터리 효율 최적화 하기](https://www.codetree.ai/ko/frequent-problems/hsat/problems/optimizing-battery-efficiency/description) | [#282](https://github.com/ssafy-class-16-room-09/Algorithm-01-03/issues/282) | 0 | - |
| [코드트리 12002 · 채광 로봇 시뮬레이션](https://www.codetree.ai/ko/frequent-problems/hsat/problems/mining-robot-simulation/description) | [#283](https://github.com/ssafy-class-16-room-09/Algorithm-01-03/issues/283) | 0 | - |
| [코드트리 12003 · 보안 담당자](https://www.codetree.ai/ko/frequent-problems/hsat/problems/security-manager/description) | [#284](https://github.com/ssafy-class-16-room-09/Algorithm-01-03/issues/284) | 4 | [@JooeonLee](https://github.com/JooeonLee), [@Sionparadox](https://github.com/Sionparadox), [@alswlfl29](https://github.com/alswlfl29), [@babirakkk](https://github.com/babirakkk) |
| [코드트리 12004 · 동전 프로모션](https://www.codetree.ai/ko/frequent-problems/hsat/problems/coin-promotion/description) | [#285](https://github.com/ssafy-class-16-room-09/Algorithm-01-03/issues/285) | 4 | [@JooeonLee](https://github.com/JooeonLee), [@Sionparadox](https://github.com/Sionparadox), [@alswlfl29](https://github.com/alswlfl29), [@babirakkk](https://github.com/babirakkk) |
| [코드트리 12005 · 자동차 전시장](https://www.codetree.ai/ko/frequent-problems/hsat/problems/car-showroom/description) | [#286](https://github.com/ssafy-class-16-room-09/Algorithm-01-03/issues/286) | 4 | [@JooeonLee](https://github.com/JooeonLee), [@Sionparadox](https://github.com/Sionparadox), [@alswlfl29](https://github.com/alswlfl29), [@babirakkk](https://github.com/babirakkk) |

</details>

<details>
<summary><b>week-11</b> (5문제)</summary>

| 문제 | 이슈 | 제출 | 제출자 |
| --- | --- | --- | --- |
| [코드트리 101112 · 성적 평가](https://www.codetree.ai/ko/frequent-problems/hsat/problems/grading/description) | [#262](https://github.com/ssafy-class-16-room-09/Algorithm-01-03/issues/262) | 4 | [@JooeonLee](https://github.com/JooeonLee), [@Sionparadox](https://github.com/Sionparadox), [@alswlfl29](https://github.com/alswlfl29), [@babirakkk](https://github.com/babirakkk) |
| [코드트리 123 · 3개씩 합치기](https://www.codetree.ai/ko/trails/complete/curated-cards/challenge-combine-3/description) | [#259](https://github.com/ssafy-class-16-room-09/Algorithm-01-03/issues/259) | 4 | [@JooeonLee](https://github.com/JooeonLee), [@Sionparadox](https://github.com/Sionparadox), [@alswlfl29](https://github.com/alswlfl29), [@babirakkk](https://github.com/babirakkk) |
| [코드트리 456 · 수하물 컨베이어 벨트](https://www.codetree.ai/ko/frequent-problems/samsung-sw/problems/baggage-conveyor-belt/description) | [#260](https://github.com/ssafy-class-16-room-09/Algorithm-01-03/issues/260) | 3 | [@JooeonLee](https://github.com/JooeonLee), [@Sionparadox](https://github.com/Sionparadox), [@alswlfl29](https://github.com/alswlfl29) |
| [코드트리 789 · 코디의 퍼즐 공방](https://www.codetree.ai/ko/frequent-problems/samsung-sw/problems/cody-puzzle-workshop/description) | [#261](https://github.com/ssafy-class-16-room-09/Algorithm-01-03/issues/261) | 4 | [@JooeonLee](https://github.com/JooeonLee), [@Sionparadox](https://github.com/Sionparadox), [@alswlfl29](https://github.com/alswlfl29), [@babirakkk](https://github.com/babirakkk) |
| [프로그래머스 12927 · 야근 지수](https://school.programmers.co.kr/learn/courses/30/lessons/12927) | [#263](https://github.com/ssafy-class-16-room-09/Algorithm-01-03/issues/263) | 4 | [@JooeonLee](https://github.com/JooeonLee), [@Sionparadox](https://github.com/Sionparadox), [@alswlfl29](https://github.com/alswlfl29), [@babirakkk](https://github.com/babirakkk) |

</details>

<details>
<summary><b>week-10</b> (5문제)</summary>

| 문제 | 이슈 | 제출 | 제출자 |
| --- | --- | --- | --- |
| [코드트리 12345 · 도로 보수 로봇](https://www.codetree.ai/ko/frequent-problems/hsat/problems/road-repair-robot/description) | [#244](https://github.com/ssafy-class-16-room-09/Algorithm-01-03/issues/244) | 4 | [@JooeonLee](https://github.com/JooeonLee), [@Sionparadox](https://github.com/Sionparadox), [@alswlfl29](https://github.com/alswlfl29), [@babirakkk](https://github.com/babirakkk) |
| [코드트리 67890 · 코디의 보석 공방](https://www.codetree.ai/ko/frequent-problems/samsung-sw/problems/jewel-workshop/description) | [#245](https://github.com/ssafy-class-16-room-09/Algorithm-01-03/issues/245) | 4 | [@JooeonLee](https://github.com/JooeonLee), [@Sionparadox](https://github.com/Sionparadox), [@alswlfl29](https://github.com/alswlfl29), [@babirakkk](https://github.com/babirakkk) |
| [프로그래머스 118667 · 두 큐 합 같게 만들기](https://school.programmers.co.kr/learn/courses/30/lessons/118667) | [#243](https://github.com/ssafy-class-16-room-09/Algorithm-01-03/issues/243) | 4 | [@JooeonLee](https://github.com/JooeonLee), [@Sionparadox](https://github.com/Sionparadox), [@alswlfl29](https://github.com/alswlfl29), [@babirakkk](https://github.com/babirakkk) |
| [프로그래머스 60057 · 문자열 압축](https://school.programmers.co.kr/learn/courses/30/lessons/60057) | [#242](https://github.com/ssafy-class-16-room-09/Algorithm-01-03/issues/242) | 4 | [@JooeonLee](https://github.com/JooeonLee), [@Sionparadox](https://github.com/Sionparadox), [@alswlfl29](https://github.com/alswlfl29), [@babirakkk](https://github.com/babirakkk) |
| [프로그래머스 72413 · 합승 택시 요금](https://school.programmers.co.kr/learn/courses/30/lessons/72413) | [#241](https://github.com/ssafy-class-16-room-09/Algorithm-01-03/issues/241) | 4 | [@JooeonLee](https://github.com/JooeonLee), [@Sionparadox](https://github.com/Sionparadox), [@alswlfl29](https://github.com/alswlfl29), [@babirakkk](https://github.com/babirakkk) |

</details>

<details>
<summary><b>week-09</b> (5문제)</summary>

| 문제 | 이슈 | 제출 | 제출자 |
| --- | --- | --- | --- |
| [코드트리 900654 · 인접한 칸 선택](https://www.codetree.ai/ko/trails/complete/curated-cards/challenge-pick-adjacent-cells/description) | [#217](https://github.com/ssafy-class-16-room-09/Algorithm-01-03/issues/217) | 4 | [@JooeonLee](https://github.com/JooeonLee), [@Sionparadox](https://github.com/Sionparadox), [@alswlfl29](https://github.com/alswlfl29), [@babirakkk](https://github.com/babirakkk) |
| [코드트리 91102 · 편안한 워크숍](https://www.codetree.ai/ko/frequent-problems/hsat/problems/easy-workshop/description) | [#216](https://github.com/ssafy-class-16-room-09/Algorithm-01-03/issues/216) | 4 | [@JooeonLee](https://github.com/JooeonLee), [@Sionparadox](https://github.com/Sionparadox), [@alswlfl29](https://github.com/alswlfl29), [@babirakkk](https://github.com/babirakkk) |
| [코드트리 9202 · 사물인식 최소 면적 산출 프로그램](https://www.codetree.ai/ko/frequent-problems/hsat/problems/minimum-area-for-object-recognition/description) | [#218](https://github.com/ssafy-class-16-room-09/Algorithm-01-03/issues/218) | 4 | [@JooeonLee](https://github.com/JooeonLee), [@Sionparadox](https://github.com/Sionparadox), [@alswlfl29](https://github.com/alswlfl29), [@babirakkk](https://github.com/babirakkk) |
| [프로그래머스 67258 · 보석 쇼핑](https://school.programmers.co.kr/learn/courses/30/lessons/67258) | [#214](https://github.com/ssafy-class-16-room-09/Algorithm-01-03/issues/214) | 4 | [@JooeonLee](https://github.com/JooeonLee), [@Sionparadox](https://github.com/Sionparadox), [@alswlfl29](https://github.com/alswlfl29), [@babirakkk](https://github.com/babirakkk) |
| [프로그래머스 68646 · 풍선 터트리기](https://school.programmers.co.kr/learn/courses/30/lessons/68646) | [#215](https://github.com/ssafy-class-16-room-09/Algorithm-01-03/issues/215) | 4 | [@JooeonLee](https://github.com/JooeonLee), [@Sionparadox](https://github.com/Sionparadox), [@alswlfl29](https://github.com/alswlfl29), [@babirakkk](https://github.com/babirakkk) |

</details>

<details>
<summary><b>week-08</b> (1문제)</summary>

| 문제 | 이슈 | 제출 | 제출자 |
| --- | --- | --- | --- |
| [코드트리 three-at-dawn-and-four-at-dusk · 조삼모사](https://www.codetree.ai/ko/frequent-problems/samsung-sw/problems/three-at-dawn-and-four-at-dusk/description) | [#188](https://github.com/ssafy-class-16-room-09/Algorithm-01-03/issues/188) | 4 | [@JooeonLee](https://github.com/JooeonLee), [@Sionparadox](https://github.com/Sionparadox), [@alswlfl29](https://github.com/alswlfl29), [@babirakkk](https://github.com/babirakkk) |

</details>

<details>
<summary><b>week-07</b> (5문제)</summary>

| 문제 | 이슈 | 제출 | 제출자 |
| --- | --- | --- | --- |
| [코드트리 72501 · 미생물 연구](https://www.codetree.ai/ko/frequent-problems/samsung-sw/problems/microbial-research/description) | [#168](https://github.com/ssafy-class-16-room-09/Algorithm-01-03/issues/168) | 4 | [@JooeonLee](https://github.com/JooeonLee), [@Sionparadox](https://github.com/Sionparadox), [@alswlfl29](https://github.com/alswlfl29), [@babirakkk](https://github.com/babirakkk) |
| [코드트리 72502 · 여왕개미](https://www.codetree.ai/ko/frequent-problems/samsung-sw/problems/queen-ant/description) | [#167](https://github.com/ssafy-class-16-room-09/Algorithm-01-03/issues/167) | 4 | [@JooeonLee](https://github.com/JooeonLee), [@Sionparadox](https://github.com/Sionparadox), [@alswlfl29](https://github.com/alswlfl29), [@babirakkk](https://github.com/babirakkk) |
| [프로그래머스 258705 · 산 모양 타일링](https://school.programmers.co.kr/learn/courses/30/lessons/258705) | [#169](https://github.com/ssafy-class-16-room-09/Algorithm-01-03/issues/169) | 4 | [@JooeonLee](https://github.com/JooeonLee), [@Sionparadox](https://github.com/Sionparadox), [@alswlfl29](https://github.com/alswlfl29), [@babirakkk](https://github.com/babirakkk) |
| [프로그래머스 468373 · 바이러스 파이프](https://school.programmers.co.kr/learn/courses/30/lessons/468373) | [#170](https://github.com/ssafy-class-16-room-09/Algorithm-01-03/issues/170) | 4 | [@JooeonLee](https://github.com/JooeonLee), [@Sionparadox](https://github.com/Sionparadox), [@alswlfl29](https://github.com/alswlfl29), [@babirakkk](https://github.com/babirakkk) |
| [프로그래머스 468377 · 힌트 스테이지](https://school.programmers.co.kr/learn/courses/30/lessons/468377) | [#171](https://github.com/ssafy-class-16-room-09/Algorithm-01-03/issues/171) | 4 | [@JooeonLee](https://github.com/JooeonLee), [@Sionparadox](https://github.com/Sionparadox), [@alswlfl29](https://github.com/alswlfl29), [@babirakkk](https://github.com/babirakkk) |

</details>

<details>
<summary><b>week-06</b> (5문제)</summary>

| 문제 | 이슈 | 제출 | 제출자 |
| --- | --- | --- | --- |
| [코드트리 20172 · 외주 수익 최대화하기](https://www.codetree.ai/ko/frequent-problems/samsung-sw/problems/max-of-outsourcing-profit/description) | [#154](https://github.com/ssafy-class-16-room-09/Algorithm-01-03/issues/154) | 4 | [@JooeonLee](https://github.com/JooeonLee), [@Sionparadox](https://github.com/Sionparadox), [@alswlfl29](https://github.com/alswlfl29), [@babirakkk](https://github.com/babirakkk) |
| [코드트리 20252 · 가로등 설치](https://www.codetree.ai/ko/frequent-problems/samsung-sw/problems/street-light-installation/description) | [#151](https://github.com/ssafy-class-16-room-09/Algorithm-01-03/issues/151) | 4 | [@JooeonLee](https://github.com/JooeonLee), [@Sionparadox](https://github.com/Sionparadox), [@alswlfl29](https://github.com/alswlfl29), [@babirakkk](https://github.com/babirakkk) |
| [프로그래머스 77486 · 다단계 칫솔 판매](https://school.programmers.co.kr/learn/courses/30/lessons/77486) | [#152](https://github.com/ssafy-class-16-room-09/Algorithm-01-03/issues/152) | 4 | [@JooeonLee](https://github.com/JooeonLee), [@Sionparadox](https://github.com/Sionparadox), [@alswlfl29](https://github.com/alswlfl29), [@babirakkk](https://github.com/babirakkk) |
| [프로그래머스 92343 · 양과 늑대](https://school.programmers.co.kr/learn/courses/30/lessons/92343) | [#153](https://github.com/ssafy-class-16-room-09/Algorithm-01-03/issues/153) | 4 | [@JooeonLee](https://github.com/JooeonLee), [@Sionparadox](https://github.com/Sionparadox), [@alswlfl29](https://github.com/alswlfl29), [@babirakkk](https://github.com/babirakkk) |
| [SWEA 25010 · 인기 검색어](https://swexpertacademy.com/main/talk/solvingClub/problemView.do?solveclubId=AZt8IiBqxEDHBIN6&contestProbId=AZih7SL6varHBINp&probBoxId=AZt8IiBqxEHHBIN6&type=PROBLEM&problemBoxTitle=Pro+%EA%B8%B0%EC%B6%9C&problemBoxCnt=31) | [#150](https://github.com/ssafy-class-16-room-09/Algorithm-01-03/issues/150) | 3 | [@JooeonLee](https://github.com/JooeonLee), [@Sionparadox](https://github.com/Sionparadox), [@babirakkk](https://github.com/babirakkk) |

</details>

<details>
<summary><b>week-05</b> (5문제)</summary>

| 문제 | 이슈 | 제출 | 제출자 |
| --- | --- | --- | --- |
| [프로그래머스 118669 · 등산코스 정하기](https://school.programmers.co.kr/learn/courses/30/lessons/118669) | [#114](https://github.com/ssafy-class-16-room-09/Algorithm-01-03/issues/114) | 4 | [@JooeonLee](https://github.com/JooeonLee), [@Sionparadox](https://github.com/Sionparadox), [@alswlfl29](https://github.com/alswlfl29), [@babirakkk](https://github.com/babirakkk) |
| [프로그래머스 132266 · 부대복귀](https://school.programmers.co.kr/learn/courses/30/lessons/132266) | [#113](https://github.com/ssafy-class-16-room-09/Algorithm-01-03/issues/113) | 4 | [@JooeonLee](https://github.com/JooeonLee), [@Sionparadox](https://github.com/Sionparadox), [@alswlfl29](https://github.com/alswlfl29), [@babirakkk](https://github.com/babirakkk) |
| [프로그래머스 42893 · 매칭 점수](https://school.programmers.co.kr/learn/courses/30/lessons/42893) | [#115](https://github.com/ssafy-class-16-room-09/Algorithm-01-03/issues/115) | 4 | [@JooeonLee](https://github.com/JooeonLee), [@Sionparadox](https://github.com/Sionparadox), [@alswlfl29](https://github.com/alswlfl29), [@babirakkk](https://github.com/babirakkk) |
| [SWEA 1267 · 작업순서](https://swexpertacademy.com/main/code/problem/problemDetail.do?contestProbId=AV18TrIqIwUCFAZN) | [#116](https://github.com/ssafy-class-16-room-09/Algorithm-01-03/issues/116) | 4 | [@JooeonLee](https://github.com/JooeonLee), [@Sionparadox](https://github.com/Sionparadox), [@alswlfl29](https://github.com/alswlfl29), [@babirakkk](https://github.com/babirakkk) |
| [SWEA 2382 · 미생물격리](https://swexpertacademy.com/main/code/problem/problemDetail.do?contestProbId=AV597vbqAH0DFAVl) | [#117](https://github.com/ssafy-class-16-room-09/Algorithm-01-03/issues/117) | 4 | [@JooeonLee](https://github.com/JooeonLee), [@Sionparadox](https://github.com/Sionparadox), [@alswlfl29](https://github.com/alswlfl29), [@babirakkk](https://github.com/babirakkk) |

</details>

<details>
<summary><b>week-04</b> (5문제)</summary>

| 문제 | 이슈 | 제출 | 제출자 |
| --- | --- | --- | --- |
| [프로그래머스 17685 · [3차] 자동완성](https://school.programmers.co.kr/learn/courses/30/lessons/17685) | [#96](https://github.com/ssafy-class-16-room-09/Algorithm-01-03/issues/96) | 4 | [@JooeonLee](https://github.com/JooeonLee), [@Sionparadox](https://github.com/Sionparadox), [@alswlfl29](https://github.com/alswlfl29), [@babirakkk](https://github.com/babirakkk) |
| [프로그래머스 42579 · 베스트앨범](https://school.programmers.co.kr/learn/courses/30/lessons/42579) | [#98](https://github.com/ssafy-class-16-room-09/Algorithm-01-03/issues/98) | 4 | [@JooeonLee](https://github.com/JooeonLee), [@Sionparadox](https://github.com/Sionparadox), [@alswlfl29](https://github.com/alswlfl29), [@babirakkk](https://github.com/babirakkk) |
| [프로그래머스 64062 · 징검다리 건너기](https://school.programmers.co.kr/learn/courses/30/lessons/64062) | [#97](https://github.com/ssafy-class-16-room-09/Algorithm-01-03/issues/97) | 4 | [@JooeonLee](https://github.com/JooeonLee), [@Sionparadox](https://github.com/Sionparadox), [@alswlfl29](https://github.com/alswlfl29), [@babirakkk](https://github.com/babirakkk) |
| [SWEA 1249 · 보급로](https://swexpertacademy.com/main/code/problem/problemDetail.do?contestProbId=AV15QRX6APsCFAYD) | [#94](https://github.com/ssafy-class-16-room-09/Algorithm-01-03/issues/94) | 4 | [@JooeonLee](https://github.com/JooeonLee), [@Sionparadox](https://github.com/Sionparadox), [@alswlfl29](https://github.com/alswlfl29), [@babirakkk](https://github.com/babirakkk) |
| [SWEA 3289 · 서로소 집합](https://swexpertacademy.com/main/code/problem/problemDetail.do?contestProbId=AWBJKA6qr2oDFAWr) | [#95](https://github.com/ssafy-class-16-room-09/Algorithm-01-03/issues/95) | 4 | [@JooeonLee](https://github.com/JooeonLee), [@Sionparadox](https://github.com/Sionparadox), [@alswlfl29](https://github.com/alswlfl29), [@babirakkk](https://github.com/babirakkk) |

</details>

<details>
<summary><b>week-03</b> (5문제)</summary>

| 문제 | 이슈 | 제출 | 제출자 |
| --- | --- | --- | --- |
| [프로그래머스 12902 · 3 x n 타일링](https://school.programmers.co.kr/learn/courses/30/lessons/12902) | [#71](https://github.com/ssafy-class-16-room-09/Algorithm-01-03/issues/71) | 4 | [@JooeonLee](https://github.com/JooeonLee), [@Sionparadox](https://github.com/Sionparadox), [@alswlfl29](https://github.com/alswlfl29), [@babirakkk](https://github.com/babirakkk) |
| [프로그래머스 468379 · 선인장 숨기기](https://school.programmers.co.kr/learn/courses/30/lessons/468379) | [#70](https://github.com/ssafy-class-16-room-09/Algorithm-01-03/issues/70) | 3 | [@JooeonLee](https://github.com/JooeonLee), [@Sionparadox](https://github.com/Sionparadox), [@babirakkk](https://github.com/babirakkk) |
| [프로그래머스 67259 · 경주로 건설](https://school.programmers.co.kr/learn/courses/30/lessons/67259) | [#69](https://github.com/ssafy-class-16-room-09/Algorithm-01-03/issues/69) | 4 | [@JooeonLee](https://github.com/JooeonLee), [@Sionparadox](https://github.com/Sionparadox), [@alswlfl29](https://github.com/alswlfl29), [@babirakkk](https://github.com/babirakkk) |
| [SWEA 3752 · 가능한 시험 점수](https://swexpertacademy.com/main/code/problem/problemDetail.do?problemLevel=3&problemLevel=4&contestProbId=AWHPkqBqAEsDFAUn) | [#72](https://github.com/ssafy-class-16-room-09/Algorithm-01-03/issues/72) | 4 | [@JooeonLee](https://github.com/JooeonLee), [@Sionparadox](https://github.com/Sionparadox), [@alswlfl29](https://github.com/alswlfl29), [@babirakkk](https://github.com/babirakkk) |
| [SWEA 4408 · 자기방으로 돌아가기](https://swexpertacademy.com/main/code/problem/problemDetail.do?problemLevel=3&problemLevel=4&contestProbId=AWNcJ2sapZMDFAV8) | [#73](https://github.com/ssafy-class-16-room-09/Algorithm-01-03/issues/73) | 3 | [@Sionparadox](https://github.com/Sionparadox), [@alswlfl29](https://github.com/alswlfl29), [@babirakkk](https://github.com/babirakkk) |

</details>

<details>
<summary><b>week-02</b> (5문제)</summary>

| 문제 | 이슈 | 제출 | 제출자 |
| --- | --- | --- | --- |
| [프로그래머스 42628 · 이중우선순위큐](https://school.programmers.co.kr/learn/courses/30/lessons/42628) | [#28](https://github.com/ssafy-class-16-room-09/Algorithm-01-03/issues/28) | 4 | [@JooeonLee](https://github.com/JooeonLee), [@Sionparadox](https://github.com/Sionparadox), [@alswlfl29](https://github.com/alswlfl29), [@babirakkk](https://github.com/babirakkk) |
| [프로그래머스 42884 · 단속카메라](https://school.programmers.co.kr/learn/courses/30/lessons/42884) | [#27](https://github.com/ssafy-class-16-room-09/Algorithm-01-03/issues/27) | 4 | [@JooeonLee](https://github.com/JooeonLee), [@Sionparadox](https://github.com/Sionparadox), [@alswlfl29](https://github.com/alswlfl29), [@babirakkk](https://github.com/babirakkk) |
| [프로그래머스 43105 · 정수 삼각형](https://school.programmers.co.kr/learn/courses/30/lessons/43105) | [#29](https://github.com/ssafy-class-16-room-09/Algorithm-01-03/issues/29) | 4 | [@JooeonLee](https://github.com/JooeonLee), [@Sionparadox](https://github.com/Sionparadox), [@alswlfl29](https://github.com/alswlfl29), [@babirakkk](https://github.com/babirakkk) |
| [SWEA 1824 · 혁진이의 프로그램 검증](https://swexpertacademy.com/main/solvingProblem/solvingProblem.do) | [#31](https://github.com/ssafy-class-16-room-09/Algorithm-01-03/issues/31) | 4 | [@JooeonLee](https://github.com/JooeonLee), [@Sionparadox](https://github.com/Sionparadox), [@alswlfl29](https://github.com/alswlfl29), [@babirakkk](https://github.com/babirakkk) |
| [SWEA 2477 · 차량 정비소](https://swexpertacademy.com/main/solvingProblem/solvingProblem.do) | [#30](https://github.com/ssafy-class-16-room-09/Algorithm-01-03/issues/30) | 4 | [@JooeonLee](https://github.com/JooeonLee), [@Sionparadox](https://github.com/Sionparadox), [@alswlfl29](https://github.com/alswlfl29), [@babirakkk](https://github.com/babirakkk) |

</details>

<details>
<summary><b>week-01</b> (5문제)</summary>

| 문제 | 이슈 | 제출 | 제출자 |
| --- | --- | --- | --- |
| [프로그래머스 42627 · 디스크 컨트롤러](https://school.programmers.co.kr/learn/courses/30/lessons/42627) | [#4](https://github.com/ssafy-class-16-room-09/Algorithm-01-03/issues/4) | 4 | [@JooeonLee](https://github.com/JooeonLee), [@Sionparadox](https://github.com/Sionparadox), [@alswlfl29](https://github.com/alswlfl29), [@babirakkk](https://github.com/babirakkk) |
| [프로그래머스 42892 · 길 찾기 게임](https://school.programmers.co.kr/learn/courses/30/lessons/42892) | [#3](https://github.com/ssafy-class-16-room-09/Algorithm-01-03/issues/3) | 4 | [@JooeonLee](https://github.com/JooeonLee), [@Sionparadox](https://github.com/Sionparadox), [@alswlfl29](https://github.com/alswlfl29), [@babirakkk](https://github.com/babirakkk) |
| [프로그래머스 43162 · 네트워크](https://school.programmers.co.kr/learn/courses/30/lessons/43162) | [#5](https://github.com/ssafy-class-16-room-09/Algorithm-01-03/issues/5) | 4 | [@JooeonLee](https://github.com/JooeonLee), [@Sionparadox](https://github.com/Sionparadox), [@alswlfl29](https://github.com/alswlfl29), [@babirakkk](https://github.com/babirakkk) |
| [프로그래머스 43238 · 입국심사](https://school.programmers.co.kr/learn/courses/30/lessons/43238) | [#6](https://github.com/ssafy-class-16-room-09/Algorithm-01-03/issues/6) | 4 | [@JooeonLee](https://github.com/JooeonLee), [@Sionparadox](https://github.com/Sionparadox), [@alswlfl29](https://github.com/alswlfl29), [@babirakkk](https://github.com/babirakkk) |
| [프로그래머스 81303 · 표 편집](https://school.programmers.co.kr/learn/courses/30/lessons/81303) | [#2](https://github.com/ssafy-class-16-room-09/Algorithm-01-03/issues/2) | 4 | [@JooeonLee](https://github.com/JooeonLee), [@Sionparadox](https://github.com/Sionparadox), [@alswlfl29](https://github.com/alswlfl29), [@babirakkk](https://github.com/babirakkk) |

</details>

<!-- algo-study:board:end -->
