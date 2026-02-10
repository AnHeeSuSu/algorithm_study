package AlgoStudy.algorithm_study.src.main.java.study.a03_gt.d03.p1941;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.ArrayDeque;
import java.util.Queue;

public class Main_안희수 {
    static String[] map;
    static int totalCnt, nums[], ans;
    static int[] dr = {1, -1, 0, 0}, dc = {0, 0, -1, 1}; // 상하좌우

    public static void main(String[] args) throws IOException{
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        totalCnt = 0;
        map = new String[25];
        nums = new int[7];


        for (int i=0; i<5; i++){
            String[] tmp = br.readLine().split("");
            for (int j=0; j<5; j++) {
                map[i*5+j] = tmp[j];
            }
        }
//	    System.out.println(Arrays.toString(map));
        combination(0, 0, 0);
        System.out.println(ans);

    }


    public static void combination(int cnt, int start, int Ycnt) {
        if (Ycnt >= 4) return;  // 볼 필요 없음(이게 먼저 와야 함)

        if (cnt == 7){
            // 인접 여부 확인
            if (bfs()) ++ans;
            return;
        }

        for (int i=start; i<25; i++) {
            nums[cnt] = i;
            combination(cnt+1, i+1, Ycnt + (map[i].equals("Y") ? 1 : 0));   // 직접 넣어주면 scnt가 수정된다.
        }
    }



    public static boolean bfs() {
        boolean[] selected = new boolean[25];
        boolean[] vis = new boolean[25];

        for (int i = 0; i < 7; i++) {
            selected[nums[i]] = true;  // 합집합 : 해당숫자 해당 비트 자리에 세팅
        }

        int cnt = 1;

        Queue<Integer> q = new ArrayDeque<>();
        q.add(nums[0]);  // 첫번째 원소 탐색
        vis[nums[0]] = true;  // 첫 원소 방문처리

        while(!q.isEmpty()) {
            int cur = q.poll();
            int r = cur / 5;
            int c = cur % 5;

            for (int i = 0; i < 4; i++) {  // 현 위치 기준 4방 탐색
                int nr = r + dr[i];
                int nc = c + dc[i];

                int next = nr*5+nc;  // 1차원 인덱스로 변환

                if ((nr<0 || nc<0 || nr>=5 || nc>=5)) continue;  // 범위 체크
                // 범위 내에 있다면 해당 방향으로 이동하여 갈 수 있는지 확인
                if(selected[next] && !vis[next]) {
                    vis[next] = true;
                    q.add(next);
                    ++cnt;
                }

            }

        }
        return cnt == 7;
    }
}