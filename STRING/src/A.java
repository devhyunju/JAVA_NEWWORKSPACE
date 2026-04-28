import java.util.Arrays;

public class A {

	void a() {
	int a = 10; 
	String s = "Hello"; //리터럴 방식, String Pool 저장
	String s2 = "Hello";//s랑 같은 객체 참조, new 하면 새로운 인스턴스 생성 
	String s3 = new String ("Hello");//인스턴스 생성 
	s = s + "World";
	System.out.println(s.length());
	System.out.println(s.charAt(5));
	if ('W'== s.charAt(5)) {//캐릭터 기본 타입이어서 ==으로 값 비교,  레퍼런스 타입만 equals
		}
	System.out.println(s.lastIndexOf('l'));	
	s = s.replace('W', 'S');
	System.out.println(s);
	s = s.replaceAll("l", "z");
	System.out.println(s);
	s = "Hello|World";
	String[] arr = s.split("[|]");
	System.out.println(Arrays.toString(arr));
	s = s.join("|", arr);
	System.out.println(s);
	System.out.println(s.contains("|"));
	System.out.println(s.startsWith("H"));
	System.out.println(s.endsWith("d"));
	System.out.println(s.toUpperCase());
	
	}
	}

