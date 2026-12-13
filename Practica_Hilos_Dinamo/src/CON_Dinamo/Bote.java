package CON_Dinamo;

public class Bote implements Runnable{
	

	private Isla_playa isla_playa;
	private int totalRescatados;
	private Reloj_Naufrago reloj;
	
	public Bote(Isla_playa isla_playa,Reloj_Naufrago reloj) {
		this.isla_playa=isla_playa;
		this.reloj=reloj;
	}
	
	@Override
	public void run() {
		while (isla_playa.getSoldados_SIN_rescatar() != 0 || reloj.getIndiceTiempo()!=144000 ){
			try {
				Thread.sleep(1000);
				totalRescatados = totalRescatados + isla_playa.rescatar(this);
				if(isla_playa.getSoldados_SIN_rescatar()==0) {
					break;
				}
			} catch (InterruptedException e) {
				e.printStackTrace();
			}
		}
		System.out.println("El hilo "+Thread.currentThread().getName()+" que es BOTE ha salvado a " + totalRescatados + " soldados en total.");
	}
	
	

}
