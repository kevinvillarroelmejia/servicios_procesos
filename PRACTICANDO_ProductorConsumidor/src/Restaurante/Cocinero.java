package Restaurante;

import java.util.Random;

public class Cocinero implements Runnable {
	private static final Random RANDOM = new Random();

	private String especialidad;
	private Armario armario;
	private int totalCocinadas;

	public Cocinero(Armario armario, String especialidad) {
		this.armario = armario;
		this.especialidad = especialidad;
	}

	@Override
	public void run() {
		while (totalCocinadas < 15) {
			try {
				if (especialidad.equals("P")) {
					System.out.println("Preparando una pizza...");
					int tiempococinar = RANDOM.nextInt(0, 200);
					Thread.sleep(tiempococinar);
				} else {
					System.out.println("Preparando una hamburguesas...");
					int tiempoCocinar = RANDOM.nextInt(0, 300);
					Thread.sleep(tiempoCocinar);
				}
				armario.cocinar(especialidad);
				totalCocinadas++;
			} catch (Exception e) {
				e.getStackTrace();
			}

		}
	}

	public String getEspecialidad() {
		return especialidad;
	}

}
