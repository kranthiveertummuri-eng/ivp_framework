package data.enums.caseintake;

import data.constans.UIStrings;
import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor
public enum VaccineDosageInformationTooltips {


    START_DATE(UIStrings.START_DATE,
            "E2B R2: B.4.k.12b DRUGSTARTDATE. E2B R3: G.k.4.r.4 Date and Time of Start of Drug."),
    DURATION_OF_DRUG_ADMINISTRATION(UIStrings.DURATION_OF_DRUG_ADMINISTRATION,
            "E2B R2: B.4.k.15a DRUGTREATMENTDURATION. E2B R3: G.k.4.r.6a Duration of Drug Administration (number)."),
    DURATION_OF_DRUG_ADMINISTRATION_UNIT(UIStrings.DURATION_OF_DRUG_ADMINISTRATION_UNIT,
            "E2B R2: B.4.k.15b DRUGTREATMENTDURATIONUNIT. E2B R3: G.k.4.r.6b Duration of Drug Administration (unit)."),
    DOSAGE(UIStrings.DOSAGE,
            "E2B R2: B.4.k.6 DRUGDOSAGETEXT. E2B R3: G.k.4.r.8 Dosage Text."),
    DOSE(UIStrings.DOSE,
            "E2B R2: B.4.k.5.1 DRUGSTRUCTUREDOSAGENUMB. E2B R3: G.k.4.r.1a Dose (number)."),
    DOSE_UNIT(UIStrings.DOSE_UNIT,
            "E2B R2: B.4.k.5.2 DRUGSTRUCTUREDOSAGEUNIT. E2B R3: G.k.4.r.1b Dose (unit)."),
    FREQUENCY(UIStrings.FREQUENCY,
            "E2B R2: B.4.k.5.3 DRUGSEPARATEDOSAGENUMB."),
    ROUTE_OF_ADMINISTRATION(UIStrings.ROUTE_OF_ADMINISTRATION,
            "E2B R2: B.4.k.8 DRUGADMINISTRATIONROUTE. E2B R3: G.k.4.r.10.1 Route of Administration (free text)."),
    PARENT_ROUTE_OF_ADMINISTRATION(UIStrings.PARENT_ROUTE_OF_ADMINISTRATION,
            "E2B R2: B.4.k.9 DRUGPARADMINISTRATION. E2B R3: G.k.4.r.11.1 Parent Route of Administration (free text)."),
    DOSE_NUMBER(UIStrings.DOSE_NUMBER,
            "E2B R3: FDA.G.k.4.r.13 Dose Number is Series"),
    VACCINATION_SITE(UIStrings.VACCINATION_SITE,
            "E2B R3: FDA.G.k.4.r.12 Vaccine Anatomical Approach Site");

    public final String label;
    public final String tootTip;

}
