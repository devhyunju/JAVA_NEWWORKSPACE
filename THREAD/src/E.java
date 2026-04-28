
public class E {
	public static void main(String[] args) {
		Thread thread = new Thread(()->{
			System.out.println("작업중...");
		});
		thread.start(); 
		thread.join(); //이 스레드가 끝날때까지 기다림. 
		System.out.println("작업완료");
		
	}
	
}
