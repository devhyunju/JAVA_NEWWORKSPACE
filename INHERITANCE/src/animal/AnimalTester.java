package animal;

public class AnimalTester {

	public static void main(String[] args) {
		Lion lion = new Lion();
		Animal animal = lion; //다형성, 형변환 
		//백엔드의 기본적인 형태 
		if (animal instanceof Lion) {
			lion = (Lion)animal; 
			lion.sleep();
		}
		if (animal instanceof Tiger) {
			Tiger tiger = (Tiger)animal;
			tiger.sleep();
		}
		
	}

}
