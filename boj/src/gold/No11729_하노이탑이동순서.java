package gold;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Scanner;

public class No11729_하노이탑이동순서 {
	static ArrayDeque<int[]> queue = new ArrayDeque<int[]>();
	static int cnt;
	static StringBuilder sb = new StringBuilder();
	
	//4층까지 c로 옮김 = 3층까지 b로 옮김 + 4번원판 c옮김 + 3층까지 c로 옮김
	//f층을 a->c 이동 
	//= f-1층까지 a->b 이동 + f번원판 a->c 이동 + f-1층까지 b->c로 이동 
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		
		int N = sc.nextInt();
		
		cnt = 0;
		
		hanoi(N, 1, 3);
		
		System.out.println(cnt);
		System.out.println(sb);
		
	}
	
	
	static void hanoi(int f, int a, int b) { //f층까지 a->b번째 장대로 옮김
		
		
		int c;
		
		if(1 != a && 1 != b) {
			c = 1;
		} else if (2 != a && 2 != b) {
			c = 2;
		} else {
			c = 3;
		}

		if(f == 1) {
			cnt++;
			sb.append(a + " " + b + "\n");
		}
		
		else {
			hanoi(f-1, a, c);
			cnt++;
			sb.append(a + " " + b + "\n");
			hanoi(f-1, c, b);
		}

	}

}
