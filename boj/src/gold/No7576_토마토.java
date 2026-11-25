package gold;


import java.util.ArrayDeque;
import java.util.Arrays;
import java.util.Scanner;

public class No7576_토마토 {
	static int N, M;
	static int[] dr = new int[]{-1, 1, 0, 0};
	static int[] dc = new int[]{0, 0, -1, +1};
	static int[][] arr; //1: 익음 0: 안익음
	static ArrayDeque<int[]> queue; //익은토마토 [r, c, 깊이]
	static int res;
	
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		
		M = sc.nextInt();
		N = sc.nextInt();
		arr = new int[N][M];
		queue = new ArrayDeque<int[]>();
		
		for(int r=0; r<N; r++) {
			for(int c=0; c<M; c++) {
				arr[r][c] = sc.nextInt();
				if(arr[r][c] == 1) {
					queue.add(new int[]{r,c,0});
				}
			}
		}
		
		//익은 토마토 하나 -> 상하좌우 익힘 처리, 큐에 넣음 -> 반복
		while(! queue.isEmpty()) {
			int[] curr = queue.poll();
			int cr = curr[0];
			int cc = curr[1];
			int depth = curr[2];
			res = depth;
			
			for(int dir=0; dir<4; dir++) { //상하좌우
				int nr = cr + dr[dir];
				int nc = cc + dc[dir];
				
				if(nr < 0 || nr >= N || nc < 0 || nc >= M) continue;
				if(arr[nr][nc] == -1) continue;
				if(arr[nr][nc] == 1) continue;
				
				arr[nr][nc] = 1; //익음
				queue.add(new int[] {nr, nc, depth+1});
			}
		}

		
		//안익은 토마토 있으면
		outer:
		for(int r=0; r<N; r++) {
			for(int c=0; c<M; c++) {
				if(arr[r][c] == 0) {
					res = -1;
					break outer;
				}
			}
		}
		

		System.out.println(res);
	
	}
	
	
}
