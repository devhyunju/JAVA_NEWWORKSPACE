package abc;

public class _for {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int i = 1;
		for ( ; ; ) {
			if (10 >= i) {
				System.out.println(i);
			} else {
				break;
				}
			i++;
		}
		System.out.println(i); // 자바는 변수의 선언 공간이 중요하다. 안에서는 밖에서를 볼 수 잇다.
		/*
		 	조건식이 true일 때 작동한다.
		 for (int i=1; i==10; i++) {
			System.out.println(i);
			
		}
		 */
		
	}

}
