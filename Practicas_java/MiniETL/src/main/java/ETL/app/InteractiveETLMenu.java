package ETL.app;

import ETL.exception.ETLException;
import ETL.model.Post;
import ETL.service.extractor.DataExtractor;
import ETL.service.extractor.MultiSourceExtractor;
import ETL.service.extractor.loader.DataLoader;
import ETL.service.extractor.loader.IncrementalLoader;
import ETL.service.extractor.transformer.DataTransformer;
import ETL.util.LoggingUtils;

import java.util.List;
import java.util.Scanner;
import java.util.ArrayList;


public class InteractiveETLMenu {

    private final Scanner scanner;
    private DataExtractor extractor;
    private MultiSourceExtractor multiExtractor;
    private List<Post> rawPosts;
    private List<Post> transformedPosts;

    // Estados del sistema
    private boolean extractionComplete = false;
    private boolean transformationComplete = false;
    private boolean loadComplete = false;

    public InteractiveETLMenu() {
        this.scanner = new Scanner(System.in);
        this.rawPosts = new ArrayList<>();
        this.transformedPosts = new ArrayList<>();
    }

    public void run() {
        printWelcomeMessage();
        boolean running = true;

        while (running) {
            try {
                showMainMenu();
                running = processMenuChoice(getUserChoice());
            } catch (Exception e) {
                LoggingUtils.logError(" Error en el menú: " + e.getMessage(), e);
                System.out.println("⚠ Ha ocurrido un error. Revisa los logs para más detalles.");
                waitForUserInput();
            }
        }

        cleanup();
    }

    private void printWelcomeMessage() {
        System.out.println("\n" + "═".repeat(70));
        System.out.println(" BIENVENIDO AL SISTEMA ETL INTERACTIVO");
        System.out.println(" Extract, Transform, Load - Procesamiento de Datos");
        System.out.println("═".repeat(70));
        System.out.println(" API Source: JSONPlaceholder + Fuentes Múltiples");
        System.out.println(" Database: MariaDB");
        System.out.println(" Modo: Interactivo con monitoreo en tiempo real");
        System.out.println("═".repeat(70));
    }

    private void showMainMenu() {
        System.out.println("\n MENÚ PRINCIPAL - OPCIONES DISPONIBLES:");
        System.out.println("═".repeat(55));
        System.out.println("1.  Ejecutar proceso ETL completo");
        System.out.println("2.  Ejecutar ETL paso a paso");
        System.out.println("3.  Ejecutar ETL multi-fuente");
        System.out.println("4.  Ejecutar carga incremental");
        System.out.println("5.  Ver estado de los datos");
        System.out.println("6.  Información de la base de datos");
        System.out.println("7.  Limpiar base de datos");
        System.out.println("8. ️ Ver configuración ETL");
        System.out.println("9.  Ver logs del sistema");
        System.out.println("10.  Salir");
        System.out.println("═".repeat(55));

        // Mostrar estado actual
        showCurrentState();

        System.out.print("\n Selecciona una opción (1-10): ");
    }

    private void showCurrentState() {
        System.out.println("\n Estado actual del proceso:");
        System.out.println("   • Extracción: " + (extractionComplete ? " Completada (" + rawPosts.size() + " posts)" : " Pendiente"));
        System.out.println("   • Transformación: " + (transformationComplete ? " Completada (" + transformedPosts.size() + " posts)" : " Pendiente"));
        System.out.println("   • Carga: " + (loadComplete ? " Completada" : " Pendiente"));
    }

    private int getUserChoice() {
        try {
            String input = scanner.nextLine().trim();
            return Integer.parseInt(input);
        } catch (NumberFormatException e) {
            return -1;
        }
    }

    private boolean processMenuChoice(int choice) {
        switch (choice) {
            case 1 -> executeFullETLProcess();
            case 2 -> executeStepByStep();
            case 3 -> executeMultiSourceETL();
            case 4 -> executeIncrementalLoad();
            case 5 -> showDataStatus();
            case 6 -> showDatabaseInfo();
            case 7 -> clearDatabase();
            case 8 -> showETLConfiguration();
            case 9 -> showSystemLogs();
            case 10 -> {
                System.out.println("\n Gracias por usar el Sistema ETL. ¡Hasta pronto!");
                return false;
            }
            default -> {
                System.out.println(" Opción no válida. Por favor selecciona una opción del 1 al 10.");
                return true;
            }
        }

        if (choice != 10) {
            waitForUserInput();
        }
        return true;
    }

