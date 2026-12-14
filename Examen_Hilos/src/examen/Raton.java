package examen;

public class Raton implements Runnable{
	
	private String nombre;
	private Comedero comedero;
	private String quesoFavorito;
	private boolean tieneQuesoFavorito;
	private int pesoRaton=100; //el while para cuando el raton pese X cantidad
	
	//tiene queso favorito
	public Raton(String nombre,Comedero comedero, String quesoFavorito) {
		this.nombre=nombre;
		this.comedero=comedero;
		this.quesoFavorito=quesoFavorito;
	}
	//no tiene queso favorito
	public Raton(String nombre,Comedero comedero) {
		this.nombre=nombre;
		this.comedero=comedero;
	}
	
	@Override
	public void run() {
		//debe parar cuando el raton pese x cantidad
		
		//gruyere engorda 1
		//fresco engorda 2
		
		//los ratones paran si pesan mas de 110
		
		//salvo si el raton Mickey que para cuando llega a 105 de peso
		while (true) {// se tiene que parar dependiendo del peso de cada raton
				
			comedero.comerQueso(this.nombre, this.quesoFavorito);
		}
	}
	
	//si no tiene se comen cualquier queso si tiene se come su favorito
	private boolean getTieneQuesoFavorito() {
		return tieneQuesoFavorito;
	}

}
