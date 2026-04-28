
public class Starbucks {
	//커피 배열 만들기
	private Coffee[] coffees;
	

	//makeCoffee 메소드 사이즈 받으면 for문 돌려서 커피 클래스 가져오고 새로운 커피 만들고
	//아이스아메리카노, 3500원 커피 만들기 
	//배열에 넣기 
	private void makeCoffee(int size) {
		coffees = new Coffee[size];
		for(int i = 0 ; i < size; i++) {
			Coffee coffee = new Coffee();
			coffee.setName("아이스아메리카노"+i);
			coffee.setPrice(3500);
			coffees[i] = coffee; 
			
		}
	}
	public Coffee[] getCoffees(int size) {
	if (null == coffees) {
		makeCoffee(size);
		
	}
	return this.coffees;
	}
}