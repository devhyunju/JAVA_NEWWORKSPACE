import animal.Tiger;

public class BoxTester {

	public static void main(String[] args) {
	
		Box<Apple>box3 = new Box<Apple>(); 
		box3.setT(new Tiger()); 
		
		
		
		
		Box box = new Box(); 
		box.setApple(new Apple());
		
		Apple apple = box.getApple();
		
		Box box2 = new Box(); 
		box2.setObject(new Apple());
		
		Tiger tigrer = (Tiger)box2.getApple();
		
		//Apple apple2 = (Apple) box2.getObject();
		

	}

}
