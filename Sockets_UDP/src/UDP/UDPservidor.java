package UDP;

import java.net.DatagramPacket;
import java.net.DatagramSocket;
import java.net.InetAddress;

public class UDPservidor {
	public static void main(String[] argv) throws Exception {
		byte[] bufer = new byte[1024];// bufer para recibir el datagrama
		// ASOCIO EL SOCKET AL PUERTO 12345
		DatagramSocket socket = new DatagramSocket(12345);

		// ESPERANDO DATAGRAMA
		System.out.println("Esperando Datagrama .......... ");
		DatagramPacket recibo = new DatagramPacket(bufer, bufer.length);
		String paquete1 = new String(recibo.getData());// obtengo String

		// VISUALIZO INFORMACI�N
		System.out.println("Contenido del Paquete INI   : " + paquete1.trim());
		socket.receive(recibo);// recibo datagrama
		int bytesRec = recibo.getLength();// obtengo numero de bytes
		String paquete = new String(recibo.getData());// obtengo String

		// VISUALIZO INFORMACI�N
		System.out.println("N�mero de Bytes recibidos: " + bytesRec);
		System.out.println("Contenido del Paquete    : " + paquete.trim());
		System.out.println("Puerto origen del mensaje: " + recibo.getPort());
		System.out.println("IP de origen             : " + recibo.getAddress());
		System.out.println("Puerto destino del mensaje:" + socket.getLocalPort());

		String mensajeEnviar = "Recibido gracias";

		// OBLIGATORIO CONVERTIR A BYTES
		DatagramPacket enviar = new DatagramPacket(mensajeEnviar.getBytes(), mensajeEnviar.length(),
				recibo.getAddress(), recibo.getPort());

		socket.send(enviar);//enviamos mensajes
		socket.close(); // cierro el socket
	}
}