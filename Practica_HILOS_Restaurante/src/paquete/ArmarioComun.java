package paquete;

import java.util.Random;

public class ArmarioComun {
	
	private static final Random RANDOM=new Random();
	private String[] armarioComidas = { "X", "X", "X", "X", "X" }; // espacio para 5 comidas
	private boolean estadoArmario = false;
	
	public ArmarioComun() {
		
	}

	public  void cocinar(String comidaEspecialiadad) {
		boolean heCocinado = false;
		while (estadoArmario) {
			try {
				System.out.println("soy cocinar y me paro por que el armario esta lleno");
				wait();
			} catch (Exception e) {
				e.getMessage();
			}
		}
		for (int i = 0; i < armarioComidas.length; i++) {
			if (armarioComidas[i].equalsIgnoreCase("X")) {
				armarioComidas[i] = comidaEspecialiadad;
				heCocinado = true;
				break;
			}
		}
		// Salida -> si se llego a cocinar algo por que hay espacio imprime lo siguiente
		if (heCocinado) {
			if (comidaEspecialiadad.equalsIgnoreCase("P")) {
				int tiempo=RANDOM.nextInt(0,300);
				try {
					System.out.print("Pizza preparada para reparto ");
					listarLista();
					Thread.sleep(tiempo);
				} catch (Exception e) {
					e.getMessage();
				}
			} else if(comidaEspecialiadad.equalsIgnoreCase("H")){ // ----->>> H
				System.out.print("Hamburguesa prepara para reparto ");
				int tiempo=RANDOM.nextInt(0,200);
				try {
					Thread.sleep(tiempo);
				} catch (Exception e) {
					e.getMessage();
				}
				listarLista();
			}
			notifyAll(); //para despertar los demas hilos
		}
	}
	
	
	public void repartir() {
		while(listaVacia()) {
			try {
				wait();
			} catch (InterruptedException e) {
				e.printStackTrace();
			}
		}
		int tiempo=RANDOM.nextInt(300,600);
		try {
			Thread.sleep(tiempo);
		} catch (InterruptedException e) {
			e.printStackTrace();
		}
		for (int z = 0; z < armarioComidas.length; z++) {
			if(armarioComidas[z].equalsIgnoreCase("H")) {
				System.out.println("El repartido ha repartido una HAMBURGUESA");
				armarioComidas[z]="X";
				break;
			}else if(armarioComidas[z].equalsIgnoreCase("P")) {
				System.out.println("El repartido ha repartido una PIZZA");
				armarioComidas[z]="X";
				break;
			}
		}
		notifyAll();
	}
	
	
	
	//======================== Metodos extras ========================//
	//para listar la lista 
	public void listarLista() {
		for (int z = 0; z < armarioComidas.length; z++) {
			System.out.print(armarioComidas[z]+",");
		}
		System.out.println();
	}
	
	public boolean listaVacia() {
		boolean bandera=true;
		for(int z = 0; z < armarioComidas.length; z++) {
			if(armarioComidas[z].equalsIgnoreCase("P")||armarioComidas[z].equalsIgnoreCase("H")) {
				bandera=false; 
				z=armarioComidas.length;//==break;
			}
		}
		return bandera;
	}
	
}
