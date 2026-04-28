
public class A {
	void a2() throws ArithmeticException{
		int a = 10 / 0 ; 
	}
	
	void a() {
		//일반 코딩 
		try {
			//예외 대처 코딩 	
			int a = 10/0; 
		}	catch (ArithmeticException | NullPointerException e){
				e.printStackTrace();
				System.out.println("산술 예외 상황 발생");
				throw new ArithmeticException()
		}	catch(Exception e) {
			System.out.println("예외 상황 발생");
		}	finally {
			//마지막으로 반드시 실행해야 할 코드 - close()
		}
	}
}
