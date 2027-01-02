import java.io.*;
import java.util.*;


public class Solution{
	static boolean[][][] visited;
	static int N;
	static int[][] sea;
	static int fiy;
	static int fix;
	public static void main(String[] args) throws IOException {
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
		BufferedWriter bw = new BufferedWriter(new OutputStreamWriter(System.out));
		
		int T = Integer.parseInt(br.readLine());
		
		for(int i=1; i<=T; i++) {
			N = Integer.parseInt(br.readLine());
			
			sea = new int[N][N];
			visited = new boolean[N][N][3];
			
			for(int j=0; j<N; j++) {
				StringTokenizer st = new StringTokenizer(br.readLine());
				for(int k=0; k<N; k++) {
					sea[j][k] = Integer.parseInt(st.nextToken());
				}				
			}
			
			StringTokenizer stt = new StringTokenizer(br.readLine());
			int sty = Integer.parseInt(stt.nextToken());
			int stx = Integer.parseInt(stt.nextToken());
			
			StringTokenizer sttt = new StringTokenizer(br.readLine());
			fiy = Integer.parseInt(sttt.nextToken());
			fix = Integer.parseInt(sttt.nextToken());
			
			visited[sty][stx][0] = true;
			int time = bfs(sty,stx);
			
			bw.write("#" + i + " " + time + "\n");
			
		}
		bw.flush();
		bw.close();
		
		
	}
	static int bfs(int y, int x) {
		int[] dy = {-1,1,0,0,0};
		int[] dx = {0,0,1,-1,0};
		
		Queue<int []> q = new ArrayDeque<>(); // 큐 생성
		
		
		q.offer(new int[] {y,x,0}); // 큐에 시작 좌표 넣기
		
		while(!q.isEmpty()) {
			
			
			int[] current = q.poll(); // 큐의 가장 앞 좌표 가져오기
			int cy = current[0]; 
			int cx = current[1];
			int time = current[2];
						
			
			if(cy == fiy && cx == fix) {
			    return time;
			}
			
			for(int i=0; i<5; i++) {
				int ny = cy+dy[i];
				int nx = cx+dx[i];
				
				if(cy+dy[i] >= N || cy+dy[i] < 0 || cx+dx[i] >= N || cx+dx[i] < 0) continue; // 좌표 범위 벗어나면 다음으로
				if(visited[cy+dy[i]][cx+dx[i]][(time+1)%3] == true) { // 현재 이동하려는 좌표가 이동가능한 곳이 아니면 
					continue;
				}
				if(sea[ny][nx] == 1) continue; // 장애물이면 다음으로 넘어가기 
				if(i != 4 && sea[ny][nx] == 2 && time % 3 != 2) continue; // 대기 상태가 아닐때 이동하려는 곳이 소용돌이라면 + 소용돌이가 사라질 시간이 아니라면 넘어가기
				
				visited[cy+dy[i]][cx+dx[i]][(time+1)%3] = true; // 방문처리
				q.offer(new int[] {cy+dy[i],cx+dx[i],time+1});
				
			}
			
			
			
		}
		

		return -1;
		
	}
	
	
}