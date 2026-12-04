package paquete;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class Main_Restaurante {

	public static void main(String[] args) {

		ArmarioComun armario=new ArmarioComun();
		
		Cocinero cocinero1=new Cocinero("P",armario);
		Cocinero cocinero2=new Cocinero("H",armario);
		
		Repartidor repartidor=new Repartidor("Maria",armario);
		Repartidor repartidor2=new Repartidor("Juan",armario);
		Repartidor repartidor3=new Repartidor("Ana",armario);
		Repartidor repartidor4=new Repartidor("Kevin",armario);
		
		ExecutorService excutor =Executors.newFixedThreadPool(6);
		excutor.execute(cocinero1);
		excutor.execute(cocinero2);
		
		excutor.execute(repartidor);
		excutor.execute(repartidor2);
		excutor.execute(repartidor3);
		excutor.execute(repartidor4);
		
		excutor.shutdown();
	}
}
