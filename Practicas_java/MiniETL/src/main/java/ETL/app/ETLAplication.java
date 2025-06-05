package ETL.app;

import ETL.util.LoggingUtils;

public class ETLAplication {
    public static void main(String[] args) {
        System.out.println(" INICIANDO APLICACIÓN ETL");
        System.out.println("═".repeat(50));

        try {
            InteractiveETLMenu menu = new InteractiveETLMenu();
            menu.run();
        } catch (Exception e) {
            LoggingUtils.logError(" Error fatal en la aplicación: " + e.getMessage(), e);
            System.exit(1);
        }

        System.out.println("\n Aplicación finalizada correctamente");
    }
}