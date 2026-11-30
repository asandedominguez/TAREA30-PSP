public class GestorRecord {
    public int Mnumero = 0;
    public String Mjugador;

    public synchronized void Actualizar(int intentos, String nombre) {
        if (Mjugador == null || intentos < Mnumero) {
            Mnumero = intentos;
            Mjugador = nombre;
        }
    }

    public synchronized String Record() {
        if (Mjugador == null) {
            return "OK Todavía no hay récord";
        }
        return "OK Récord: " + Mnumero + " intentos (" + Mjugador + ")";
    }
}
