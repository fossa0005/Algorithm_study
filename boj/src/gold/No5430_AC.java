package gold;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Scanner;

//입출력 족같지만 시간 최적화 공부할만한 문제
public class No5430_AC {
	static int T;
	static char[] command;
	static int N;
	static ArrayList<Integer> list;
	static String[] sarr;
	static boolean reversed;
	static boolean isError;
	static int first, last; //처음, 끝 인덱스
	

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		T = sc.nextInt();
		
		for(int t=0; t<T; t++) {
			command  = sc.next().toCharArray();
			N = sc.nextInt();
			list = new ArrayList<>();
			String input = sc.next();
			sarr = input.substring(1, input.length()-1).split(","); //["1","2","3","4"] //인덱스범위 없으면 빈문자열  "" 반환
			for(String s : sarr) {
				if(s.length() != 0 ) { //"" 제외
					list.add(Integer.parseInt(s));
				}
			}
			
			//System.out.println("원본" + list);
			
			isError = false;
			reversed = false;
			first = 0;
			last = list.size()-1;
			outer:
			for(char c : command) {
				switch (c) {
					case 'R': {
						reversed = reversed ? false : true; 
						break;
					}
					case 'D': {
						if(first > last) {
							isError = true;
							break outer;
						} else {
							D();
							break;
						}
					}
				}
				
				//System.out.println(list);
			}
			
			if(isError) {
				System.out.println("error");
			} else {
				if(reversed) {
					System.out.print("[");
					for(int i=last; i>=first; i--) {
						System.out.print(list.get(i));
						if(i>first) System.out.print(",");
					}
					System.out.println("]");
				}
				
				else {
					System.out.print("[");
					for(int i=first; i<=last; i++) {
						System.out.print(list.get(i));
						if(i<last) System.out.print(",");
					}
					System.out.println("]");
				}
			}
			
		}
		
		
		
	}
	
	static void R() {
		
		//스왑
		for(int p1 = 0, p2 = list.size()-1; p1 < p2; p1++, p2--) {
			int n1 = list.get(p1);
			int n2 = list.get(p2);
			
			list.set(p1, n2);
			list.set(p2, n1);
		}
	}
	
	//실제로 원소 지우면 뒤의 원소가 앞으로 당겨지면서 시간 걸림
	//포인터 쓰기
	static void D()	{
		if(reversed) {
			last--;
		} else {
			first++;
		}
	}

}
