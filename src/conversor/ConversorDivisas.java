package conversor;

import java.util.HashMap;
import java.util.Locale;
import java.util.Map;

public class ConversorDivisas {

    public static void main(String[] args) {

        // Comprobar que se reciben tres parámetros
        if (args.length != 3) {
            System.err.println("Error: se necesitan tres parametros: cantidad, origen y destino.");
            System.exit(1);
            return;
        }

        // Comprobar que la cantidad es un número
        double cantidad;

        try {
            cantidad = Double.parseDouble(args[0]);
        } catch (NumberFormatException e) {
            System.err.println("Error: la cantidad debe ser numerica.");
            System.exit(1);
            return;
        }

        // Definir las tasas de cambio respecto al euro
        Map<String, Double> tasas = new HashMap<>();

        tasas.put("EUR", 1.00);
        tasas.put("USD", 1.10);
        tasas.put("GBP", 0.85);

        // Obtener las divisas
        String origen = args[1].toUpperCase(Locale.ROOT);
        String destino = args[2].toUpperCase(Locale.ROOT);

        // Comprobar que las divisas existen
        if (!tasas.containsKey(origen) || !tasas.containsKey(destino)) {
            System.err.println("Error: divisa no reconocida. Usa EUR, USD o GBP.");
            System.exit(2);
            return;
        }

        // Realizar la conversión
        double resultado = cantidad / tasas.get(origen) * tasas.get(destino);

        // Mostrar únicamente el resultado con dos decimales
        System.out.println(String.format(Locale.US, "%.2f", resultado));
    }
}
