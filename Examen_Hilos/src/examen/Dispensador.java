package examen;

import java.util.Random;

public class Dispensador implements Runnable{

	private static final Random RANDOM = new Random();
	
	private int numDispesador;
	private Comedero comedero;
	
	public Dispensador(Comedero comedero, int numDispensador) {
		this.numDispesador=numDispensador;
		this.comedero=comedero;
	}
	
	
	@Override
	public void run() {
		while(true) {
			comedero.ponerQueso(numDispesador);
		}
		
	}
	
	

}
