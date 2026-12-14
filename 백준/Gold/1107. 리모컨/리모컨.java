import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

public class Main {
    static boolean[] visited = new boolean[10];
    static String N = "";
    static int min;
    static int goal;

    public static void main(String[] args) throws Exception {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        N = br.readLine();
        if (N.equals("100")) {
            System.out.println(0);
            return;
        }
        int M = Integer.parseInt(br.readLine());
        if (M != 0) {
            StringTokenizer st = new StringTokenizer(br.readLine());
            for (int i = 0; i < M; i++) {
                visited[Integer.parseInt(st.nextToken())] = true;
            }
        }
        goal = Integer.parseInt(N);
        min = Math.abs(goal - 100);
        backtracking(0, 0);
        System.out.println(min);
    }

    private static void backtracking(int depth, int num) {
        if (depth > 0) {
            min = Math.min(min, depth + Math.abs(num - goal));
        }
        if (depth == 6) {
            return;
        }
        for (int i = 0; i < 10; i++) {
            if (!visited[i]) {
                backtracking(depth + 1, num * 10 + i);
            }
        }
    }
}