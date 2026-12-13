package CON_Dinamo;

import java.util.Random;
import java.util.concurrent.Semaphore;

public class Isla_playa {

	private int soldados_SIN_rescatar = 40000; // para ir restando
	private Semaphore semaforo;
	private static final Random RANDOM = new Random();
	
	public Isla_playa(Semaphore semaforo) {
		this.semaforo = semaforo;
	}

	public int rescatar(Object object) {
		int rescatados = 0;
		try {
			Thread.sleep(400);
			semaforo.acquire();
			// si es lancha...
			synchronized (this) {
				if (object instanceof Lancha) {
					rescatados = (int) RANDOM.nextLong(500, 1001); // 500 - 1000 aletorio a rescatar
					if (rescatados >= soldados_SIN_rescatar) { // 500 > 20
						rescatados=soldados_SIN_rescatar;
						soldados_SIN_rescatar = 0;
					} else {
						soldados_SIN_rescatar = soldados_SIN_rescatar - rescatados;
					}
					System.out.println("Han desembarcado en los barco de alta mar " + rescatados + " desde LANCHAS");
				} else if (object instanceof Bote) {
					rescatados = (int) RANDOM.nextLong(1500, 2001);
					if (rescatados >= soldados_SIN_rescatar) { // 500 > 20
						rescatados=soldados_SIN_rescatar;
						soldados_SIN_rescatar = 0;
					} else {
						soldados_SIN_rescatar = soldados_SIN_rescatar - rescatados;
					}
					System.out.println("Han desembarcado en los barco de alta mar " + rescatados + "desde BOTES SALVAVIDAS");
				}
			}
			Thread.sleep(500);
		} catch (InterruptedException e) {
			e.printStackTrace();
		}
		semaforo.release();
		return rescatados;
	}

	public int getSoldados_SIN_rescatar() {
		return soldados_SIN_rescatar;
	}

}
