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
		
			int N = Integer.parseInt(br.readLine());
		
			String[][] arr = new String[N][N]; // NxN 배열
			String[][] rotate = new String[N][3]; // 값들 저장할 배열
			
			for(int j=0; j<N; j++) { // 배열 채우기
				StringTokenizer st = new StringTokenizer(br.readLine());
				for(int k=0; k<N; k++) {
					arr[j][k] = st.nextToken();
				}
			}
			
			int angle = 90;
			
//			6 9 4 7 0 5
//			8 9 9 2 6 5
//			6 8 5 4 9 8
//			2 2 7 7 8 4
//			7 5 1 9 7 9
//			8 9 3 9 7 6
			
			for(int j=0; j<3; j++) { // 하나의 열먼저 채우기 1열 2열 3열
				
				for(int k=0; k<N; k++) { // N개 만큼 // 1행 2행 --- N행
					
					rotate[k][j] = "";
					if(angle == 90) { // 앵글이 90도 일때
						for(int h=N-1; h>=0; h--) { // rotate[0][0] = 872686 rotate[1][0] = 952899 ---6개 채우고
							rotate[k][j] += arr[h][k];
						}
					}
					else if(angle == 180) { // rotate[0][1] = 
						for(int h=N-1; h>=0; h--) {
							rotate[k][j] += arr[N-1-k][h]; 
						}
					}
					else if(angle == 270) {
						for(int h=0; h<N; h++) {
							rotate[k][j] += arr[h][N-1-k]; 
						}
					}
				}
				
				angle += 90;
				
			}
			
			
			bw.write("#" + i + "\n");
			
			for(int j=0; j<N; j++) {
				for(int k=0; k<3; k++) {
					bw.write(rotate[j][k] + " ");
				}
				bw.write("\n");
			}
			
			
		
		}
		bw.flush();
		bw.close();
		
		
		
		
	
	}
}