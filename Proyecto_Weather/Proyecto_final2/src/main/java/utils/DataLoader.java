package utils;

import java.io.*;

public class DataLoader {
    private static final String CSV_PATH = "src/main/resources/SYB61_253_Population Growth Rates in Urban areas and Capital cities.csv";

    public void loadData() throws IOException {
        File csvFile = new File(CSV_PATH);
        if (!csvFile.exists()) {
            throw new FileNotFoundException("El archivo " + CSV_PATH + " no existe");
        }

        try (BufferedReader reader = new BufferedReader(new FileReader(csvFile))) {
            // Resto del código de lectura...
        }
    }
}