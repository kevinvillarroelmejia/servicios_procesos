package paquete;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class Main_Restaurante {

	public static void main(String[] args) {

		ArmarioComun armario=new ArmarioComun();
		
		Cocinero cocinero1=new Cocinero("P");
		Cocinero cocinero2=new Cocinero("H");
		
		ExecutorService excutor =Executors.newFixedThreadPool(6);
		excutor.execute(cocinero1);
		excutor.execute(cocinero2);
		
		excutor.shutdown();
		
	}

}
