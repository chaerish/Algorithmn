import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

public class Main {
    static boolean[][] visited;
    static int N, M, X, Y;
    static int max;
    static int[][] arr;
    static int[] dp;
    static int[] dx = {-1, 1, 0, 0};
    static int[] dy = {0, 0, -1, 1};

    public static void main(String[] args) throws Exception {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
//        test = Integer.parseInt(br.readLine());
//        M = Integer.parseInt(st.nextToken());
        N = Integer.parseInt(br.readLine());
        arr = new int[N][2];
//        X = Integer.parseInt(st.nextToken());
//        Y = Integer.parseInt(st.nextToken());
        StringTokenizer st;
        for (int i = 0; i < N; i++) {
            st = new StringTokenizer(br.readLine());
            arr[i][0] = Integer.parseInt(st.nextToken());
            arr[i][1] = Integer.parseInt(st.nextToken());
        }
        dp = new int[N + 1];
        for (int i = 0; i < N; i++) {
            int day = arr[i][0];
            int money = arr[i][1];
            if (i + day <= N) {
                dp[i + day] = Math.max(dp[i + day], dp[i] + money);
            }
            //상담을 하지 않음.
            dp[i + 1] = Math.max(dp[i], dp[i + 1]);
        }
        System.out.println(dp[N]);
//        dfs(0, 0);
//        System.out.println(max);
    }

//    private static void dfs(int date, int sum) {
//        if (date == N) {
//            max = Math.max(max, sum);
//            return;
//        }
//        int day = arr[date][0];
//        int money = arr[date][1];
//        if (date + day <= N) {
//            dfs(date + day, sum + money);
//        }
//        dfs(date + 1, sum);
//    }

}