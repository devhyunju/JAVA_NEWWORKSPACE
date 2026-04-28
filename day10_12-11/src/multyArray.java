
public class multyArray {
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int[][] score = {
				{1, 2, 3},
				{4, 5, 6}
		};
		 int sum = 0;

	      for (int i = 0; i < score.length; i++) {
	          for (int j = 0; j < score[i].length; j++) {
	              System.out.printf("score[%d][%d]=%d\n", i, j, score[i][j]);
	          }
	      }ㅉ
		
	}

}
