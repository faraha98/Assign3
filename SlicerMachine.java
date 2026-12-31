//Toqa abu amar , 215611385
//Farah Alhwagrh , 215348178

package assig3_3;

public class SlicerMachine {

	int numOfCucumbers = 0;
	int numOfTomatoes = 0;
	int numOfOnions = 0;
	int numOfPreparedSalads = 0;

	final int cucumbersNeededForOneSalad = 5;
	final int tomatoesNeededForOneSalad = 3;
	final int onionsNeededForOneSalad = 1;

	// add one cucumber into the slicer chamber
	synchronized void addOneCucumber() throws InterruptedException {
		while (numOfCucumbers >= cucumbersNeededForOneSalad) {
			wait();
		}
		System.out.println("adding one cucumber to the machine");
		numOfCucumbers++;
		notifyAll();
	}

	// add one onion into the slicer chamber
	synchronized void addOneOnion() throws InterruptedException {
		while (numOfOnions >= onionsNeededForOneSalad) {
			wait();
		}
		System.out.println("adding one onion to the machine");
		numOfOnions++;
		notifyAll();
	}

	// add one tomato into the slicer chamber
	synchronized void addOneTomato() throws InterruptedException {
		while (numOfTomatoes >= tomatoesNeededForOneSalad) {
			wait();
		}
		System.out.println("adding one tomato to the machine");
		numOfTomatoes++;
		notifyAll();
	}

	// if there are enough vegetables in the slicer
	// chamber, make another salad
	synchronized void sliceVegetables() throws InterruptedException {
		while (numOfOnions < onionsNeededForOneSalad || numOfCucumbers < cucumbersNeededForOneSalad
				|| numOfTomatoes < tomatoesNeededForOneSalad) {
			wait();
		}
		makeNewSalad();
		notifyAll();
	}

	private void makeNewSalad() {
		System.out.println("== preparing one more salad ==");
		numOfPreparedSalads++;
		// update stock
		numOfTomatoes = numOfTomatoes - tomatoesNeededForOneSalad;
		numOfCucumbers = numOfCucumbers - cucumbersNeededForOneSalad;
		numOfOnions = numOfOnions - onionsNeededForOneSalad;
	}

	synchronized int getNumOfPreparedSalads() {
		return numOfPreparedSalads;
	}
}