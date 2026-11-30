import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.Socket;
import java.util.Random;

public class Hilos extends Thread {
    public Socket clientes;
    public Random n_random;
    public GestorRecord gestorRecord;
    public int numero;

    public Hilos(Socket clientes, Random random, GestorRecord gestorRecord) {
        this.clientes = clientes;
        this.n_random = random;
        this.gestorRecord = gestorRecord;
    }

    @Override
    public void run() {
        try {
            BufferedReader entrada = new BufferedReader(new InputStreamReader(clientes.getInputStream()));
            PrintWriter salida = new PrintWriter(clientes.getOutputStream(), true);

            numero = n_random.nextInt(100) + 1;
            int cuenta = 0;
            String nombre = "";
            boolean identificado = false;

            while (true) {
                String texto = entrada.readLine();
                if (texto == null) {
                    break;
                }

                if (texto.trim().equalsIgnoreCase("ADIOS")) {
                    String despedida = "OK Hasta luego";
                    System.out.println(despedida);
                    salida.println(despedida);
                    break;
                }

                if (!identificado) {
                    String[] partes = texto.trim().split(" ", 2);
                    if (texto.trim().toUpperCase().startsWith("HOLA ")) {
                        nombre = partes[1].trim();
                        identificado = true;
                        salida.println("OK Hola, " + nombre);
                    } else {
                        salida.println("ERR Identifícate con HOLA");
                    }
                    continue;
                }

                if (texto.trim().equalsIgnoreCase("RECORD")) {
                    salida.println(gestorRecord.Record());
                    continue;
                }

                int adivinar = 0;
                try {
                    adivinar = Integer.parseInt(texto.trim());
                } catch (Exception e) {
                    String error = "ERR Comando no válido";
                    System.out.println(error);
                    salida.println(error);
                    continue;
                }

                if (adivinar < 1 || adivinar > 100) {
                    String error = "ERR Comando no válido";
                    System.out.println(error);
                    salida.println(error);
                    continue;
                }

                String mensaje = "";

                if (adivinar > numero) {
                    cuenta++;
                    mensaje = "MENOR";
                } else if (adivinar < numero) {
                    cuenta++;
                    mensaje = "MAYOR";
                } else if (adivinar == numero) {
                    cuenta++;
                    mensaje = "ACIERTO en " + cuenta + " intentos";
                    gestorRecord.Actualizar(cuenta, nombre);
                }

                System.out.println(mensaje);
                salida.println(mensaje);

                if (adivinar == numero) {
                    break;
                }
            }
            clientes.close();
        }

        catch (Exception e) {
            try {
                clientes.close();
            }
            catch (Exception i) {}
        }
    }
}
