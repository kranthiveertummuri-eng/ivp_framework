package utility;

import db.snowflake.SnowFlakeDBConnection;
import io.qameta.allure.Description;
import io.qameta.allure.TmsLink;
import io.qameta.allure.TmsLinks;
import org.testng.annotations.Test;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;
import java.util.Objects;
import java.util.Set;
import java.util.TreeSet;

import static db.queries.VwRefUiSheetColumns.*;
import static db.queries.VwRefUiSheetQueries.QUERY_TO_GET_ALL_UI_SHEET_DATA;

public class GenerateUISheetEnum {

    @TmsLinks({@TmsLink("ELEM-xxx")})
    @Description("Generate UISheet Enum")
    @Test(groups = {"xxx"})
    public void generateUISheetEnum() throws SQLException {
        Set<String> enumLines = new TreeSet<>();
        ResultSet resultSet = SnowFlakeDBConnection.getSnowflakeConnection().createStatement().executeQuery(QUERY_TO_GET_ALL_UI_SHEET_DATA);

        while (resultSet.next()) {
            String sectionEn = Objects.nonNull(resultSet.getObject(SECTION_EN.getColumn())) ? resultSet.getString(SECTION_EN.getColumn()) : "";
            String subSectionEn = Objects.nonNull(resultSet.getObject(SUB_SECTION_EN.getColumn())) ? resultSet.getString(SUB_SECTION_EN.getColumn()) : "";
            String labelEn = Objects.nonNull(resultSet.getObject(LABEL_EN.getColumn())) ? resultSet.getString(LABEL_EN.getColumn()) : "";
            String labelJa = Objects.nonNull(resultSet.getObject(LABEL_JA.getColumn())) ? resultSet.getString(LABEL_JA.getColumn()) : "";

            if (List.of("", "n/a", "N/A", "<No Label>").contains(labelEn)) {
                continue;
            }

            String enumName = (labelEn + "__" + sectionEn + "__" + subSectionEn)
                    .replaceAll(" - ", "_")
                    .replaceAll(" & ", "_")
                    .replaceAll(" / ", "_")
                    .replaceAll("  ", "_")
                    .replaceAll(" ", "_")
                    .replaceAll("/", "_")
                    .replaceAll("\\+", "_")
                    .replaceAll("\\|", "_")
                    .replaceAll("3", "THREE")
                    .replaceAll("#", "NUMBER")
                    .replaceAll("[^a-zA-Z0-9_]", "")
                    .toUpperCase()
                    .replaceAll("__N_A", "__NA")
                    ;

            String enumLine = String.format("%s(\"%s\", \"%s\", \"%s\"),", enumName, labelEn, sectionEn, subSectionEn);
            enumLine = enumLine.replaceAll("\n", "\\\\n");
            enumLines.add(enumLine);

        }
        for (String enumLine : enumLines) {
            System.out.println(enumLine);
        }
    }

}
