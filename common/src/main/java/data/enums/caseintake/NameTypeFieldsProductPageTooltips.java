package data.enums.caseintake;

import db.labels.UiSheetLabelsFromSnowflake_M_Z;
import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor
public enum NameTypeFieldsProductPageTooltips {


    NAME_PART_INVENTED_NAME(UiSheetLabelsFromSnowflake_M_Z.NAME_PART_INVENTED_NAME__DRUG_VACCINE__PRODUCT_INFORMATION.getLocalizedLabel(),
            "E2B R3: G.k.2.2.EU.1 Name part - Invented name"),
    NAME_PART_SCIENTIFIC_NAME(UiSheetLabelsFromSnowflake_M_Z.NAME_PART_SCIENTIFIC_NAME__DRUG_VACCINE__PRODUCT_INFORMATION.getLocalizedLabel(),
            "E2B R3: G.k.2.2.EU.2 Name part - Scientific name"),
    NAME_PART_TRADEMARK_NAME(UiSheetLabelsFromSnowflake_M_Z.NAME_PART_TRADEMARK_NAME__DRUG_VACCINE__PRODUCT_INFORMATION.getLocalizedLabel(),
            "E2B R3: G.k.2.2.EU.3 Name part - Trademark name"),
    NAME_PART_STRENGTH_NAME(UiSheetLabelsFromSnowflake_M_Z.NAME_PART_STRENGTH_NAME__DRUG_VACCINE__PRODUCT_INFORMATION.getLocalizedLabel(),
            "E2B R3: G.k.2.2.EU.4 Name part - Strength name"),
    NAME_PART_FORM_NAME(UiSheetLabelsFromSnowflake_M_Z.NAME_PART_FORM_NAME__DRUG_VACCINE__PRODUCT_INFORMATION.getLocalizedLabel(),
            "E2B R3: G.k.2.2.EU.5 Name part - Form name"),
    NAME_PART_CONTAINER_NAME(UiSheetLabelsFromSnowflake_M_Z.NAME_PART_CONTAINER_NAME__DRUG_VACCINE__PRODUCT_INFORMATION.getLocalizedLabel(),
            "E2B R3: G.k.2.2.EU.6 Name part - Container name"),
    NAME_PART_DEVICE_NAME(UiSheetLabelsFromSnowflake_M_Z.NAME_PART_DEVICE_NAME__DRUG_VACCINE__PRODUCT_INFORMATION.getLocalizedLabel(),
            "E2B R3: G.k.2.2.EU.7 Name part - Device name"),
    NAME_PART_INTENDED_USE_NAME(UiSheetLabelsFromSnowflake_M_Z.NAME_PART_INTENDED_USE_NAME__DRUG_VACCINE__PRODUCT_INFORMATION.getLocalizedLabel(),
            "E2B R3: G.k.2.2.EU.8 Name part - Intended use name");
  
    public final String label;
    public final String tootTip;

}
