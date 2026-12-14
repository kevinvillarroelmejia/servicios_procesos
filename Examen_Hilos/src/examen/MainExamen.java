package examen;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class MainExamen {

	public static void main(String[] args) {
		
		Comedero comedero=new Comedero();
		
		Dispensador dis1=new Dispensador(comedero, 1);
		Dispensador dis2=new Dispensador(comedero, 2);

		Raton raton1=new Raton("Mickey", comedero,"Gruyere");
		Raton raton2=new Raton("Jerry", comedero,"Fresco");
		
		Raton raton3=new Raton("Pixie", comedero,"");
		Raton raton4=new Raton("Dixie", comedero,"");
		
		Thread prioMickey=new Thread(raton1);
		prioMickey.setPriority(Thread.MAX_PRIORITY);
		
		Thread prioJerry=new Thread(raton2);
		prioJerry.setPriority(Thread.NORM_PRIORITY);

		Thread prioDixie=new Thread(raton3);
		prioDixie.setPriority(Thread.MIN_PRIORITY);
		Thread prioPixie=new Thread(raton4);
		prioDixie.setPriority(Thread.MIN_PRIORITY);
		
		
		ExecutorService executor=Executors.newFixedThreadPool(2); //CAMBIAR A 6 CUANDO TEGAMOS RATONES
		
		executor.submit(dis1);
		executor.submit(dis2);
		
		executor.submit(raton1);
		executor.submit(raton2);
		executor.submit(raton3);
		executor.submit(raton4);

		executor.shutdown();
		
	}

}
