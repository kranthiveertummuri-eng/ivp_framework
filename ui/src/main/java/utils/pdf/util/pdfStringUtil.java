package utils.pdf.util;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public final class pdfStringUtil {
    static String LINE_SEPARATOR = System.getProperty("line.separator");

    public static String removeExtraSpacesBetweenStrings(String value) {
        return value.replaceAll(" +", " ");
    }

    public static String removeSpaces(String string) {
        return string.replaceAll(" ", "");
    }

    public static String replaceLineBreakWithSpace(String string) {
        return string.replace(LINE_SEPARATOR, " ");
    }

    public static List<String> splitByLineBreak(String string) {
        return Arrays.asList(string.split(LINE_SEPARATOR));
    }

    public static List<String> replaceLineBreakWithSpace(List<String> list) {
        return list.stream().map(pdfStringUtil::replaceLineBreakWithSpace).collect(Collectors.toList());
    }

    public static String removeInfoInSquareBrackets(String value) {
        return value.replace("[", "").replace("]", "");
    }

    public static String[] splitListToStringArrayBySymbol(List<String> list, String symbolForSplit) {
        return removeInfoInSquareBrackets(list.toString()).split(symbolForSplit);
    }

    public static int getStringIndexFromList(List<String> listToSearchIn, String stringToFind) {
        int i;
        for (i = 0; i < listToSearchIn.size(); i++) {
            if (listToSearchIn.get(i).toLowerCase().contains(stringToFind.toLowerCase())) break;
        }
        return i;
    }

    public static String getSubsScript(int number) {
        switch (number) {
            case 1:
                return "st";
            case 2:
                return "nd";
            case 3:
                return "rd";
            default:
                return "th";
        }
    }

}
