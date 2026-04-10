package utility.translations;

import data.SystemProperties;
import org.apache.commons.csv.CSVFormat;
import org.apache.commons.csv.CSVRecord;

import java.io.FileReader;
import java.io.IOException;
import java.io.Reader;
import java.util.HashMap;
import java.util.Map;

public class PicklistCsvReadUtilGlobal {

    private static final String ACTUAL_GLOBAL_PICKLISTS_CSV_PATH = SystemProperties.TRANSLATIONS_FOLDER_PATH + "/V9.x-Sprint69-4_GlobalValueSetTranslations_Matcher.csv";
    private final static String PICKLIST_NAME = "Picklist Name";
    private final static String API_NAME = "API Name";
    private final static String ENGLISH_LABEL = "English Label";
    private final static String JAPANESE_LABEL = "Japanese Label";
    private final static String[] HEADERS = {PICKLIST_NAME, API_NAME, ENGLISH_LABEL, JAPANESE_LABEL};

    public static Map<String, FieldPicklistTranslationDto> getGlobalCodelistsTranslationDtoFromCsv() {

        Iterable<CSVRecord> records = null;
        try {
            Reader in = new FileReader(ACTUAL_GLOBAL_PICKLISTS_CSV_PATH);
            CSVFormat csvFormat = CSVFormat.DEFAULT.builder()
                    .setHeader(HEADERS)
                    .setSkipHeaderRecord(true)
                    .build();
            records = csvFormat.parse(in);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }

        Map<String, FieldPicklistTranslationDto> fieldTranslationDtoMap = new HashMap<>();
        for (CSVRecord record : records) {
            FieldPicklistTranslationDto fieldTranslationDto = FieldPicklistTranslationDto.builder()
                    .labelEn(record.get(ENGLISH_LABEL))
                    .labelJa(record.get(JAPANESE_LABEL))
                    .build();
            fieldTranslationDtoMap.put(record.get(PICKLIST_NAME).toUpperCase() + "." + record.get(API_NAME), fieldTranslationDto);

        }
        return fieldTranslationDtoMap;
    }

}
