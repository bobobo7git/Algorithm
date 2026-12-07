import java.io.*;
import java.util.StringTokenizer;

public class Main {
    public static void main(String... args) throws IOException {
        InputStreamReader reader = new InputStreamReader(System.in);
        BufferedReader br = new BufferedReader(reader);

        int N = Integer.parseInt(br.readLine());
        int[][] dice = new int[N][6];
        for (int i=0; i<N; i++) {
            StringTokenizer st = new StringTokenizer(br.readLine());
            for (int j=0; j<6; j++) {
                int n = Integer.parseInt(st.nextToken());
                dice[i][j] = n;
            }
        }
        // 0:5, 1:3, 2:4, 3:1, 4:2, 5:0
        int[] counterIdx = new int[]{5,3,4,1,2,0};
        int ans = 0;
        // first dice: for every face
        for (int i=0; i<6; i++) {
            int sum = 0;
            int roofIdx = counterIdx[i];
            for (int j=0; j<6; j++) {
                if (j != roofIdx && j != i) {
                    sum = Math.max(sum, dice[0][j]);
                }
            }
            int roof = dice[0][roofIdx];
            // set next dice
            for (int j=1; j<N; j++) {
                // get matched floor face
                int floorIdx = -1;
                for (int k=0; k<6; k++) {
                    if (dice[j][k] == roof) {
                        floorIdx = k;
                        roofIdx = counterIdx[k];
                        roof = dice[j][roofIdx];
                        break;
                    }
                }
                // get max face
                int max = 0;
                for (int k=0; k<6; k++) {
                    if (k != floorIdx && k != counterIdx[floorIdx]) {
                        max = Math.max(max, dice[j][k]);
                    }
                }
                sum += max;
            }
            ans = Math.max(ans, sum);
        }
        System.out.println(ans);
    }

}
