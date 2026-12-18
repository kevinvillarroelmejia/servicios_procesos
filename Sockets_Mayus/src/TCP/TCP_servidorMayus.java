package TCP;

import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.ServerSocket;
import java.net.Socket;

public class TCP_servidorMayus {

	public static void main(String[] args) throws IOException {
		
		/*
		 * Ejercicio 1 Haz un programa servidor de socket TCP que reciba un texto de un
		 * cliente, lo convierta a mayúsculas y se lo devuelva al cliente. Haz un
		 * programa cliente TCP que pida por consola un texto, se lo envie al servidor y
		 * la respuesta la pinte por pantalla
		 */
		
		int numPuerto=6000;
		
		ServerSocket servidor=new ServerSocket(numPuerto);
		
		System.out.println("Esperando al clientee...");
		Socket clienteConectado=servidor.accept();
		
		// codigo para recibir del CLIENTE
		InputStream entrada=clienteConectado.getInputStream();
		DataInputStream flujoEntrada=new DataInputStream(entrada);
		
		//codigo para enviar AL CLIENTE
		OutputStream salida = clienteConectado.getOutputStream();
		DataOutputStream flujoSalida = new DataOutputStream(salida);
		
		
		String convertirMayus=flujoEntrada.readUTF();
		convertirMayus=convertirMayus.toUpperCase();
		
		//enviamos el mensaje con mayus
		flujoSalida.writeUTF(convertirMayus);
		
		
		// CERRAR STREAMS Y SOCKETS
		entrada.close();
		flujoEntrada.close();
		salida.close();
		flujoSalida.close();
		clienteConectado.close();
		servidor.close();
		
	}
}
