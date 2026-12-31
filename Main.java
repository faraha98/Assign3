//Toqa abu amar , 215611385
//Farah Alhwagrh , 215348178

package assig3_3;

import java.util.Scanner;

public class Main {

	public static void main(String[] args) {
		System.out.println("Please Type How Many Salads To Prepare:");
		Scanner scan = new Scanner(System.in);
		final int numOfSaladsToPrepare = scan.nextInt();
		System.out.println("Preparing " + numOfSaladsToPrepare + " Salads...");

		SlicerMachine machine = new SlicerMachine();
		Thread slicer = new SlicerThread(machine, numOfSaladsToPrepare);
		Thread[] feeders = { new CucumbersThread(machine), new TomatoesThread(machine), new OnionThread(machine) };

		slicer.start();
		for (Thread t : feeders) {
			t.start();
		}

		try {
			slicer.join();
			for (Thread t : feeders) {
				t.interrupt();
			}
			for (Thread t : feeders) {
				t.join();
			}
		} catch (InterruptedException e) {
			Thread.currentThread().interrupt();
		}

		System.out.println("Done");
		scan.close();
	}
}