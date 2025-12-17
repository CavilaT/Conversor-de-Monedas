public class Conversor {

    public static double convertir(double monto, String base, String destino) {
        double tasa = ServicioAPI.obtenerTasa(base, destino);
        if (tasa == 0) {
            throw new RuntimeException("Error API");
        }
        return monto * tasa;
    }
}