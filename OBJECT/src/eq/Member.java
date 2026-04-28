package eq;

public class Member {
	int jumin = 123456789;
	String id = "user2";
	
	@Override
	public boolean equals(Object obj) {
		return this.jumin == ((Student)obj).jumin; 
		//object 스튜던트로 만든다음에 .찍고 주민
	
	}
	
	public String toString() {
		return id + "@" + jumin;
		
	}
}
