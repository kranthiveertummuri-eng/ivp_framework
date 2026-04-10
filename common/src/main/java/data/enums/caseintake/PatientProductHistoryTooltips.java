package data.enums.caseintake;

import db.labels.UiSheetLabelsFromSnowflake_M_Z;
import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor
public enum PatientProductHistoryTooltips {


    NAME_PART_INVENTED_NAME(UiSheetLabelsFromSnowflake_M_Z.NAME_PART_INVENTED_NAME__DRUG_VACCINE__PRODUCT_INFORMATION.getLocalizedLabel(),
            "E2B R3: D.8.r.1.EU.1 Name part - Invented name"),
    NAME_PART_SCIENTIFIC_NAME(UiSheetLabelsFromSnowflake_M_Z.NAME_PART_SCIENTIFIC_NAME__DRUG_VACCINE__PRODUCT_INFORMATION.getLocalizedLabel(),
            "E2B R3: D.8.r.1.EU.2 Name part - Scientific name"),
    NAME_PART_TRADEMARK_NAME(UiSheetLabelsFromSnowflake_M_Z.NAME_PART_TRADEMARK_NAME__DRUG_VACCINE__PRODUCT_INFORMATION.getLocalizedLabel(),
            "E2B R3: D.8.r.1.EU.3 Name part - Trademark name"),
    NAME_PART_STRENGTH_NAME(UiSheetLabelsFromSnowflake_M_Z.NAME_PART_STRENGTH_NAME__DRUG_VACCINE__PRODUCT_INFORMATION.getLocalizedLabel(),
            "E2B R3: D.8.r.1.EU.4 Name part - Strength name"),
    NAME_PART_FORM_NAME(UiSheetLabelsFromSnowflake_M_Z.NAME_PART_FORM_NAME__DRUG_VACCINE__PRODUCT_INFORMATION.getLocalizedLabel(),
            "E2B R3: D.8.r.1.EU.5 Name part - Form name"),
    NAME_PART_CONTAINER_NAME(UiSheetLabelsFromSnowflake_M_Z.NAME_PART_CONTAINER_NAME__DRUG_VACCINE__PRODUCT_INFORMATION.getLocalizedLabel(),
            "E2B R3: D.8.r.1.EU.6 Name part - Container name"),
    NAME_PART_DEVICE_NAME(UiSheetLabelsFromSnowflake_M_Z.NAME_PART_DEVICE_NAME__DRUG_VACCINE__PRODUCT_INFORMATION.getLocalizedLabel(),
            "E2B R3: D.8.r.1.EU.7 Name part - Device name"),
    NAME_PART_INTENDED_USE_NAME(UiSheetLabelsFromSnowflake_M_Z.NAME_PART_INTENDED_USE_NAME__DRUG_VACCINE__PRODUCT_INFORMATION.getLocalizedLabel(),
            "E2B R3: D.8.r.1.EU.8 Name part - Intended use name"),
    MPID_VERSION_DATE_NUMBER(UiSheetLabelsFromSnowflake_M_Z.MPID_VERSION_DATE_NUMBER__DRUG_DEVICE_VACCINE_COSMETIC__ADDITIONAL_INFORMATION.getLocalizedLabel(),
            "E2B R3: D.8.r.2a MPID Version Date/Number"),
    MPID(UiSheetLabelsFromSnowflake_M_Z.MPID__DRUG_DEVICE_VACCINE_COSMETIC__ADDITIONAL_INFORMATION.getLocalizedLabel(),
            "E2B R3: D.8.r.2b Medicinal Product Identifier (MPID)");

    public final String label;
    public final String tootTip;

}
