package gold;

import java.util.ArrayList;
import java.util.List;
import java.util.PriorityQueue;
import java.util.Scanner;

public class No1753_최단경로 {
	static int V, E;
	static int start;
	static List<Node>[] graph; //단방향 인접 그래프 [[인접노드1, 인접노드2], ....]
	static int[] shortcut; //i번 노드까지 거리합 최솟값
	static PriorityQueue<int[]> pq; // [정점, 거리(시작~정점)]
	
	
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		
		V = sc.nextInt();
		E = sc.nextInt();
		start = sc.nextInt();
		graph = new ArrayList[V +1]; //1번부터 사용
		shortcut = new int[V + 1];
		pq = new PriorityQueue<int[]>((v1, v2) -> v1[1] - v2[1]);
		
		for(int i=1; i<=V; i++) {
			graph[i] = new ArrayList<Node>();
			shortcut[i] = Integer.MAX_VALUE;
		}
		
		
		shortcut[start] = 0;
		
		
		for(int e=0; e<E; e++) {
			int u = sc.nextInt();
			int v = sc.nextInt();
			int w = sc.nextInt();
			graph[u].add(new Node(v, w));
		}
		
		pq.add(new int[] {start, 0});
		
		while(! pq.isEmpty()) {
			int[] curr = pq.poll();
			int currV = curr[0];
			int currDist = curr[1];
			//System.out.println("꺼냄: " + currV);
			
			if(currDist > shortcut[currV]) continue;
			
			//currV의 인접노드들 최소거리 갱신 시도 
			for(Node adjacent : graph[currV]) {
				int ndist = currDist + adjacent.w;
				
				//해당 경로가 이전 최소거리보다 짧음
				if(ndist < shortcut[adjacent.v]) {
					shortcut[adjacent.v] = ndist;
					//System.out.println("pq추가:" +  adjacent.v + " " + ndist);
					pq.add(new int[] {adjacent.v, ndist});
				}
			}
		}
		
		for(int v=1; v<=V; v++) {
			System.out.println( shortcut[v] == Integer.MAX_VALUE ? "INF" : shortcut[v]);
		}
		
		
	}
	
}


class Node { //인접노드
	int v; //노드 번호
	int w; //간선 길이
	
	Node(int v, int w) {
		this.v = v;
		this.w = w;
	}
}