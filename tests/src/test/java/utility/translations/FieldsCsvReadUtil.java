package utility.translations;

import data.SystemProperties;
import org.apache.commons.csv.CSVFormat;
import org.apache.commons.csv.CSVRecord;

import java.io.FileReader;
import java.io.IOException;
import java.io.Reader;
import java.nio.charset.StandardCharsets;
import java.util.HashMap;
import java.util.Map;

public class FieldsCsvReadUtil {

    private static final String SALESFORCE_COMPLETE_FIELD_DELIMITER = "\\\\";
    public static final String RESULT_MAP_SOBJECT_FIELD_DELIMITER = ".";
    private static final String ACTUAL_FIELDS_CSV_PATH = SystemProperties.TRANSLATIONS_FOLDER_PATH + "/V9.x-Sprint69-4_FieldTranslations_Matcher.csv";
    private final static String FILE_NAME = "File Name";
    private final static String ENGLISH_LABEL = "English Label";
    private final static String JAPANESE_LABEL = "Japanese Label";
    private final static String[] HEADERS = {FILE_NAME, ENGLISH_LABEL, JAPANESE_LABEL};

    public static Map<String, FieldPicklistTranslationDto> getFieldsTranslationDtoFromCsv() {

        Iterable<CSVRecord> records = null;
        try {
            Reader in = new FileReader(ACTUAL_FIELDS_CSV_PATH, StandardCharsets.UTF_16);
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
            if (record.get(FILE_NAME).split(SALESFORCE_COMPLETE_FIELD_DELIMITER).length != 2) {
                continue;
            }
            FieldPicklistTranslationDto fieldTranslationDto = FieldPicklistTranslationDto.builder()
                    .uniqueId(record.get(FILE_NAME).split(SALESFORCE_COMPLETE_FIELD_DELIMITER)[0])
                    .salesforceFullName(record.get(FILE_NAME).split(SALESFORCE_COMPLETE_FIELD_DELIMITER)[1])
                    .labelEn(record.get(ENGLISH_LABEL))
                    .labelJa(record.get(JAPANESE_LABEL))
                    .build();
            fieldTranslationDtoMap.put(fieldTranslationDto.getUniqueId() + RESULT_MAP_SOBJECT_FIELD_DELIMITER + fieldTranslationDto.getSalesforceFullName(), fieldTranslationDto);

        }
        return fieldTranslationDtoMap;
    }

}