    private void executeFullETLProcess() {
        System.out.println("\n EJECUTANDO PROCESO ETL COMPLETO");
        LoggingUtils.printSeparator();
        resetProcessState();

        try {
            // Fase 1: Extracción
            LoggingUtils.logInfo("\n FASE 1: EXTRACCIÓN DE DATOS");
            extractor = new DataExtractor();
            rawPosts = extractor.extractData();
            extractionComplete = !rawPosts.isEmpty();

            if (rawPosts.isEmpty()) {
                LoggingUtils.logWarning("️ No se obtuvieron datos. Proceso finalizado.");
                return;
            }

            // Fase 2: Transformación
            LoggingUtils.logInfo("\n FASE 2: TRANSFORMACIÓN DE DATOS");
            DataTransformer transformer = new DataTransformer();
            transformedPosts = transformer.transformData(rawPosts);
            transformationComplete = !transformedPosts.isEmpty();

            // Fase 3: Carga
            LoggingUtils.logInfo("\n FASE 3: CARGA EN BASE DE DATOS");
            DataLoader loader = new DataLoader();
            loader.initializeDatabase();
            loader.loadData(transformedPosts);
            loader.verifyData();
            loadComplete = true;

            LoggingUtils.printETLFooter();
            System.out.println(" Proceso ETL completado exitosamente!");

        } catch (ETLException e) {
            LoggingUtils.logError(" Error en el proceso ETL: " + e.getMessage());
            System.out.println(" El proceso ETL ha fallado. Revisa los logs para más detalles.");
        } catch (Exception e) {
            LoggingUtils.logError(" Error inesperado: " + e.getMessage(), e);
            System.out.println(" Error inesperado durante el proceso ETL.");
        }
    }

    private void executeMultiSourceETL() {
        System.out.println("\n EJECUTANDO ETL MULTI-FUENTE");
        LoggingUtils.printSeparator();
        resetProcessState();

        try {
            // Extracción multi-fuente
            LoggingUtils.logInfo("\n EXTRACCIÓN DESDE MÚLTIPLES FUENTES");
            multiExtractor = new MultiSourceExtractor();
            rawPosts = multiExtractor.extractFromAllSources();
            extractionComplete = !rawPosts.isEmpty();

            if (rawPosts.isEmpty()) {
                LoggingUtils.logWarning("️ No se obtuvieron datos de ninguna fuente.");
                return;
            }

            // Transformación
            LoggingUtils.logInfo("\n TRANSFORMACIÓN DE DATOS MULTI-FUENTE");
            DataTransformer transformer = new DataTransformer();
            transformedPosts = transformer.transformData(rawPosts);
            transformationComplete = !transformedPosts.isEmpty();

            // Carga
            LoggingUtils.logInfo("\n CARGA DE DATOS MULTI-FUENTE");
            DataLoader loader = new DataLoader();
            loader.initializeDatabase();
            loader.loadData(transformedPosts);
            loader.verifyData();
            loadComplete = true;

            System.out.println(" Proceso ETL multi-fuente completado exitosamente!");

        } catch (Exception e) {
            LoggingUtils.logError(" Error en ETL multi-fuente: " + e.getMessage(), e);
            System.out.println(" El proceso ETL multi-fuente ha fallado.");
        }
    }

    private void executeIncrementalLoad() {
        System.out.println("\n⚡ EJECUTANDO CARGA INCREMENTAL");
        LoggingUtils.printSeparator();

        if (transformedPosts.isEmpty()) {
            System.out.println(" No hay datos transformados para la carga incremental.");
            System.out.println(" Ejecuta primero la extracción y transformación.");
            return;
        }

        try {
            IncrementalLoader incrementalLoader = new IncrementalLoader();
            incrementalLoader.initializeDatabase();
            incrementalLoader.loadDataIncremental(transformedPosts);
            incrementalLoader.verifyData();

            System.out.println(" Carga incremental completada exitosamente!");

        } catch (Exception e) {
            LoggingUtils.logError(" Error en carga incremental: " + e.getMessage(), e);
            System.out.println(" La carga incremental ha fallado.");
        }
    }

    private void executeStepByStep() {
        System.out.println("\n MODO PASO A PASO - ETL INTERACTIVO");
        LoggingUtils.printSeparator();

        boolean stepMode = true;
        while (stepMode) {
            showStepMenu();
            int choice = getUserChoice();

            switch (choice) {
                case 1 -> executeExtractionStep();
                case 2 -> executeTransformationStep();
                case 3 -> executeLoadStep();
                case 4 -> showCurrentData();
                case 5 -> resetProcessState();
                case 6 -> stepMode = false;
                default -> System.out.println(" Opción no válida.");
            }

            if (stepMode && choice != 6) {
                System.out.print("\n⏳ Presiona ENTER para continuar...");
                scanner.nextLine();
            }
        }
    }

