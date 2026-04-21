import java.io.*;
import java.util.*;

public class Main {
    public static void main(String[] args) throws Exception {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());

        int W = Integer.parseInt(st.nextToken()); // 종이 가로 길이
        int H = Integer.parseInt(st.nextToken()); // 종이 세로 길이

        int N = Integer.parseInt(br.readLine());  // 자르는 횟수

        // 세로로 자르는 선(1)은 "가로 길이 W"를 쪼갠다 -> x좌표로 저장
        List<Integer> xCuts = new ArrayList<>();
        // 가로로 자르는 선(0)은 "세로 길이 H"를 쪼갠다 -> y좌표로 저장
        List<Integer> yCuts = new ArrayList<>();

        // 시작/끝 경계도 자른 것처럼 넣어두기
        xCuts.add(0);
        xCuts.add(W);
        yCuts.add(0);
        yCuts.add(H);

        for (int i = 0; i < N; i++) {
            st = new StringTokenizer(br.readLine());
            int dir = Integer.parseInt(st.nextToken()); // 0: 가로로 자름, 1: 세로로 자름
            int num = Integer.parseInt(st.nextToken()); // 점선 번호(좌표)

            if (dir == 0) {
                // 가로로 자르면 -> 높이(H) 방향이 쪼개짐 -> yCuts에 추가
                yCuts.add(num);
            } else {
                // 세로로 자르면 -> 너비(W) 방향이 쪼개짐 -> xCuts에 추가
                xCuts.add(num);
            }
        }

        Collections.sort(xCuts);
        Collections.sort(yCuts);

        int maxWidth = 0;
        for (int i = 1; i < xCuts.size(); i++) {
            int gap = xCuts.get(i) - xCuts.get(i - 1);
            if (gap > maxWidth) maxWidth = gap;
        }

        int maxHeight = 0;
        for (int i = 1; i < yCuts.size(); i++) {
            int gap = yCuts.get(i) - yCuts.get(i - 1);
            if (gap > maxHeight) maxHeight = gap;
        }

        System.out.println(maxWidth * maxHeight);
    }
}