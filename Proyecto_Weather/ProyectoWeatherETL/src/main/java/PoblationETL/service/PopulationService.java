package PoblationETL.service;

import java.io.BufferedReader;
import java.io.FileReader;
import java.util.HashMap;
import java.util.Map;

public class PopulationService {
    private Map<String, Long> populationMap = new HashMap<>();

    public PopulationService(String csvPath) {
        try (BufferedReader reader = new BufferedReader(new FileReader(csvPath))) {
            String line;
            while ((line = reader.readLine()) != null) {
                String[] parts = line.split(",");
                if (parts.length >= 2) {
                    populationMap.put(parts[0].trim(), Long.parseLong(parts[1].trim()));
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public long getPopulationByCountry(String country) {
        return populationMap.getOrDefault(country, 0L);
    }
}
