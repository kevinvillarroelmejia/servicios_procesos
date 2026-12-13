package CON_Dinamo;

import java.util.concurrent.Semaphore;

public class Reloj_Naufrago extends Thread {

	private static int indiceTiempo;
	private Semaphore semoforo;
	private Isla_playa isla_playa=new Isla_playa(semoforo);

	public Reloj_Naufrago(Isla_playa isla) {
		this.isla_playa=isla;
	}

	@Override
	public void run() {
		try {
			for (int i = 0; i < 144; i++) {
				if(isla_playa.getSoldados_SIN_rescatar()!=0) {
					Thread.sleep(1000);
					indiceTiempo++;
				}else {
					indiceTiempo=144000;
					break;
				}
				
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	public int getIndiceTiempo() {
		return indiceTiempo;
	}
}
