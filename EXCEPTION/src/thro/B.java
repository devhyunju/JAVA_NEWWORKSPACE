package thro;

public class B {
	void b() {
		try {
			new D().d();
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();//캐치하면 반드시 흔적 남기기 
		}
	}
}
