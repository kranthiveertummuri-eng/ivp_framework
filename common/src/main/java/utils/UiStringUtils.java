package utils;

import data.constans.UIStrings;
import data.picklists.CountrySnowflake;

import java.text.DecimalFormat;
import java.util.Arrays;
import java.util.List;

public class UiStringUtils {
    public final static String CPD_SUBSTANCES_DELIMITER = "; ";

    public static String getShortProductNameFromFullProductName(String fullProductName) {
        return fullProductName.split("\\(")[0].trim();
    }

    public static String getProductNameStrengthWithUnit(String fullProductName) {
        return fullProductName.substring(0, fullProductName.length() - 1).split(",")[1].trim();
    }

    public static String getProductFormulation(String fullProductName) {
        return fullProductName.split("\\(")[1].split(",")[0].trim();
    }

    public static String getShortStudyArmNameFromFullStudyArmName(String fullStudyArmName) {
        return fullStudyArmName.split("\\|")[0].trim();
    }

    public static String convertWhoCountryIntoCommonFormat(String whoSCountry) {
        switch (whoSCountry) {
            case "United States of America":
                return CountrySnowflake.US.getLabelLocalized();
            case "Not Applicable":
            case "Unspecified":
                return UIStrings.EMPTY_STRING;
            default:
                return whoSCountry;
        }
    }
    public static String convertWhoFormulationIntoCommonFormat(String formulation) {
        switch (formulation) {
            case UIStrings.UNSPECIFIED:
                return UIStrings.UNKNOWN_NOS;
            case UIStrings.TABLETS__UPPERCASE:
                return UIStrings.TABLET;
            default:
                return formulation;
        }
    }
    public static List<String> convertDelimitedStringIntoList(String input, String delimiter) {
        return Arrays.asList(input.split(delimiter));
    }

    public static String convertStringListToSqlInParameter(List<String> values) {
        return "('" + String.join("', '", values) + "')";
    }
    public static String removeTrailingZeros(String inputString) {
        return inputString.replaceAll("\\.0*", "");
    }
    public static String removeSobjectPrefix(String text) {
        return text
                .replaceAll("D?IVPBASE__", "")
                .replaceAll("D?IVPCINT__", "")
                .replaceAll("D?IVPCSM__", "")
                .replaceAll("D?IVPAR__", "");
    }
    public static boolean hasSuffix(String salesforceFullName, List<String> suffixex) {
        return suffixex.stream().anyMatch(el -> salesforceFullName.toLowerCase().contains(el.toLowerCase()));
    }

    public static boolean startsWithRef(String text) {
        return text.toLowerCase().startsWith("ref_");
    }

}
