package paquete;

import java.util.Random;

public class Repartidor implements Runnable{

	
	private static ArmarioComun armario=new ArmarioComun();
	private String repartidor;
	public Repartidor(String nombreRepartidor, ArmarioComun armario) {
		this.repartidor=nombreRepartidor;
		this.armario=armario;
	}
	
	@Override
	public void run() {
		while(true) {
			armario.repartir();
		}
	}
	

}
