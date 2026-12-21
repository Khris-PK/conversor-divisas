package conversor;

import java.io.File;
import java.io.IOException;
import java.net.URISyntaxException;
import java.nio.charset.StandardCharsets;

public class LanzadorConversor {

    public static void main(String[] args) {

        String[][] pruebas = {
            {"100", "EUR", "USD"},
            {"55", "USD", "EUR"},
            {"50", "GBP", "USD"},
            {"10", "EUR", "JPY"},
            {"abc", "EUR", "USD"}
        };

        System.out.println("PRUEBAS DEL CONVERSOR DE DIVISAS");
        System.out.println("--------------------------------");

        for (String[] prueba : pruebas) {
            ejecutarConversion(prueba[0], prueba[1], prueba[2]);
        }
    }

    public static void ejecutarConversion(String cantidad, String origen, String destino) {

        try {
            String java = System.getProperty("java.home")
                    + File.separator + "bin"
                    + File.separator + "java";

            // Obtener la carpeta donde están las clases compiladas
            String classpath = new File(
                    LanzadorConversor.class.getProtectionDomain()
                    .getCodeSource().getLocation().toURI()
            ).getAbsolutePath();

            System.out.println("Classpath: " + classpath);

            ProcessBuilder pb = new ProcessBuilder(
                    java,
                    "-cp",
                    classpath,
                    ConversorDivisas.class.getName(),
                    cantidad,
                    origen,
                    destino
            );

            Process proceso = pb.start();

            String salida = new String(
                    proceso.getInputStream().readAllBytes(),
                    StandardCharsets.UTF_8
            ).trim();

            String error = new String(
                    proceso.getErrorStream().readAllBytes(),
                    StandardCharsets.UTF_8
            ).trim();

            int codigo = proceso.waitFor();

            if (codigo == 0) {
                System.out.println(cantidad + " " + origen + " -> "
                        + destino + ": " + salida);
            } else {
                System.out.println("Error en " + cantidad + " " + origen
                        + " -> " + destino + " (código " + codigo + "): " + error);
            }

        } catch (IOException | URISyntaxException e) {
            System.err.println("Error al ejecutar el proceso: " + e.getMessage());

        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            System.err.println("El proceso fue interrumpido.");
        }
    }
}
