package gold;

import java.util.ArrayList;
import java.util.Collections;
import java.util.TreeMap;
import java.util.Scanner;

public class No1931_회의실배정 {
	static int N;
	static TreeMap<Integer, ArrayList<Integer>> map; //키 : 끝나는 시간 //값: 시작시간들
	static int left; //제일 마지막 회의가 끝난 시간
	static int cnt;
	
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		
		N = sc.nextInt();
		map = new TreeMap<>();
		cnt = 0;
		left = 0;
		
		for(int n=0; n<N; n++) {
			int start = sc.nextInt();
			int end = sc.nextInt();
			if(! map.containsKey(end)) {
				map.put(end, new ArrayList<Integer>());
				map.get(end).add(start);
			} else {
				map.get(end).add(start);
			}
		}
		
		//끝나는 시간이 제일 빠른 것부터 하나 고름
		//그 다음 빠른 끝나는 시간중, 시작시간 제일 늦은 회의부터 확인
		//마지막회의 종료시간보다 시작시간이 빠르면 추가
		//★ 시작시간= 종료시간인 회의는 막 추가 가능
		for(int endTime : map.keySet()) {
			Collections.sort(map.get(endTime), (n1, n2) -> n2 - n1);
			boolean flag = false; //한 회의라도 추가되는지
			for(int startTime : map.get(endTime)) {
				if(startTime == endTime) {
					cnt++;
					flag = true;
					//System.out.println("회의: " + startTime + " " + endTime);
				} 
				else if(startTime >= left) {
					cnt++;
					flag = true;
					//System.out.println("회의: " + startTime + " " + endTime);
					break;
				}
			}
			if(flag) left = endTime;
		}
		
		
		//System.out.println(map);
		System.out.println(cnt);
	}

}
	
	
