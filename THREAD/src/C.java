
public class C {
	public void run() {
		long startTime = System.nanoTime();
		for(int i = 1; i <20; i++) {
			try {
				Thread.sleep(500);
			}catch (InterruptedException e) {
				e.printStackTrace();
			}
		}
	}
	long endTime = System.nanoTime();
	long duration = (endTime - startTime) /1_000_000; 
	System.out.println("실행시간: "+ duration + "ms")
}
}
