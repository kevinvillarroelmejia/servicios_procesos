package paquete;

public class ArmarioComun {

	private String[] armarioComidas = {"X","X","X","X","X"}; // espacio para 5 comidas
	private boolean estadoArmario = false;

	public ArmarioComun() {
	}
	
	public synchronized void cocinar(String comidaEspecialiadad) {
		boolean heCocinado = false;
		while (estadoArmario) {
			try {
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
		//Salida -> si se llego a cocinar algo por que hay espacio imprime lo siguiente 
		if(heCocinado) {
			for (int i = 0; i < armarioComidas.length; i++) {
				if(comidaEspecialiadad.equalsIgnoreCase("P")) {
					System.out.println("Pizza preparada para reparto ");
					for(int z = 0; z < armarioComidas.length; z++) {
						System.out.print(armarioComidas[i]);
					}
					System.out.println();
					
				}else { //----->>> H
					System.out.println("Hamburguesa prepara para reparto ");
					for(int z = 0; z < armarioComidas.length; z++) {
						System.out.print(armarioComidas[i]);
					}
					System.out.println();
				}
			}
		}

	}

	public synchronized void repartir() {
		

	}

}
