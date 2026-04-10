package data.enums.caseintake;

import data.constans.UIStrings;
import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor
public enum ProductIndicationTooltips {


    INDICATION_AS_REPORTED(UIStrings.INDICATION_AS_REPORTED,
            "E2B R3: G.k.7.r.1 Indication as Reported by the Primary Source."),
    INDICATION_MED_DRA_LLT(UIStrings.INDICATION_MED_DRA_LLT,
            "E2B R2: B.4.k.11b DRUGINDICATION. E2B R3: G.k.7.r.2b Indication (MedDRA code).");

    public final String label;
    public final String tootTip;

}
