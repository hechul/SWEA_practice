import java.io.*;
import java.util.*;

public class Solution{
	static int N;
	static char[][] popping;
	static int click;
	static boolean[][] visit;
	static boolean switchh;
	public static void main(String[] args) throws IOException {
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
		BufferedWriter bw = new BufferedWriter(new OutputStreamWriter(System.out));

		int T = Integer.parseInt(br.readLine());
		
		for(int i=1; i<=T; i++) {
			N = Integer.parseInt(br.readLine());
			
			popping = new char[N][N];
			click = 0;
			visit = new boolean[N][N];
			
			for(int j=0; j<N; j++) { // 배열 채우기 
				String s = br.readLine();
				for(int k=0; k<N; k++) {
					popping[j][k] = s.charAt(k);
				}
			}
			
			// 어느 좌표로 시작하느냐에 따라 클릭 수가 달라짐.
			// 다만 최소 클릭수를 구할 때 값이 0인곳은 그냥 오픈하고 시작하는 것이 좋아보임.
			
			
//			0.*.0
//			..*..
//			.*..*
//			.*...
//			.*.00	
			// 위와같은 경우에는 오른쪽 아래를 볼때 가장 효율적으로 오픈하는 수가 정해져있음
			
			for(int j=0; j<N; j++) {
				for(int k=0; k<N; k++) {
					if(popping[j][k] == '.' && visit[j][k] == false) {
						switchh = false; // 처음 클릭할때 false 로 
						open0(j,k);
					}
				}
			}
			
			
			
			for(int j=0; j<N; j++) {
				for(int k=0; k<N; k++) {
					if(popping[j][k] == '.' && visit[j][k] == false) { // 0인곳을 다 보았으므로 나머지 .들의 수만 세면 끝
						click++;
					}
				}
			}
			
			bw.write("#" + i + " " + click + "\n");
			
			
			
		}
		bw.flush();
		bw.close();
			
		
	}
	static void open0(int y,int x)	{ // .인 곳중에서 0인 곳이라면 그냥 오픈 해도 된다.
		
		boolean TF = false;
		int[] dy = {-1,1,0,0,-1,-1,1,1};
		int[] dx = {0,0,-1,1,1,-1,1,-1};
		
		// 지금 좌표의 숫자가 0인지 아닌지 판별먼저 하기
		for(int i=0; i<8; i++) { // 8방향 모두 탐색
			if(y+dy[i]>=0 && y+dy[i]<N && x+dx[i] >=0 && x+dx[i] < N) { //
				if(popping[y+dy[i]][x+dx[i]] == '*') { // 지뢰를 찾는다. 지뢰가 하나라도 발견되면
					TF = true; // TF는 true로 바뀌고 break
					break;
				}
			}
		}
		
		if(TF == false) { // 8방향에 지뢰가 하나도 없다면 0이라는 뜻이다.
			if(switchh == false) { // 재귀 호출때 click 수가 늘어나는 것을 방지하기 위한 switchh
				click++; // 일단 0인부분 클릭
				switchh = true;
			}
			visit[y][x] = true; // 방문처리해서 접근 불가능하게 바꿈
			event(y,x); // 0 주변의 8좌표들의 숫자들 모두 공개
		}
		
	}
	static void event(int y, int x) {
		int[] dy = {-1,1,0,0,-1,-1,1,1};
		int[] dx = {0,0,-1,1,1,-1,1,-1};
		
		for(int i=0; i<8; i++) { // 8방향 모두 탐색
			if(y+dy[i]>=0 && y+dy[i]<N && x+dx[i] >=0 && x+dx[i] < N) { // 범위 안에서
				if(visit[y+dy[i]][x+dx[i]]) continue;
				visit[y+dy[i]][x+dx[i]] = true; // 8방향 숫자들은 숫자가 오픈된 것으로 처리
				// 8 방향을 탐색할 때 탐색한 그 위치가 0인지 아닌지 까지 봐야함
				open0(y+dy[i],x+dx[i]); // 지금 8방향들의 좌표가 0인지 아닌지 판별 후 재귀호출
				
			}
		}
	}

}