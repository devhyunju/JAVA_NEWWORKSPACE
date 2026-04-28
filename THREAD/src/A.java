
public class A extends Thread {

	@Override
	public void run() {
		for( int i = 1 ; i < 1000000; i++) {
			try{
				Thread.sleep(500);
			} catch (InterruptedException e) {
				// TODO: handle exception
				e.printStackTrace();
			}
			//쓰레드가 해야 할 일 
			System.out.println(this + "=>" + i);
			}
	}
}
