package gold;

import java.util.Arrays;
import java.util.Scanner;

//일반 dfs사용시 시간초과
public class No12865_평범한배낭 {
	static int N, K;
	static int[][] items; //[w, v]
	static int maxV;
	static int[][] dp; //dp[i][currW] = currV의 최대값
	
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		
		N = sc.nextInt();
		K = sc.nextInt();
		items = new int[N][2];
		dp = new int[N][K+1];
		maxV = 0;
		
		for(int[] row : dp) {
			Arrays.fill(row, -1);
		}
		
		
		for(int n=0; n<N; n++) {
			items[n][0] = sc.nextInt();
			items[n][1] = sc.nextInt();
		}
		
		dfs(0, 0, 0);
		
		System.out.println(maxV);
		
	}
	
	
	
	//i번째 물건까지 봤을 때, 무게합이 currW라면
	//앞으로 최대가치가 되도록 물건을 담는 경우의 수는 한 가지로 고정임
	//즉 [i][currW]의 currV가 이전의 currV보다 작다면, 더이상 탐색할 필요 없음
	static void dfs(int i, int currV, int currW) {
		
		if(currW > K) {
			return;
		}
		
		if(i == N) {
			if(currV >= maxV) maxV = currV;
			return;
		}
		
		if(currV <= dp[i][currW]) {
			return;
		}
		
		dp[i][currW] = currV;
		
		int w = items[i][0];
		int v = items[i][1];
		
		dfs(i+1, currV, currW);
		
		dfs(i+1, currV+v, currW+w);
	}
	
}
