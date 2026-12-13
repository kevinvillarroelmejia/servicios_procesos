package CadenaMontaje;

import java.util.Random;

public class Robot_EMPAQUETADOR implements Runnable{
	private static final Random RANDOM = new Random();

	
	private Cadena_COMUN cadenaComun;
	private int especialidad;
	
	public Robot_EMPAQUETADOR(Cadena_COMUN cadenaComun,int especialidad) {
		this.cadenaComun=cadenaComun;
		this.especialidad=especialidad;
	}
	@Override
	public void run() {
		//se ejecuta hasta que quede vacia
		while (true) {
			try {
				cadenaComun.retirar(this.especialidad);
				Thread.sleep(100);
			} catch (Exception e) {
				e.getMessage();
				e.printStackTrace();
			}
		}
	}
	
}
