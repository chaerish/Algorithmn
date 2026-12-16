import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

public class Main {
    static boolean[][] visited;
    static int N, M;
    static int max;
    static int[][] arr;
    static int[] dx = {-1, 1, 0, 0};
    static int[] dy = {0, 0, -1, 1};

    public static void main(String[] args) throws Exception {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());
        N = Integer.parseInt(st.nextToken());
        M = Integer.parseInt(st.nextToken());

        arr = new int[N][M];
        visited = new boolean[N][M];
        for (int i = 0; i < N; i++) {
            st = new StringTokenizer(br.readLine());
            for (int j = 0; j < M; j++) {
                arr[i][j] = Integer.parseInt(st.nextToken());
            }
        }
        for (int i = 0; i < N; i++) {
            for (int j = 0; j < M; j++) {
                if (!visited[i][j]) {
                    visited[i][j] = true;
                    dfs(i, j, arr[i][j], 1);
                    visited[i][j] = false;
                    //ㅗ, ㅜ, ㅏ, ㅓ dfs는 한경로에서 쭉가는거만 탐색 가능해서 하나만 튀어나와있는 특수기호들은 특수처리.
                    check(i, j);
                }
            }
        }
        System.out.println(max);
    }

    private static void check(int x, int y) {
        for (int skip = 0; skip < 4; skip++) {
            int sum = arr[x][y];
            int cnt = 1;
            for (int d = 0; d < 4; d++) {
                if (d == skip) {
                    continue; //한 점을 정해서 상하좌우 탐색하되, 상하좌우중 하나를 스킵하는 형식으로 하면 ㅗ ㅏ ㅓ ㅜ 모양4개 채울수있음.
                }
                int nx = dx[d] + x;
                int ny = dy[d] + y;

                if (nx < 0 || nx >= N || ny < 0 || ny >= M) {
                    continue;
                }
                if (visited[nx][ny]) {
                    continue;
                }
                sum += arr[nx][ny];
                cnt++;
            }
            if (cnt == 4) {
                max = Math.max(sum, max);
            }
        }
    }

    private static void dfs(int x, int y, int sum, int depth) {
        if (depth == 4) {
            max = Math.max(sum, max);
            return;
        }
        for (int d = 0; d < 4; d++) {
            int nx = dx[d] + x;
            int ny = dy[d] + y;

            if (nx < 0 || nx >= N || ny < 0 || ny >= M) {
                continue;
            }
            if (visited[nx][ny]) {
                continue;
            }
            visited[nx][ny] = true;
            dfs(nx, ny, sum + arr[nx][ny], depth + 1);
            visited[nx][ny] = false;
        }
    }

}