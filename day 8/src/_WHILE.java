
public class _WHILE {

	public static void main(String[] args) {
		int i = 1;
		while (true) { // while은 조건이 하나밖에 없다는 점, whlie문은 횟수보다 특정조건에 초점이 맞춰져있다.

			if ( 10 < i ) { // 비교문은 변수가 뒤에 읽기가 더 쉬움
				
				break;
			}
			System.out.println(i);
			i++;
		}
	}
}
