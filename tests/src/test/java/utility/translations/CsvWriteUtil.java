package utility.translations;

import org.apache.commons.csv.CSVFormat;
import org.apache.commons.csv.CSVPrinter;

import java.io.FileWriter;
import java.io.IOException;
import java.util.List;

public class CsvWriteUtil {
    public static void writeToCsv(String[] headers, List<List<String>> data, String filePath) {

        FileWriter sw = null;
        try {
            sw = new FileWriter(filePath);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }

        CSVFormat csvFormat = CSVFormat.DEFAULT.builder()
                .setHeader(headers)
                .build();

        try (final CSVPrinter printer = new CSVPrinter(sw, csvFormat)) {
            for (int i = 0; i < data.size(); i++) {
                printer.printRecord(data.get(i));
            }
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

}
