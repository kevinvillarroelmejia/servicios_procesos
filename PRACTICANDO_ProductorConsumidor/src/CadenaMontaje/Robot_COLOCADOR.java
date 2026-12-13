package CadenaMontaje;

import java.util.Random;

public class Robot_COLOCADOR implements Runnable {
	private static final Random RANDOM = new Random();

	private Cadena_COMUN cadenaComun;

	public Robot_COLOCADOR(Cadena_COMUN cadenaComun) {
		this.cadenaComun = cadenaComun;
	}

	@Override
	public void run() {
		for (int i = 0; i < 20; i++) {
			try {
				int timeColocado = (int) RANDOM.nextLong(0, 251);
				Thread.sleep(timeColocado);
				cadenaComun.producir();
			} catch (Exception e) {
				e.getMessage();
			}
		}
	}
}
