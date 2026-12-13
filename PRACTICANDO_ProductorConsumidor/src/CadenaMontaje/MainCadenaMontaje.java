package CadenaMontaje;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;

public class MainCadenaMontaje {

	public static void main(String[] args) {
		// 3 empaquetadores - por tipo
		//1 colocador
		Cadena_COMUN cadenaComun=new Cadena_COMUN();
		
		Robot_COLOCADOR colocador=new Robot_COLOCADOR(cadenaComun);
		
		Robot_EMPAQUETADOR empaquetador1=new Robot_EMPAQUETADOR(cadenaComun, 1);
		Robot_EMPAQUETADOR empaquetador2=new Robot_EMPAQUETADOR(cadenaComun, 2);
		Robot_EMPAQUETADOR empaquetador3=new Robot_EMPAQUETADOR(cadenaComun, 3);

		ExecutorService excutor =Executors.newFixedThreadPool(4);
	
		excutor.submit(colocador);
		excutor.submit(empaquetador1);
		excutor.submit(empaquetador2);
		excutor.submit(empaquetador3);
		
		excutor.shutdown();
		

		try {
			excutor.awaitTermination(1, TimeUnit.HOURS);
		} catch (InterruptedException e) {
			e.printStackTrace();
		}
		cadenaComun.mostrarCinta();	}
}
