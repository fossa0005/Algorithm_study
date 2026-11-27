package gold;

import java.util.Scanner;

public class No12865_평범한배낭 {
	static int N, K;
	static int[][] items; //[w, v]
	static int maxV;
	
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		
		N = sc.nextInt();
		K = sc.nextInt();
		items = new int[N][2];
		maxV = 0;
		
		for(int n=0; n<N; n++) {
			items[n][0] = sc.nextInt();
			items[n][1] = sc.nextInt();
		}
		
		dfs(0, 0, 0);
		
		System.out.println(maxV);
		
	}
	
	
	
	/**
	static void dfs(int i, int currV, int currW) {
		
		if(currW > K) {
			return;
		}
		
		if(i == N) {
			if(currV >= maxV) maxV = currV;
			return;
		}
		
		int w = items[i][0];
		int v = items[i][1];
		
		dfs(i+1, currV, currW);
		
		dfs(i+1, currV+v, currW+w);
	}
	**/
}
