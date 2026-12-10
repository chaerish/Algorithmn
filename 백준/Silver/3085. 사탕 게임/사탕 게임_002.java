import java.io.BufferedReader;
import java.io.InputStreamReader;

public class Main {

    public static void main(String[] args) throws Exception {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        int N = Integer.parseInt(br.readLine());
        int[] dx = {0, 1};
        int[] dy = {1, 0};
        char[][] arr = new char[N][N];
        boolean[][] visited = new boolean[N][N];
        for (int i = 0; i < N; i++) {
            String line = br.readLine();
            for (int j = 0; j < N; j++) {
                arr[i][j] = line.charAt(j);
            }
        }
        int MAX = 1;
        MAX = Math.max(find(arr), MAX);
        if (MAX == N) {
            System.out.println(MAX);
            return;
        }
        for (int cx = 0; cx < N; cx++) {
            for (int cy = 0; cy < N; cy++) {
                for (int i = 0; i < 2; i++) {
                    int nx = cx + dx[i];
                    int ny = cy + dy[i];

                    if (nx < 0 || nx >= N || ny < 0 || ny >= N) {
                        continue;
                    }

                    if (arr[nx][ny] != arr[cx][cy]) {
                        char temp = arr[nx][ny];
                        arr[nx][ny] = arr[cx][cy];
                        arr[cx][cy] = temp;

                        MAX = Math.max(MAX, find(arr));

                        temp = arr[nx][ny];
                        arr[nx][ny] = arr[cx][cy];
                        arr[cx][cy] = temp;
                    }
                }
            }
        }

        System.out.println(MAX);
    }

    private static int find(char[][] carr) {
        //행
        int len = carr.length;
        int max = 1;
        char word = carr[0][0];
        for (int i = 0; i < len; i++) {
            int cnt = 1;
            for (int j = 1; j < len; j++) {
                if (carr[i][j] == carr[i][j - 1]) {
                    cnt++;
                } else {
                    cnt = 1;
                }
                max = Math.max(cnt, max);
            }
        }
        for (int i = 0; i < len; i++) {
            int cnt = 1;
            for (int j = 1; j < len; j++) {
                if (carr[j - 1][i] == carr[j][i]) {
                    cnt++;
                } else {
                    cnt = 1;
                }
                max = Math.max(cnt, max);
            }
        }
        return max;
    }
}