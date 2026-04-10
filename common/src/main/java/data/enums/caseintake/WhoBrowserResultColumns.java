package data.enums.caseintake;

import db.labels.UiSheetLabelsFromSnowflake;
import db.labels.UiSheetLabelsFromSnowflake_A_C;
import db.labels.UiSheetLabelsFromSnowflake_D_L;
import db.labels.UiSheetLabelsFromSnowflake_M_Z;
import lombok.AllArgsConstructor;

@AllArgsConstructor
public enum WhoBrowserResultColumns {
    PRODUCT_NAME(UiSheetLabelsFromSnowflake_M_Z.PRODUCT_NAME__WHODRUG_BROWSER__RESULTS),
    INGREDIENTS(UiSheetLabelsFromSnowflake_D_L.INGREDIENTS__WHODRUG_BROWSER__RESULTS),
    FORMULATION(UiSheetLabelsFromSnowflake_D_L.FORMULATION__WHODRUG_BROWSER__RESULTS),
    STRENGTH_UNIT(UiSheetLabelsFromSnowflake_M_Z.STRENGTH_UNIT__WHODRUG_BROWSER__RESULTS),
    PRODUCT_TYPE(UiSheetLabelsFromSnowflake_M_Z.PRODUCT_TYPE__WHODRUG_BROWSER__RESULTS),
    COUNTRY(UiSheetLabelsFromSnowflake_A_C.COUNTRY__WHODRUG_BROWSER__RESULTS),
    MAH(UiSheetLabelsFromSnowflake_M_Z.MAH__WHODRUG_BROWSER__RESULTS),
    ATC_DESCRIPTION(UiSheetLabelsFromSnowflake_A_C.ATC_DESCRIPTION__WHODRUG_BROWSER__RESULTS),
    MEDICINAL_PRODUCT_ID(UiSheetLabelsFromSnowflake_M_Z.MEDICINAL_PRODUCT_ID__WHODRUG_BROWSER__RESULTS);

    private final UiSheetLabelsFromSnowflake label;

    public String getLabel() {
        return label.getLocalizedLabel();
    }
}