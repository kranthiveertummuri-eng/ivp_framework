package data.enums.caseintake;

import data.constans.UIStrings;
import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor
public enum BatchInformationTooltips {
    BATCH_LOT_NUMBER(UIStrings.BATCH_LOT_NUMBER, "E2B R2: B.4.k.3 DRUGBATCHNUMB. E2B R3: G.k.4.r.7 Batch / Lot Number.");

    public final String label;
    public final String tootTip;

}