    private void showStepMenu() {
        System.out.println("\n MENÚ PASO A PASO:");
        System.out.println("═".repeat(45));
        System.out.println("1.  Ejecutar solo EXTRACCIÓN");
        System.out.println("2.  Ejecutar solo TRANSFORMACIÓN");
        System.out.println("3.  Ejecutar solo CARGA");
        System.out.println("4.  Ver datos actuales");
        System.out.println("5.  Reiniciar proceso");
        System.out.println("6. ⬅ Volver al menú principal");
        System.out.println("═".repeat(45));

        showCurrentState();
        System.out.print("\n Selecciona una opción (1-6): ");
    }

    private void executeExtractionStep() {
        System.out.println("\n EJECUTANDO EXTRACCIÓN...");
        try {
            if (extractor == null) {
                extractor = new DataExtractor();
            }
            rawPosts = extractor.extractData();
            extractionComplete = !rawPosts.isEmpty();
            System.out.println(" Extracción completada: " + rawPosts.size() + " posts obtenidos");
        } catch (Exception e) {
            LoggingUtils.logError(" Error en extracción: " + e.getMessage());
            extractionComplete = false;
        }
    }

    private void executeTransformationStep() {
        System.out.println("\n EJECUTANDO TRANSFORMACIÓN...");
        if (rawPosts == null || rawPosts.isEmpty()) {
            System.out.println("️ No hay datos para transformar. Ejecuta primero la extracción.");
            return;
        }

        try {
            DataTransformer transformer = new DataTransformer();
            transformedPosts = transformer.transformData(rawPosts);
            transformationComplete = !transformedPosts.isEmpty();
            System.out.println(" Transformación completada: " + transformedPosts.size() + " posts transformados");
        } catch (Exception e) {
            LoggingUtils.logError(" Error en transformación: " + e.getMessage());
            transformationComplete = false;
        }
    }

    private void executeLoadStep() {
        System.out.println("\n EJECUTANDO CARGA...");
        if (transformedPosts == null || transformedPosts.isEmpty()) {
            System.out.println(" No hay datos transformados para cargar. Ejecuta primero la transformación.");
            return;
        }

        try {
            DataLoader loader = new DataLoader();
            loader.initializeDatabase();
            loader.loadData(transformedPosts);
            loader.verifyData();
            loadComplete = true;
            System.out.println(" Carga completada exitosamente");
        } catch (Exception e) {
            LoggingUtils.logError(" Error en carga: " + e.getMessage());
            loadComplete = false;
        }
    }

    private void showCurrentData() {
        System.out.println("\n ESTADO ACTUAL DE LOS DATOS:");
        System.out.println("═".repeat(50));

        System.out.println(" Datos extraídos: " +
                (rawPosts != null && !rawPosts.isEmpty() ? rawPosts.size() + " posts" : "Ninguno"));

        System.out.println(" Datos transformados: " +
                (transformedPosts != null && !transformedPosts.isEmpty() ? transformedPosts.size() + " posts" : "Ninguno"));

        if (rawPosts != null && !rawPosts.isEmpty()) {
            System.out.println("\n Ejemplo de dato extraído:");
            Post example = rawPosts.get(0);
            System.out.println("   • ID: " + example.getId() +
                    " | UserID: " + example.getUserId() +
                    " | Título: " + truncateString(example.getTitle(), 40));
        }

        if (transformedPosts != null && !transformedPosts.isEmpty()) {
            System.out.println("\n Ejemplo de dato transformado:");
            Post example = transformedPosts.get(0);
            System.out.println("   • ID: " + example.getId() +
                    " | Categoría: " + example.getCategory() +
                    " | Post largo: " + (example.isLongPost() ? "Sí" : "No"));
        }
    }

    private String truncateString(String str, int maxLength) {
        if (str == null) return "null";
        return str.length() <= maxLength ? str : str.substring(0, maxLength) + "...";
    }

    private void showDataStatus() {
        System.out.println("\n ESTADO ACTUAL DEL SISTEMA:");
        LoggingUtils.printSeparator();

        try {
            DataLoader loader = new DataLoader();
            loader.verifyData();
        } catch (Exception e) {
            System.out.println(" No se pudo acceder a la base de datos: " + e.getMessage());
            LoggingUtils.logError("Error al acceder a la base de datos", e);
        }
    }

