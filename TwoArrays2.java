import java.io.*;
import java.util.*;

public class Solution{
	public static void main(String[] args) throws IOException {
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
		BufferedWriter bw = new BufferedWriter(new OutputStreamWriter(System.out));

		int T = Integer.parseInt(br.readLine());
		
		for(int i=1; i<=T; i++) {
			StringTokenizer st = new StringTokenizer(br.readLine());
			int N = Integer.parseInt(st.nextToken());
			int M = Integer.parseInt(st.nextToken());
			
			int[] A = new int[N];
			int[] B = new int[M];
			
			StringTokenizer stt = new StringTokenizer(br.readLine());
			for(int j=0; j<N; j++) {
				A[j] = Integer.parseInt(stt.nextToken());
			}
			
			StringTokenizer sttt = new StringTokenizer(br.readLine());
			for(int j=0; j<M; j++) {
				B[j] = Integer.parseInt(sttt.nextToken());
			}
			
			
			// 1 5 3
			// 3 6 -7 5 4
			
			// 5-3+1 = 3
			// 7-2+1 = 6
			
			// 0-0, 1-1, 2-2
			// 0-1, 1-2, 2-3
			// 0-2, 1-3, 2-4 
			
			// N이 더 클수도 있고 M이 더 클수도 있음
			
			int max = 0;
			
			if(N <= M) { // B 배열이 더 큰 경우  or 같은경우
				for(int j=0; j<M-N+1; j++) {
					int sum = 0;
					for(int k=0; k<N; k++) {
						sum += A[k] * B[k+j];
					}
					if(max < sum) {
						max = sum;
					}
				}
			}
			else { // A 배열이 더 큰 경우
				for(int j=0; j<N-M+1; j++) {
					int sum = 0;
					for(int k=0; k<M; k++) {
						sum += A[k+j] * B[k];
					}
					if(max < sum) {
						max = sum;
					}
				}
			}
			
			
			bw.write("#" + i + " " + max + "\n");
			
			

			
		}
		bw.flush();
		bw.close();
		
		
	}
}