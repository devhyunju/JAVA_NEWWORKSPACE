import java.io.Serializable;

public class JavaBean implements Serializable {
	//정보
	private int bean; 
	
	//생성자
	JavaBean(){}
	
		
	//처리 
	public int getbean() {
		return this.bean;//메소드를 통해 bean을 가져가야함.  
	}
	//void = 리턴값이 비어있음. 
	public void setBean(int bean) {
		this.bean = bean; 
	}



}	

