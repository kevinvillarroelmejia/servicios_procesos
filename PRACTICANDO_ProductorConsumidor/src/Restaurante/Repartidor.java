package Restaurante;

import java.util.Random;

public class Repartidor implements Runnable{
	private static final Random RANDOM = new Random();

	private Armario armario;
	private int repartosTotal=0;
	
	public Repartidor(Armario armario) {
		this.armario=armario;
	}

	@Override
	public void run() {
		while(armario.quedanRepartos()) {
			try {
				int tiempoRepartir = RANDOM.nextInt(300, 600);
				armario.repartir();
				Thread.sleep(tiempoRepartir);
			} catch (Exception e) {
				e.getStackTrace();
			}
		}
		
//		System.out.println("El hilo X repartio "+repartosTotal);
	}
	

}
