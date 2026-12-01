import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.ServerSocket;
import java.net.Socket;
import java.util.Random;
import java.net.DatagramPacket;
import java.net.DatagramSocket;
import java.nio.charset.StandardCharsets;

public class Servidor {

    public static void main(String[] args) {
        try (ServerSocket dt = new ServerSocket(6667)) {
            GestorRecord gestorRecord = new GestorRecord();

            while (true) {
                Socket cliente = dt.accept();
                Hilos jugador = new Hilos(cliente, new Random(), gestorRecord);
                jugador.start();
            }
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }

}