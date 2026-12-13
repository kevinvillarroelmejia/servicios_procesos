package CadenaMontaje;

import java.util.Random;

public class Cadena_COMUN {
	private static final Random RANDOM = new Random();

	private static int[] listaComun = { 0, 0, 0 }; // de primeras vacio
	private boolean estadoCadena = false;
	private int puestosTotal=0;
	
	public synchronized void producir() {
		int numColocado = 0;
		int posicion = 0;
		while (estadoCadena) {// si se cumple el hilo se duerme
			try {
				wait(); // se queda esperando AQUI, hasta que lo despierten
			} catch (Exception e) {
				e.getMessage();
				e.printStackTrace();
			}
		}
		for (int i = 0; i < listaComun.length; i++) {
			if (listaComun[i] == 0) {
				numColocado = (int) RANDOM.nextLong(1, 4); // 1,2 o 3
				listaComun[i] = numColocado;
				puestosTotal++;
				posicion = i+1;
				break;
			}
		}
		estadoCadena=!hay(0);
		System.out.println("Produciendo tipo " + numColocado);
		System.out.println("Cocolo un producto " + numColocado + " en la posicion " + posicion);
		for (int i = 0; i < listaComun.length; i++) {
			System.out.print(listaComun[i]+",");
		}
		System.out.println();
		notifyAll();
	}

	public synchronized void retirar(int especialidad) {
		while (estadoCadena=!hay(0)) {
			try {
				wait();
			} catch (Exception e) {
				e.getMessage();
				e.printStackTrace();
			}
		}
		for (int i = 0; i < listaComun.length; i++) {
			if (listaComun[i] == especialidad) {
				listaComun[i] = 0;// quitamos nuestra especialidad y lo ponemos a 0
				estadoCadena = false;
				break;
			}
		}
		System.out.println("Recogiendo tipo "+especialidad);
		notifyAll(); // DESPETAR TODOS LOS DORMIDOS
	}

	public void mostrarCinta() {
		System.out.println("***********************************************************");
		System.out.print("Quedan en la cinta");
		for (int i = 0; i < listaComun.length; i++) {
			System.out.print(listaComun[i]+",");
		}
		System.out.println("Puestos en total: "+puestosTotal);
	}
	
	public boolean comprobacionLista() {
		boolean vacio=false;
		int contadorCero=0;
		for(int i = 0; i < listaComun.length; i++) {
			if(listaComun[i]==0) {
				contadorCero++;
			}
		}
		if(contadorCero==3) {
			vacio=true;
		}
		return vacio;
	}
	// Dice si hay algun elemento de ese tipo (0 = hueco)
	private boolean hay(int tipo) {
		for (int i = 0; i < listaComun.length; i++) {
			if (listaComun[i] == tipo) {
				return true;
			}
		}
		return false;
	}
}
