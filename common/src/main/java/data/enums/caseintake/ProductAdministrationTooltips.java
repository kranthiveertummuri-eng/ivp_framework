package data.enums.caseintake;

import data.constans.UIStrings;
import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor
public enum ProductAdministrationTooltips {


    TIME_BETWEEN_FIRST_DOSE_PRIMARY_EVENT("E2B R2: B.4.k.13.1a DRUGSTARTPERIOD. E2B R3: G.k.9.i.3.1a Time Interval between Beginning of Drug Administration and Start of Reaction / Event (number)"),
    TIME_BETWEEN_FIRST_DOSE_PRIMARY_EVENT_UNIT("E2B R2: B.4.k.13.1b DRUGSTARTPERIODUNIT. E2B R3: G.k.9.i.3.1b Time Interval between Beginning of Drug Administration and Start of Reaction / Event (unit)"),
    TIME_BETWEEN_LAST_DOSE_PRIMARY_EVENT("E2B R2: B.4.k.13.2a DRUGLASTPERIOD. E2B R3: G.k.9.i.3.2a Time Interval between Last Dose of Drug and Start of Reaction / Event (number)"),
    TIME_BETWEEN_LAST_DOSE_PRIMARY_EVENT_UNIT("E2B R2: B.4.k.13.2b DRUGLASTPERIODUNIT. E2B R3: G.k.9.i.3.2b Time Interval between Last Dose of Drug and Start of Reaction / Event (unit)"),
    GESTATION_PERIOD_AT_EXPOSURE("E2B R2: B.4.k.10a REACTIONGESTATIONPERIOD. E2B R3: G.k.6a Gestation Period at Time of Exposure (number)."),
    GESTATION_PERIOD_AT_EXPOSURE_UNIT("E2B R2: B.4.k.10b REACTIONGESTATIONPERIODUNIT. E2B R3: G.k.6b Gestation Period at Time of Exposure (unit).");

   public final String tootTip;

}
