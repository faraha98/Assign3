//Toqa abu amar , 215611385
//Farah Alhwagrh , 215348178
package assig3_3;

public class CucumbersThread extends Thread {

	private final SlicerMachine machine;

	public CucumbersThread(SlicerMachine machine) {
		this.machine = machine;
	}

	@Override
	public void run() {
		try {
			while (!isInterrupted()) {
				machine.addOneCucumber();
			}
		} catch (InterruptedException e) {
			// interrupted while waiting: all salads are ready, so exit
		}
	}
}