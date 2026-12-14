package examen;

import java.util.Random;

public class Comedero {
	
	private static final Random RANDOM = new Random();

	
	private static String[] listaComedero= {"Vacio","Vacio","Vacio"};
	private  boolean hayHueco=true;
	
	
	
	public synchronized void ponerQueso(int numDispensador) {
		while(!hayHueco) {
			try {
				wait();
			} catch (Exception e) {
				e.getMessage();
				e.getStackTrace();

			}
		}
		int numQueso = RANDOM.nextInt(0, 2);
		for(int i = 0; i < listaComedero.length; i++) {
			if(listaComedero[i].equalsIgnoreCase("Vacio")) {
				if(numQueso==0) {
					System.out.println("Se ha puesto un bola de queso Gruyere en la posicion "+i+" por el dispensador "+numDispensador);
					listaComedero[i]="Gruyere";
					try {
						int tiempoPonerQueso = RANDOM.nextInt(100, 301);
						Thread.sleep(tiempoPonerQueso);

					} catch (Exception e) {
						e.getMessage();
						e.getStackTrace();
					}
					mostrarLista();
					break;
				}else if(numQueso==1) {
					System.out.println("Se ha puesto un bola de queso Fresco en la posicion "+i+" por el dispensador "+numDispensador);
					listaComedero[i]="Fresco";
					try {
						int tiempoPonerQueso = RANDOM.nextInt(100, 301);
						Thread.sleep(tiempoPonerQueso);

					} catch (Exception e) {
						e.getMessage();
						e.getStackTrace();

					}
					mostrarLista();
					break;
				}
			}
		}
		hayHueco=hayEspacio();
		notifyAll();
	}
	public synchronized void comerQueso(String nombreRaton,String quesoFavorito) {
		System.out.println("estoy aqui");
		while (!hayQuesos()) {
			try {
				wait();
			} catch (Exception e) {
				e.getStackTrace();
			}
		}
		for(int i = 0; i < listaComedero.length; i++) {
			if(quesoFavorito.equalsIgnoreCase("")) { //no tiene queso favorito
				if(listaComedero[i].equalsIgnoreCase("Gruyere") || listaComedero[i].equalsIgnoreCase("Fresco")) { //entonces si hay queso se lo come
					System.out.println("El raton "+nombreRaton+" ha codigo una bola de queso "+listaComedero[i]+" de la posicion "+i);
					listaComedero[i]="Vacio"; //se lo come
					tiempoComerQueso();//TIEMPO QUE TARDA EN COMER QUESO
					break;
				}
			}else if(quesoFavorito.equalsIgnoreCase("Gruyere")) { //si es Gruyere es Mickey
				if(listaComedero[i].equalsIgnoreCase("Gruyere")) {
					System.out.println("El raton "+nombreRaton+" ha codigo una bola de queso "+listaComedero[i]+" de la posicion "+i);
					listaComedero[i]="Vacio";
					tiempoComerQueso();
					break;
				}
			}else if(quesoFavorito.equalsIgnoreCase("Fresco")) { //si es Fresco es Dixie
				if(listaComedero[i].equalsIgnoreCase("Fresco")) {
					listaComedero[i]="Vacio";
					tiempoComerQueso();
					break;
				}
			}
		}
		hayHueco=true;
		notifyAll();
	}

	
	// ======otras funciones=========
	public boolean hayEspacio() {
		int contador = 0;
		for (int i = 0; i < listaComedero.length; i++) {
			if (listaComedero[i].equalsIgnoreCase("Gruyere") || listaComedero[i].equalsIgnoreCase("Fresco")) {
				contador++;
			}
		}
		if (contador == 3) {
			return false;
		}
		return true;
	}
	
	public boolean hayQuesos() {
		boolean hayComida = false;
		for (int i = 0; i < listaComedero.length; i++) {
			if (listaComedero[i].equalsIgnoreCase("Gruyere") || listaComedero[i].equalsIgnoreCase("Fresco")) {
				hayComida = true;
			}
		}
		return hayComida;
	}
	
	private void tiempoComerQueso() {
		try {
			int tiempoComerQueso = RANDOM.nextInt(300, 501);
			Thread.sleep(tiempoComerQueso);
		} catch (Exception e) {
			e.getMessage();
			e.getStackTrace();
		}
	}
	
	
	
	public void mostrarLista() {
		for (int i = 0; i < listaComedero.length; i++) {
			System.out.print(listaComedero[i]+" ");
		}
		System.out.print("\n");
	}
	
	
	
	
	

}
