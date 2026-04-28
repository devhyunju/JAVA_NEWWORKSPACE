package advanced;

import java.io.Serializable;

/** 
 * Encapsulation, Access Modifier, package, import, Java Bean
 */

//JAVA BEAN
public class B implements Serializable {
	private int b; 
	
	public B() {} //기본 생성자 제공 


	public void setB(int b) { // 정보 저장 
		this.b = b;
	}
	
	public int getB() {
		return this.b;
	}
	
}
