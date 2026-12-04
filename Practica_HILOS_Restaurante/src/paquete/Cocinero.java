package paquete;

public class Cocinero implements Runnable {

	private int contadorComidas = 0;
	private String comidaEspecialidad;
	
	//importante inicializarlo y ponerle static para que todos compartan la misma estanteria
	private static ArmarioComun armario=new ArmarioComun();
	
	public Cocinero(String comidaEspecialidad, ArmarioComun armario) {
		this.comidaEspecialidad=comidaEspecialidad;
		this.armario=armario;
	}
	
	@Override
	public void run() {
		while (contadorComidas <= 15) {// solo cocina 15 veces
			armario.cocinar(comidaEspecialidad);
			contadorComidas++;
		}
	}

}
