import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.util.ArrayDeque;
import java.util.Deque;
import java.util.StringTokenizer;

public class Main {

    public static void main(String[] args) throws Exception {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());
        int N = Integer.parseInt(st.nextToken());
        int M = Integer.parseInt(st.nextToken());
        int[] dx = {-1, 1, 0, 0};
        int[] dy = {0, 0, -1, 1};
        boolean[][] arr = new boolean[N][M];

        boolean[][] visited = new boolean[N][M];
        for (int i = 0; i < N; i++) {
            String line = br.readLine();
            for (int j = 0; j < M; j++) {
                char c = line.charAt(j);
                if (c == '1') {
                    arr[i][j] = true;
                } else {
                    arr[i][j] = false;
                }
            }
        }
        Deque<int[]> dq = new ArrayDeque<>();
        dq.add(new int[]{0, 0, 1});
        visited[0][0] = true;
        while (!dq.isEmpty()) {
            int[] cur = dq.poll();
            int cx = cur[0];
            int cy = cur[1];
            if (cx == N - 1 && cy == M - 1) {
                System.out.println(cur[2]);
                break;
            }
            for (int i = 0; i < 4; i++) {
                int nx = cx + dx[i];
                int ny = cy + dy[i];
                if (nx < 0 || nx >= N || ny < 0 || ny >= M) {
                    continue;
                }
                if (!visited[nx][ny] && arr[nx][ny]) {
                    visited[nx][ny] = true;
                    dq.add(new int[]{nx, ny, cur[2] + 1});
                }
            }
        }

    }
}