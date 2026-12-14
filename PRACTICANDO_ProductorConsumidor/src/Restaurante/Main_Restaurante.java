package Restaurante;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class Main_Restaurante {

	public static void main(String[] args) {
		
		Armario armario=new Armario();
		
		Cocinero cocienroP=new Cocinero(armario, "P");
		Cocinero cocienroH=new Cocinero(armario, "H");

		Repartidor r1=new Repartidor(armario);
		Repartidor r2=new Repartidor(armario);
		Repartidor r3=new Repartidor(armario);
		Repartidor r4=new Repartidor(armario);

		Thread prioridad=new Thread(r1);
		prioridad.setPriority(Thread.MAX_PRIORITY);
		
		ExecutorService executor=Executors.newFixedThreadPool(6);
		
		executor.submit(cocienroP);
		executor.submit(cocienroH);
		executor.submit(r1);
		executor.submit(r2);
		executor.submit(r3);
		executor.submit(r4);
		
		executor.shutdown();

		
		
		
	}
	
	
}
