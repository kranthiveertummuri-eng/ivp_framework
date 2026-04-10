package db.queries;

import data.enums.InterfaceLanguage;
import db.snowflake.SnowFlakeQueries;
import utils.TestContext;

import java.util.Map;

import static db.queries.VwRefTranslationColumns.SOURCE_TEXT;
import static db.queries.VwRefTranslationColumns.TARGET_TEXT;

public class VwRefTranslationQueries {

    public static String getLocalizedLabelByCode(String code) {
        String query = "SELECT * " +
                "FROM REF.VW_REF_TRANSLATION \n" +
                "WHERE CODE = '" + code + "'";

        Map<String, Object> resultMap = SnowFlakeQueries.executeQueryCached(query);
        return TestContext.getCurrentLocalization() == InterfaceLanguage.JAPANESE ? resultMap.get(TARGET_TEXT.name()).toString() : resultMap.get(SOURCE_TEXT.name()).toString();
    }
}
