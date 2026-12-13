package Restaurante;

public class Armario {

	private String[] armario = { "X", "X", "X", "X", "X" };
	private boolean hayHueco = true;
	private int repartidas = 0;                     // arriba, con los atributos

	
	public synchronized void cocinar(String especialidad) {
		while (!hayHueco) {
			try {
				wait();
			} catch (Exception e) {
				e.getStackTrace();
			}
		}
		for (int i = 0; i < armario.length; i++) {
			if (armario[i].equalsIgnoreCase("X")) {
				armario[i] = especialidad;
				break;
			}
		}
		hayHueco = hayEspacio(); // arreglar
		notifyAll();
	}

	public synchronized String repartir() {
		String seRepartio="";
		while (!hayComida() && quedanRepartos()) {
			try {
				wait();
			} catch (Exception e) {
				e.getStackTrace();
			}
		}
		boolean repartio=false;
		for (int i = 0; i < armario.length; i++) {
			if (armario[i].equalsIgnoreCase("H")) {
				System.out.println("El repartidor ha repartido una HAMBURGUESAS");
				mostrarLista();
				armario[i] = "X";
				repartio=true;
				System.out.println();
				seRepartio="H";
				break;
			}
		}
	
		if (!repartio) { //DANDO PRIORIDAD A LAS HAMBURGUESAS
			for (int i = 0; i < armario.length; i++) {
				if (armario[i].equalsIgnoreCase("P")) {
					System.out.println("El repartidor ha repartido una PIZZA ");
					mostrarLista();
					armario[i] = "X";
					System.out.println();
					seRepartio="P";
					break;
				}
			}
		}

		hayHueco = true;
		notifyAll();
		return seRepartio;
	}

	
	///===========OTRAS FUNCIONES===========
	public boolean hayComida() {
		boolean hayComida = false;
		for (int i = 0; i < armario.length; i++) {
			if (armario[i].equals("P") || armario[i].equals("H")) {
				hayComida = true;
			}
		}
		return hayComida;
	}

	public boolean hayEspacio() {
		int contador = 0;
		for (int i = 0; i < armario.length; i++) {
			if (armario[i].equals("P") || armario[i].equals("H")) {
				contador++;
			}
		}
		if (contador == 5) {
			return false;
		}
		return true;
	}

	public synchronized boolean quedanRepartos() {  // sustituye a la tuya
		return repartidas < 30;
	}

	public void mostrarLista() {
		for (int i = 0; i < armario.length; i++) {
			System.out.print(armario[i] + ",");
		}
		System.out.print("\n");
	}

}
