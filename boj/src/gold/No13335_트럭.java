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
	static ArrayDeque<Truck> onBridge; // [남은 거리, 무게]
	
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		
		N = sc.nextInt();
		W = sc.nextInt();
		L = sc.nextInt();
		weights = new ArrayDeque<Integer>();
		onBridge = new ArrayDeque<Truck>();
		
		for(int n=0; n<N; n++) {
			weights.add(sc.nextInt());
		}
		
		currW = 0;
		sec = 0;
		
		
		while(true) {
			
			//하중 되면 새 트럭 올림
			if(! weights.isEmpty()) {
				if(currW + weights.peek() <= L) {
					int weight = weights.poll();
					currW += weight;
					onBridge.add(new Truck(weight, W));
				}
			}
			
			//1초 지남
			for(Truck truck : onBridge) {
				truck.toEnd--; 
				
				//끝까지온 트럭 무게 제외
				if(truck.toEnd == 0) {
					currW -= truck.weight;
				}
				
				//다내려간 트럭 제거
				if(truck.toEnd == -1) {
					onBridge.poll();
				}
			}
			
			sec++;
			/*
			System.out.println(onBridge);
			System.out.println("하중:" + currW);
			System.out.println("-----------");
			*/
			
			if(onBridge.isEmpty()) break;
		}
		
		System.out.println(sec);
			
	}

}



class Truck {
	int weight; //무게
	int toEnd; //남은 거리
	
	public Truck(int weight, int timeLeft) {
		this.weight = weight;
		this.toEnd = timeLeft;
	}

	@Override
	public String toString() {
		return "Truck [weight=" + weight + ", toEnd=" + toEnd + "]";
	}

}
