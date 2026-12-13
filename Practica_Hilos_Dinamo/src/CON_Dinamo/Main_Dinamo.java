package CON_Dinamo;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Semaphore;

public class Main_Dinamo {

	public static void main(String[] args) {

		Semaphore semaforo=new Semaphore(7); //pasan de 7 en 7
		Isla_playa isla=new Isla_playa(semaforo);
		Reloj_Naufrago reloj=new Reloj_Naufrago(isla);
		
		Lancha l1=new Lancha(isla,reloj);
		Lancha l2=new Lancha(isla,reloj);
		Lancha l3=new Lancha(isla,reloj);
		Lancha l4=new Lancha(isla,reloj);
		Lancha l5=new Lancha(isla,reloj);
		
		Bote b1=new Bote(isla,reloj);
		Bote b2=new Bote(isla,reloj);
		Bote b3=new Bote(isla,reloj);
		Bote b4=new Bote(isla,reloj);
		Bote b5=new Bote(isla,reloj);
		
		Thread lanchaPrioridad1=new Thread(l1);
		Thread lanchaPrioridad2=new Thread(l2);
		Thread lanchaPrioridad3=new Thread(l3);
		Thread lanchaPrioridad4=new Thread(l4);
		Thread lanchaPrioridad5=new Thread(l5);
		
		Thread relojPrioridad=new Thread(reloj);
		
		relojPrioridad.setPriority(Thread.MAX_PRIORITY);

		lanchaPrioridad1.setPriority(Thread.MAX_PRIORITY);
		lanchaPrioridad2.setPriority(Thread.MAX_PRIORITY);
		lanchaPrioridad3.setPriority(Thread.MAX_PRIORITY);
		lanchaPrioridad4.setPriority(Thread.MAX_PRIORITY);
		lanchaPrioridad5.setPriority(Thread.MAX_PRIORITY);
		
		try {
			ExecutorService executor=Executors.newFixedThreadPool(11); //se añaden todos los hilos que se van a ejecutar
			executor.submit(reloj);
			
			executor.submit(b1);
			executor.submit(b2);
			executor.submit(b3);
			executor.submit(b4);
			executor.submit(b5);
			
			executor.submit(l1);
			executor.submit(l2);
			executor.submit(l3);
			executor.submit(l4);
			executor.submit(l5);
			
			executor.shutdown();

		} catch (Exception e) {
			e.getMessage();
		}

	}
}
