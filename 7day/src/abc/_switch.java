package abc;

public class _switch {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		/*
		switch (조건식) {
		case 값1 :
			수행문장
			break;
		case 값2 :
			수행문장 
			break;
		*/
		// 범위보다는 명확한 데이터를 처리할 때 필요하다.
		int score = 80;
		switch (score) {
		case 90:
			System.out.println("A");
//			break;
		case 80:
			System.out.println("B");
			break;
		default:
			System.out.println("D");
			break;
		
		}
	}

}
