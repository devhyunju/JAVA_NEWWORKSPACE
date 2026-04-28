package eq;

public class Tester {

	public static void main(String[] args) {
	Member m = new Member(); 
	String str = m.toString();
	System.out.println(str);
	Student s = new Student(); 
	boolean isSame = m.equals(s);//m.이면 m에다가 오버라이딩 
	System.out.println(isSame);
	
	}

}
