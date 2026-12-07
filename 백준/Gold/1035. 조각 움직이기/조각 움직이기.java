import java.io.*;
import java.util.*;

public class Main {
    static int N;
    public static void main(String[] args) throws IOException {
        InputStreamReader reader = new InputStreamReader(System.in);
        BufferedReader br = new BufferedReader(reader);
        // input
        String[] arr = new String[5];
        for (int i=0; i<5; i++) {
            String line = br.readLine();
            arr[i] = line;
        }
        int bin = BoardUtil.str2bin(arr);
        N = 0;
        for (int i=0; i<25; i++) {
            if ((bin & (1<<i)) == 1<<i) {
                N++;
            }
        }
        // System.out.println(Integer.toBinaryString(bin));
        Board start = new Board(bin, 0);
        System.out.println(bfs(start));
    }
    static int bfs(Board start) {
        Queue<Board> q = new ArrayDeque<>();
        Set<Integer> vis = new HashSet<>();
        q.offer(start);
        vis.add(start.bin);

        while (!q.isEmpty()) {
            Board now = q.poll();

            if (BoardUtil.isAnswer(now)) {
//                System.out.println(BoardUtil.bin2str(now.bin));
                return now.moves;
            }
            for (int i=0; i<25; i++) {
                if ((now.bin & (1<<i)) == 1<<i) {
                    for (int d=0; d<4; d++) {
                        Board next = BoardUtil.getNextBoard(now, i, d);
                        if (next == null || vis.contains(next.bin)) continue;
                        vis.add(next.bin);
                        q.offer(next);
                    }
                }

            }
        }
        return 0;
    }
    static class BoardUtil {
        // u r d l
        static final int[] dr = {5, 0, -5, 0};
        static final int[] dc = {0, -1, 0, 1};
        static final int MAX = (1<<25) ;
        BoardUtil(){}
        /*
         * *...*    10001
         * .....    00000
         * ..... => 00000
         * .....    00000
         * *...*    10001
         *
         * 10001 00000 00000 00000 10001
         * for i -> 25
         * if bin & (1<<i) : shift
         * */
        static int str2bin(String[] board) {
            int rtn = 0;
            if (board.length != 5) return rtn;
            int k = 25;
            for (int i=0; i<5; i++) {
                for (int j=0; j<5; j++) {
                    k--;
                    char c = board[i].charAt(j);
                    if (c == '*') {
                        rtn |= (1<<k);
                    }
                }
            }
            return rtn;
        }
        static String bin2str(int bin) {
            StringBuilder sb = new StringBuilder();
            for (int i=24; i>=0; i--) {
                if ((bin & (1<<i)) == (1<<i)) {
                    sb.append('1');
                } else sb.append('0');
                if (i % 5 == 0) sb.append('\n');
            }
            return sb.toString();
        }
        static boolean oob(int bin) {
            return bin >= MAX || bin <= 0;
        }
        static Board getNextBoard(Board board, int i, int d) {
            if (i>=20 && d == 0) return null;
            if (i%5 == 0 && d == 1) return null;
            if (i <5 && d == 2) return null;
            if (i%5 == 4 && d == 3) return null;

            int bin = board.bin;
            bin = bin^(1<<i);
            i += dr[d];
            i += dc[d];
            bin |= (1<<i);
            if (oob(bin)) return null;

            return new Board(bin, board.moves+1);
        }
        static boolean isAnswer(Board board) {
            // bfs
            int s = 0;
            for (int i=0; i<25; i++) {
                if ((board.bin & (1<<i)) == (1<<i)) {
                    s = i;
                    break;
                }
            }
            Queue<Integer> q = new ArrayDeque<>();
            q.offer(s);
            boolean[] vis = new boolean[25];
            vis[s] = true;
            while (!q.isEmpty()) {
                int n = q.poll();
                for (int d=0; d<4; d++) {
                    if (n>=20 && d == 0) continue;
                    if (n%5 == 0 && d == 1) continue;
                    if (n<5 && d == 2) continue;
                    if (n%5 == 4 && d == 3) continue;
                    int nn = n + dr[d] + dc[d];
                    if (nn < 0 || nn >= 25 || vis[nn]) continue;
                    if ((board.bin & (1<<nn)) == 1<<nn) {
                        vis[nn] = true;
                        q.offer(nn);
                    }
                }
            }
            int cnt = 0;

            for (int i=0; i<25; i++) {
                if (vis[i]) cnt++;
            }

            return cnt == N;
        }

    }
    static class Board {
        int bin;
        int moves;

        Board() {
            this.bin = 0;
            this.moves = 0;
        }
        Board(int bin, int moves) {
            this.bin = bin;
            this.moves = moves;
        }

    }
}
