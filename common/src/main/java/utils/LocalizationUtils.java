package utils;

import data.SystemProperties;
import data.enums.InterfaceLanguage;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.HashMap;
import java.util.Map;

public class LocalizationUtils {
    private static Map<String, Map<InterfaceLanguage, String>> translations;

    public static String translate(String phrase) {
        if (TestContext.getCurrentLocalization() == null) {
            return phrase;
        } else {
            return translateTextToLanguage(phrase, TestContext.getCurrentLocalization());
        }

    }

    private static String translateTextToLanguage(String text, InterfaceLanguage language) {
        if (translations == null) {
            translations = readTranslationsFromCSV();
        }
        if (translations.get(text) == null) {
            return text;
        }
        if (translations.get(text).containsKey(language) &&
                !translations.get(text).get(language).isEmpty()) {
            return translations.get(text).get(language);
        }
        return text;
    }

    private static Map<String, Map<InterfaceLanguage, String>> readTranslationsFromCSV() {
        int enColumn = 0;
        int jpColumn = 1;
        String csvFilePath = SystemProperties.RESOURCES_FOLDER_PATH + "/localization/dictionary.csv";
        Map<String, Map<InterfaceLanguage, String>> resultMap = new HashMap<>();

        try (BufferedReader br = new BufferedReader(new FileReader(csvFilePath))) {
            br.readLine();
            String line;
            while ((line = br.readLine()) != null) {
                if (line.startsWith("#"))
                    continue;
                String[] values = line.split(";");
                Map<InterfaceLanguage, String> translations = new HashMap<>();
                translations.put(InterfaceLanguage.JAPANESE, getArrayValueOrEmptyString(values, jpColumn));
                resultMap.put(values[enColumn], translations);
            }
        } catch (IOException e) {
            throw new IllegalStateException("Dictionary csv does not exists: " + csvFilePath);
        }
        return resultMap;
    }

    private static String getArrayValueOrEmptyString(String[] array, int index) {
        try {
            return array[index];
        } catch (ArrayIndexOutOfBoundsException e) {
            return "";
        }
    }
}
