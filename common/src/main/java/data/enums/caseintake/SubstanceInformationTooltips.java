package data.enums.caseintake;

import data.constans.UIStrings;
import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor
public enum SubstanceInformationTooltips {

    SUBSTANCE_NAME(UIStrings.SUBSTANCE_NAME, "E2B R2: B.4.k.2.2 ACTIVESUBSTANCENAME. E2B R3: G.k.2.3.r.1 Substance / Specified Substance Name."),
    STRENGTH(UIStrings.STRENGTH,"E2B R3: G.k.2.3.r.3a Strength (number) ."),
    STRENGTHUNIT(UIStrings.STRENGTH_UNIT_WITH_BRACKETS,"E2B R3: G.k.2.3.r.3b Strength (unit)."),
    SUBSTANCE_TERMID_VERSION(UIStrings.SUBSTANCE_TERMID_VERSION, "E2B R3: G.k.2.3.r.2a Substance/Specified Substance TermID Version Date/Number"),
    SUBSTANCE_TERMID(UIStrings.SUBSTANCE_TERMID, "E2B R3: G.k.2.3.r.2b Substance/Specified Substance TermID");

    public final String label;
    public final String tootTip;

}