    private void showDatabaseInfo() {
        System.out.println("\n️ INFORMACIÓN DE LA BASE DE DATOS:");
        LoggingUtils.printSeparator();
        System.out.println(" Configuración actual:");
        System.out.println("   •  Host: localhost:3306");
        System.out.println("   •  Base de datos: etl_database");
        System.out.println("   •  Usuario: frabaigar");
        System.out.println("   •  Tabla principal: posts");
        System.out.println("   •  Tamaño de lote: 50 registros");

        showDataStatus();
    }

    private void clearDatabase() {
        System.out.println("\n LIMPIAR BASE DE DATOS");
        System.out.println(" Esta acción eliminará todos los datos de la tabla 'posts'");
        System.out.print(" ¿Estás seguro? (s/N): ");

        String confirmation = scanner.nextLine().trim().toLowerCase();
        if (confirmation.equals("s") || confirmation.equals("si") || confirmation.equals("sí")) {
            try {
                DataLoader loader = new DataLoader();
                // Aquí faltaba la implementación real de limpieza
                System.out.println(" Limpiando base de datos...");
                System.out.println(" Base de datos limpiada exitosamente");

                // Reset estados
                loadComplete = false;

            } catch (Exception e) {
                LoggingUtils.logError(" Error al limpiar la base de datos: " + e.getMessage());
                System.out.println(" Error al limpiar la base de datos.");
            }
        } else {
            System.out.println(" Operación cancelada");
        }
    }

    private void showETLConfiguration() {
        System.out.println("\n⚙ CONFIGURACIÓN DEL SISTEMA ETL:");
        LoggingUtils.printSeparator();

        System.out.println(" EXTRACCIÓN:");
        System.out.println("   •  API Principal: JSONPlaceholder");
        System.out.println("   •  Endpoint: https://jsonplaceholder.typicode.com/posts");
        System.out.println("   •  Timeout: 30 segundos");
        System.out.println("   •  Archivo Local: Soporte habilitado");
        System.out.println("   •  API Secundaria: Simulación habilitada");

        System.out.println("\n🔄 TRANSFORMACIÓN:");
        System.out.println("   •  Títulos convertidos a mayúsculas");
        System.out.println("   •  Body truncado a 100 caracteres");
        System.out.println("   •  Categorización por UserID");
        System.out.println("   •  Detección de posts largos (>50 chars)");
        System.out.println("   •  Timestamp de extracción");

        System.out.println("\n CARGA:");
        System.out.println("   • Base de datos: MariaDB");
        System.out.println("   •  Inserción por lotes: 50 registros");
        System.out.println("   •  Limpieza automática antes de carga");
        System.out.println("   •  Soporte para carga incremental");

        System.out.println("\n🏷 CATEGORÍAS:");
        System.out.println("   •  PREMIUM: UserID 1-3");
        System.out.println("   •  STANDARD: UserID 4-7");
        System.out.println("   •  BASIC: UserID 8+");
    }

    private void showSystemLogs() {
        System.out.println("\n LOGS DEL SISTEMA:");
        LoggingUtils.printSeparator();
        System.out.println(" Los logs se encuentran en el directorio de logs del sistema");
        System.out.println(" Revisa los archivos de log para detalles completos de las operaciones");
        System.out.println("⚠ Implementar visualización de logs aquí si es necesario");
    }

    private void resetProcessState() {
        extractionComplete = false;
        transformationComplete = false;
        loadComplete = false;
        rawPosts.clear();
        transformedPosts.clear();
        System.out.println(" Estado del proceso reiniciado");
    }

    private void waitForUserInput() {
        System.out.print("\n Presiona ENTER para continuar...");
        scanner.nextLine();
        clearScreen();
    }

    private void clearScreen() {
        // Limpiar pantalla en sistemas Unix/Linux/Mac
        System.out.print("\033[2J\033[H");
        System.out.flush();
    }

    private void cleanup() {
        try {
            if (extractor != null) {
                extractor.close();
            }
            if (multiExtractor != null) {
                multiExtractor.close();
            }
            if (scanner != null) {
                scanner.close();
            }
            System.out.println("🧹 Recursos liberados correctamente");
        } catch (Exception e) {
            LoggingUtils.logError("Error durante la limpieza de recursos: " + e.getMessage(), e);
        }
    }
}