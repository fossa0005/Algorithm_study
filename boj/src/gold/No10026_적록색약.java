package gold;

import java.util.ArrayDeque;
import java.util.Scanner;

public class No10026_적록색약 {
	static int[] dr = new int[] {-1,1, 0, 0};
	static int[] dc = new int[]	{0,0,-1,1};
	static int N;
	static char[][] arr1;
	static char[][] arr2;
	static boolean[][] visited;
	static ArrayDeque<int[]> queue;
	static int cnt1, cnt2;
	
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		
		N = sc.nextInt();
		arr1 = new char[N][N];
		arr2 = new char[N][N];
		visited = new boolean[N][N];
		queue = new ArrayDeque<int[]>();
		
		for(int r=0; r<N; r++) {
			arr1[r] = sc.next().toCharArray();
			
			for(int c=0; c<N; c++) {
				if(arr1[r][c] == 'G') {
					arr2[r][c] = 'R';
				}
				else arr2[r][c] = arr1[r][c]; 
			}
		}
		
		//정상인
		for(int r=0; r<N; r++) {
			for(int c=0; c<N; c++) {
				if(visited[r][c]) continue;
				visited[r][c] = true;
				queue.add(new int[]{r,c});
				bfs(arr1[r][c], arr1);
				cnt1++;
			}
		}
		
		visited = new boolean[N][N];
		
		//적록색약
		for(int r=0; r<N; r++) {
			for(int c=0; c<N; c++) {
				if(visited[r][c]) continue;
				visited[r][c] = true;
				queue.add(new int[]{r,c});
				bfs(arr2[r][c], arr2);
				cnt2++;
			}
		}
		
		System.out.println(cnt1 + " " + cnt2);
		
		
	}
	
	//연속된 같은 문자 visited 처리하는 bfs
	static void bfs(char c, char[][] arr) {
		
		while(! queue.isEmpty()) {
			int[] curr = queue.poll();
			int cr = curr[0];
			int cc = curr[1]; 
			
			//상하좌우
			for(int dir=0; dir<4; dir++) {
				int nr = cr + dr[dir];
				int nc = cc + dc[dir];
				
				if(nr < 0 || nr >= N || nc < 0 || nc >= N) continue;
				if(visited[nr][nc]) continue;
				if(arr[nr][nc] == c) {
					visited[nr][nc] = true;
					queue.add(new int[] {nr, nc});
				}
			}
		}
		

	}
	

}
