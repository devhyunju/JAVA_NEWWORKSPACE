package fruit;

public class Fruit {
	
	//정보
	protected final String color; //레퍼타입 기본 값은 null

	protected Fruit(String color){
		this.color = color;
		
	}
	
	//처리 
	protected Nutrition getNutrients() {//메소드 헤더
		return new Nutrition();//메소드 바디 
		
	}
}
