import java.io.*;
import java.util.*;

public class Solution{
	static int N;
	static int B;
	static int[] H;
	static int min;
	public static void main(String[] args) throws IOException {
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
		BufferedWriter bw = new BufferedWriter(new OutputStreamWriter(System.out));
		int T = Integer.parseInt(br.readLine()); // 테스트케이스 개수
		for(int i=1; i<=T; i++) {
			StringTokenizer st = new StringTokenizer(br.readLine());
			N = Integer.parseInt(st.nextToken()); // 사람들 수
			B = Integer.parseInt(st.nextToken()); // 높이가 B인 선반
			H = new int[N];
			min = Integer.MAX_VALUE;
			StringTokenizer stt = new StringTokenizer(br.readLine());
			for(int j=0; j<N; j++) { // 배열 채우기
				H[j] = Integer.parseInt(stt.nextToken());
			}
			// H[j] 배열안에 있는 숫자들로 B보다 크거나 같은 수중에 가장 작은 수를 만들기
			dfs(0, 0);
			int result = min - B;
			bw.write("#" + i + " " + result + "\n");
		}
		bw.flush();
		bw.close();
	}
	static void dfs(int index, int height) { // 지금 인덱스 포함? 안 포함?
		if(min < height) {
			return;
		}
		if(height >= B) { // 높이가 B 이상은 맞아야 하므로 B이상인지 검사.
			if(min > height) { // 높이가 B 이상인데 제일 작다?
				min = height;
			}
			return;
		}
		if(index == N) {
			return;
		}
		// 지금 인덱스를 포함하지 않고 다음 인덱스로 넘어가기
		dfs(index+1,height);
		height += H[index];
		// 지금 인덱스를 포함하고 다음 인덱스로 넘어가기
		dfs(index+1,height);
	}
}
