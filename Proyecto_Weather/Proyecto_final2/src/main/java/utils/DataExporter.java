package utils;

import com.opencsv.CSVWriter;
import com.fasterxml.jackson.databind.ObjectMapper;
import models.EnrichedData;

import java.io.File;
import java.io.FileWriter;
import java.util.List;
import java.util.stream.Collectors;

public class DataExporter {
    public static void exportToJson(List<EnrichedData> data, String filePath) throws Exception {
        ObjectMapper mapper = new ObjectMapper();
        mapper.writeValue(new File(filePath), data);
    }

    public static void exportToCSV(List<EnrichedData> data, String filePath) throws Exception {
        try (CSVWriter writer = new CSVWriter(new FileWriter(filePath))) {
            String[] header = {"City", "Country", "Temperature", "Population", "AirQuality"};
            writer.writeNext(header);

            for (EnrichedData item : data) {
                String[] row = {
                        item.getCity(),
                        item.getCountryCode(),
                        String.valueOf(item.getTemperature()),
                        String.valueOf(item.getPopulation()),
                        String.valueOf(item.getAqi())
                };
                writer.writeNext(row);
            }
        }
    }

    public static List<EnrichedData> filterData(List<EnrichedData> data) {
        return data.stream()
                .filter(item -> item.getPopulation() > 1_000_000)
                .filter(item -> item.getAqi() > 50 && item.getTemperature() < 10)
                .collect(Collectors.toList());
    }
}