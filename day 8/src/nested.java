import java.util.Scanner;  // ★ 추가

public class nested {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		
		int i; 
		System.out.println("i의 값을 입력하세요.");
		i = sc.nextInt(); 
		int j = 0;
		for ( ; i > 0  ; i-- ) {
			for	( j = i ; j > 0; j-- ) {
				System.out.print("*");
			
		}
		System.out.println();
	}

}
}