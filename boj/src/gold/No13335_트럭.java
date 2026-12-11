package gold;

import java.util.ArrayDeque;
import java.util.Scanner;

public class No13335_트럭 {
	static int N; // 트럭대수
	static int W; //다리길이
	static int L; //최대하중
	static int currW; //현재하중
	static int	sec;
	static ArrayDeque<Integer> weights; //값: 무게 
	static ArrayDeque<int[]> onBridge; // [남은 체류시간, 무게]
	
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		
		N = sc.nextInt();
		W = sc.nextInt();
		L = sc.nextInt();
		
		for(int n=0; n<N; n++) {
			weights.add(sc.nextInt());
		}
		
		currW = 0;
		sec = 0;
		int weight = weights.poll();
		onBridge.add(new int[]{0, W});
		
		while(true) {
			if(onBridge.isEmpty()) break;
			
			int[] headTruck = onBridge.peek();
			
			if(headTruck[0] == 0) {
				onBridge.poll();
			}
			
			if(currW <= L) {
				weight = weights.poll();
				currW += weight;
				onBridge.add(new int[] {2, weight});
			}
			
			for(int[] truck : onBridge) {
				truck[0] = truck[0] -1;
			}
	
			sec++;
		}
			
	}
	
	

}
