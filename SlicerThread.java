//Toqa abu amar , 215611385
//Farah Alhwagrh , 215348178

package assig3_3;

public class SlicerThread extends Thread {

	private final SlicerMachine machine;
	private final int saladsToPrepare;

	public SlicerThread(SlicerMachine machine, int saladsToPrepare) {
		this.machine = machine;
		this.saladsToPrepare = saladsToPrepare;
	}

	@Override
	public void run() {
		try {
			while (machine.getNumOfPreparedSalads() < saladsToPrepare) {
				machine.sliceVegetables();
			}
		} catch (InterruptedException e) {
			interrupt();
		}
	}
}