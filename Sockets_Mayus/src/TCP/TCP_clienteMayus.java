package TCP;

import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.IOException;
import java.net.Socket;
import java.net.UnknownHostException;
import java.util.Scanner;

public class TCP_clienteMayus {

	public static void main(String[] args) throws UnknownHostException, IOException {

		/*
		 * Ejercicio 1 Haz un programa servidor de socket TCP que reciba un texto de un
		 * cliente, lo convierta a mayúsculas y se lo devuelva al cliente. Haz un
		 * programa cliente TCP que pida por consola un texto, se lo envie al servidor y
		 * la respuesta la pinte por pantalla
		 * 
		 */

		String Host = "localhost"; //"192.168.56.1"; --> ip del SERVIDOR
		int Puerto = 6000;//puerto remoto	//--> puerto del servidor
		Scanner sc = new Scanner(System.in);
		
		System.out.println("PROGRAMA CLIENTE INICIADO....");
		Socket Cliente = new Socket(Host, Puerto);

		// CREO FLUJO DE SALIDA AL SERVIDOR	
		DataOutputStream flujoSalida = new
	            DataOutputStream(Cliente.getOutputStream());
		
		// CREO FLUJO DE ENTRADA AL SERVIDOR	
		DataInputStream flujoEntrada = new 
	            DataInputStream(Cliente.getInputStream());
		
		System.out.println("Dime algo: ");
		String palabra = sc.nextLine();
		
		flujoSalida.writeUTF(palabra); //enviamos mensaje
		
		
		System.out.println("Convertido a mayus: " + 
	               flujoEntrada.readUTF());	
		flujoEntrada.close();	
		flujoSalida.close();	
		Cliente.close();

	}
}
