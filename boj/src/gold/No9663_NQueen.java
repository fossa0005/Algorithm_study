package gold;

import java.util.Scanner;

public class No9663_NQueen {
	//어떠한 두 퀸도 같은 행, 같은 열, 같은 대각선 위에 있으면 안됨
	//NxN 사이즈에 퀸 N개이므로, 모든 행과 열에 퀸이 하나씩 있어야함
	//즉 모든 r에 대해 퀸이 놓인 c가 존재
	//r번째 순서에 c 뽑는 순열 문제로 생각
	
	static int N;
	static boolean[] visitedCol;
	static int[][] arr;
	static int cnt;
	
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		
		N = sc.nextInt();
		arr =  new int[N][N];
		visitedCol = new boolean[N];
		cnt = 0;
		
		
		dfs(0);
		
		System.out.println(cnt);
	}
	
	
	//순열
	static void dfs(int r) {
		if(r == N) {
			cnt++;
			return;
		}
		
		for(int c=0; c<N; c++) {
			if(visitedCol[c]) continue;
			if(checkX(r, c) == false) continue;
			
					visitedCol[c] = true;
					arr[r][c] =1;
					dfs(r + 1);
					visitedCol[c] = false;
					arr[r][c] = 0;
			
		}
	}
	
	//대각선 방향 퀸 없는지 검사
	static boolean checkX(int a, int b) {
		
		
		for(int n=1; n<N; n++) {
			for(int r=a-n; r<=a+n; r+=2*n) {
				for(int c=b-n; c<=b+n; c+=2*n) {
					if(r >= N || r < 0 || c >= N || c < 0) continue;
					if(arr[r][c] == 1) return false;
				}
			}	
		}
		
		return true;
	}
}
