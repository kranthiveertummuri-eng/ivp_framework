package db.queries;

import db.snowflake.SnowFlakeDBConnection;
import lombok.SneakyThrows;

import java.sql.ResultSet;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;

import static db.queries.VwRefUiSheetColumns.*;


public class VwRefUiSheetQueries {
    public static final String QUERY_TO_GET_ALL_UI_SHEET_DATA = "select * from ref.vw_ref_ui_sheet order by label_en";
    private static Map<String, Map<String, String>> allUISheetData;

    public static String getLabelLocalizedlByLabelEnSectionSubsection(String labelEn, String sectionEn, String subSectionEn) {
        return getAllUISheetData().get(labelEn + sectionEn + subSectionEn).get(LABEL_LOCALIZED.getColumn());
    }

    @SneakyThrows
    public static Map<String, Map<String, String>> getAllUISheetData() {
        if (allUISheetData == null) {
            allUISheetData = resultSetToMapForLabelSectionSubsection(SnowFlakeDBConnection.getSnowflakeConnection().createStatement().executeQuery(QUERY_TO_GET_ALL_UI_SHEET_DATA));
        }
        return allUISheetData;
    }

    @SneakyThrows
    private static Map<String, Map<String, String>> resultSetToMapForLabelSectionSubsection(ResultSet resultSet) {
        Map<String, Map<String, String>> resultMap = new HashMap<>();
        while (resultSet.next()) {
            String sectionEn = Objects.nonNull(resultSet.getObject(SECTION_EN.getColumn())) ? resultSet.getString(SECTION_EN.getColumn()) : "";
            String subSectionEn = Objects.nonNull(resultSet.getObject(SUB_SECTION_EN.getColumn())) ? resultSet.getString(SUB_SECTION_EN.getColumn()) : "";
            String labelEn = Objects.nonNull(resultSet.getObject(LABEL_EN.getColumn())) ? resultSet.getString(LABEL_EN.getColumn()) : "";
            String labelJa = Objects.nonNull(resultSet.getObject(LABEL_JA.getColumn())) ? resultSet.getString(LABEL_JA.getColumn()) : "";

            resultMap.put(labelEn + sectionEn + subSectionEn,
                    Map.of(LABEL_EN.getColumn(), labelEn,
                            LABEL_JA.getColumn(), labelJa));
        }
        return resultMap;
    }

}
