
public class A {
	void a() {
		//문자를 숫자로 변환 
		String s = "10";
		Integer a2 = Integer.valueOf(s);//Wrapper클래스 사용
		System.out.println(a2);
		int a = a2; 
		
		//숫자를 문자로 변환 
		s = String.valueOf(a);//Wrapper클래스 사용
		
		
		}
		
	static void a2() {
		Integer a = 100;
		Integer b = 200; 
		int result = a.compareTo(b);
		System.out.println(result);
		
	}
}
