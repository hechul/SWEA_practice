import java.io.*;
import java.util.*;

public class Solution{
	static int N;
	static int M;
	static int[][] arr;
	static int rmax;
	public static void main(String[] args) throws IOException {
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
		BufferedWriter bw = new BufferedWriter(new OutputStreamWriter(System.out));

		int T = Integer.parseInt(br.readLine()); // 테스트 케이스 개수
		
		for(int i=1; i<=T; i++) {
			StringTokenizer st = new StringTokenizer(br.readLine());
			
			N = Integer.parseInt(st.nextToken()); // NxN 배열 생성
			M = Integer.parseInt(st.nextToken()); // 중심부터 M칸 스프레이
			
			rmax = 0;
			arr = new int[N][N];
			
			for(int j=0; j<N; j++) {
				StringTokenizer stt = new StringTokenizer(br.readLine());
				for(int k=0; k<N; k++) {
					arr[j][k] = Integer.parseInt(stt.nextToken());
				}
			}
			
			for(int j=0; j<N; j++) {
				for(int k=0; k<N; k++) {
					rotate(j,k); // 0,0 0,1 0,2 0,3 0,4
				}
			}
			
			bw.write("#" + i + " " + rmax + "\n");
			
			// + or x 형태로 스프레이를 뿌렸을 때 한 번에 잡을 수 있는 최대 파리수 구하기
		
			// 대안 1 : 각 좌표를 시작점으로 하여 NxN 개의 배열을 모두 탐색 -> 시간 복잡도 올라갈 것으로 예상
			
			
			
		}
		
		bw.flush();
		bw.close();
		
		

	}
	static void rotate(int y,int x) {
		// 위로 M-1칸
		int max = 0;
		int sum = 0;
		// 상하좌우 4방향
		int[] n1y = {0,0,-1,1};
		int[] n1x = {-1,1,0,0};
		
		sum = arr[y][x]; // 현재 중심 좌표를 sum에 더하기
		
		
		for(int i=0; i<4; i++) { // 4개의 방향으로 반복
			int ty = n1y[i]; // 가중치 y 0,0,-1,1
			int tx = n1x[i]; // 가중치 x -1,1,0,0
			int ky = y; // 초기값 y
			int kx = x; // 초기값 x 
			
			for(int j=0; j<M-1; j++) { // M-1번 반복 0,1
				ky += ty; // ky에 초기값 + 가중치 저장
				kx += tx; // kx에 초기값 + 가중치 저장
				if(ky < N && ky >= 0 && kx < N && kx >= 0) {
					sum += arr[ky][kx]; 
				}
			}
		}
		max = sum;
		sum = 0;
		
		sum = arr[y][x]; // 현재 중심 좌표를 sum에 더하기
		// 대각선 4방향
		int[] n2y = {1,-1,1,-1};
		int[] n2x = {-1,1,1,-1};
		
		for(int i=0; i<4; i++) { // 4개의 방향으로 반복
			int ty = n2y[i]; // 가중치 y 1,-1,1,-1
			int tx = n2x[i]; // 가중치 x -1,1,1,-1
			int ky = y; // 초기값 y
			int kx = x; // 초기값 x 
			
			for(int j=0; j<M-1; j++) { // M-1번 반복 0,1
				ky += ty; // ky에 초기값 + 가중치 저장
				kx += tx; // kx에 초기값 + 가중치 저장
				if(ky < N && ky >= 0 && kx < N && kx >= 0) {
					sum += arr[ky][kx]; 
				}
			}
		}
		
		if(max < sum) {
			max = sum;
		}
		
		
		if(rmax < max) {
			rmax = max;
		}
		
		
		
	}
}