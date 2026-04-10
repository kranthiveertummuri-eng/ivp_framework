package data.picklists;

import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor
public enum CaseClassificationValues {
    CLINICAL_TRIAL("Clinical Trial"),
    INDIVIDUAL_PATIENT_USE("Individual Patient Use"),
    OTHER_STUDIES("Other Studies"),
    CIRM_CASE("CIRM Case"),
    SAW_NOT_APPLICABLE_TO_DEVICE("SAW not applicable to device"),
    SAE_NOT_APPLICABLE_TO_DRUG("SAE not applicable to drug"),
    DRUG("Drug"),
    COSMETIC_AND_DEVICE("Cosmetic and Device"),
    COSMETIC_AND_DRUG("Cosmetic and Drug"),
    COSMETIC("Cosmetic"),
    DEVICE("Device"),
    DRUG_AND_DEVICE("Drug and Device"),
    SUPPLEMENT("Supplement"),
    SUPPLEMENT_AND_DRUG("Supplement and Drug"),
    HOME_AND_HYGIENE("Home and Hygiene"),
    FSCA("FSCA"),
    FSN("FSN"),
    TRIAGE("Triage"),
    HYGIENE_CLINICAL("Hygiene Clinical"),
    EVIDENCE_GEN_AND_CLINCAL_RES("Evidence Gen. and Clincal Res."),
    MARKET_RESEARCH("Market Research"),
    HOME_USE_TEST("Home Use Test"),
    Central_Location_Test("Central Location Test"),
    OTHER_EXTERNAL_CONSUMER("Other External Consumer"),
    SENSORY_TEST("Sensory Test"),
    INTERNAL_CONSUMER_OR_SENSORY_T("Internal Consumer or Sensory T"),
    IFCN("IFCN"),
    CROSS_BORDER_ECOMMERCE("Cross Border eCommerce"),
    SUPPLEMENT_AND_COSMETIC("Supplement and Cosmetic");

    private String name;
}
