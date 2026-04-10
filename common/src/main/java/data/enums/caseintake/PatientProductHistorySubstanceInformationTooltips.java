package data.enums.caseintake;

import data.constans.UIStrings;
import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor
public enum PatientProductHistorySubstanceInformationTooltips {

    SUBSTANCE_NAME(UIStrings.SUBSTANCE_NAME, "E2B R3: D.8.r.EU.r.1 Substance / Specified Substance Name."),
    STRENGTH(UIStrings.STRENGTH, "E2B R3: D.8.r.EU.r.3a Strength (number) ."),
    STRENGTH_UNIT(UIStrings.STRENGTH_UNIT_WITH_BRACKETS, "E2B R3: D.8.r.EU.r.3b Strength (number) ."),
    SUBSTANCE_TERM_ID_VERSION(UIStrings.SUBSTANCE_TERMID_VERSION, "E2B R3: D.8.r.EU.r.2a Substance/Specified Substance TermID Version Date/Number."),
    SUBSTANCE_TERM_ID(UIStrings.SUBSTANCE_TERMID, "E2B R3: D.8.r.EU.r.2b Substance/Specified Substance TermID.");

    public final String label;
    public final String tootTip;
}
