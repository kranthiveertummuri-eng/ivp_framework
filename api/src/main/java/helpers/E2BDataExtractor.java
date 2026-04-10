package helpers;

import org.simpleframework.xml.Element;
import repository.e2b.Extractable;
import repository.e2b.ReportSection;
import repository.e2b.TableRowData;
import util.e2b.ElementInfo;

import java.lang.reflect.Field;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.*;

public class E2BDataExtractor {

    private E2BDataExtractor() {
    }

    public static Map<ReportSection, List<TableRowData>> extractDataFromObject(Extractable obj) {
        Map<ReportSection, List<TableRowData>> resultMap = new HashMap<>();
        try {
            extractData(obj, resultMap);
        } catch (IllegalAccessException e) {
            throw new RuntimeException(e.getMessage());
        }

        return resultMap;
    }

    private static void extractData(Object obj, Map<ReportSection, List<TableRowData>> resultMap) throws IllegalAccessException {
        Class<?> clazz = obj.getClass();
        // Get all fields declared in the class and its superclasses
        Field[] fields = clazz.getDeclaredFields();

        for (Field field : fields) {
            field.setAccessible(true); // Make private fields accessible
            if (field.getType().isPrimitive() || field.getType().isAssignableFrom(String.class)) {
                ElementInfo elementInfo = field.getAnnotation(ElementInfo.class); // Check if this field contains mapping information
                if (elementInfo != null) {
                    if (field.get(obj) != null) {
                        String value = getFieldValue(obj, field);
                        ReportSection section = elementInfo.section();
                        if (!resultMap.containsKey(section)) {
                            resultMap.put(section, new ArrayList<>());
                        }
                        resultMap.get(section).add(new TableRowData(elementInfo.elementName(), elementInfo.elementNumber(), value, section.getSectionName()));
                    }
                }
            } else if (Collection.class.isAssignableFrom(field.getType())) {
                Collection<?> collection = (Collection<?>) field.get(obj);
                if (collection != null) {
                    for (Object element : collection) {
                        extractData(element, resultMap);
                    }
                }
            } else {
                Object object = field.get(obj);
                if (object != null) {
                    extractData(object, resultMap);
                }
            }
        }
    }

    private static String getFieldValue(Object obj, Field field) throws IllegalAccessException {
        String value;
        if (field.getAnnotation(Element.class).type().isInstance(new Date())) {
            value = convertDateField(field, obj);
        } else if (field.getAnnotation(Element.class).type().isInstance(new Frequency())) {
            value = convertFrequencyField(field, obj);
        } else {
            value = field.get(obj).toString().trim();
            // Strings with size greater than 45 symbols are being truncated on UI
            if (value.length() > 45) {
                value = value.substring(0, 45);
            }
        }
        return value;
    }

    private static String convertDateField(Field field, Object obj) throws IllegalAccessException {
        SimpleDateFormat originalDateTimeFormat = new SimpleDateFormat("yyyyMMddhhmmss");
        SimpleDateFormat originalDateFormat = new SimpleDateFormat("yyyyMMdd");

        Field formatField;
        try {
            formatField = field.getDeclaringClass().getDeclaredField(field.getName() + "format");
            formatField.setAccessible(true);
            String expectedFormatString = (String) formatField.get(obj);
            String originalDateString = (String) field.get(obj);
            try {
                SimpleDateFormat expectedFormat = new SimpleDateFormat(expectedFormatString);
                Date originalDate;
                try {
                    originalDate = originalDateTimeFormat.parse(originalDateString);
                } catch (ParseException e) {
                    originalDate = originalDateFormat.parse(originalDateString);
                }
                return expectedFormat.format(originalDate);
            } catch (ParseException e) {
                return originalDateString;
            }

        } catch (NullPointerException | NoSuchFieldException e) {
            throw new RuntimeException(e);
        }
    }

    private static String convertFrequencyField(Field field, Object obj) throws IllegalAccessException {
        Field dosageNumbField;
        Field dosageUnitNumbField;
        try {
            dosageNumbField = field.getDeclaringClass().getDeclaredField("drugseparatedosagenumb");
            dosageUnitNumbField = field.getDeclaringClass().getDeclaredField("drugintervaldosageunitnumb");
            String unitField = (String) field.get(obj);

            dosageNumbField.setAccessible(true);
            dosageUnitNumbField.setAccessible(true);
            String dosageNumb = (String) dosageNumbField.get(obj);
            String dosageUnitNumb = (String) dosageNumbField.get(obj);
            if (dosageNumb.equals("4") && dosageUnitNumb.equals("4") && unitField.equals("804")) {
                return "QD4";
            }
            if (dosageNumb.equals("1") && dosageUnitNumb.equals("1") && unitField.equals("804")) {
                return "QD";
            } else return unitField;

        } catch (NoSuchFieldException e) {
            throw new RuntimeException(e);
        }
    }
}
