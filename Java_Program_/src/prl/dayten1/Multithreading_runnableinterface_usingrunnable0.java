package prl.dayten1;

public class Multithreading_runnableinterface_usingrunnable0  implements Runnable {
		Thread thread;
		int high, low;
		String msg;

		public Multithreading_runnableinterface_usingrunnable0 (int low, int high, String msg) {
			this.high = high;
			this.low = low;
			this.msg = msg;
			thread = new Thread(this, "Child Thread");
			thread.start();
		}

		@Override
		public void run() {
			for (int i = low; i <= high; i++) {
				try {
					Thread.sleep(500);
				} catch (InterruptedException e) {
					System.out.println("Error " + e.getMessage());
				}
				System.out.println(msg + i);
			}
		}
	}
	


