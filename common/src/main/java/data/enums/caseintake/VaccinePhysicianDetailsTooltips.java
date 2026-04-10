package data.enums.caseintake;

import data.constans.UIStrings;
import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor
public enum VaccinePhysicianDetailsTooltips {

    VACCINATION_FACILITY(UIStrings.VACCINATION_FACILITY, "E2B R3: FDA.G.k.4.r.14 Vaccination Facility Name"),
    VACCINATION_FACILITY_TYPE(UIStrings.VACCINATION_FACILITY_TYPE,"E2B R3: FDA.G.k.4.r.14.8 Vaccination Facility Type"),
    MILITARY_FLAG(UIStrings.MILITARY_FLAG,"E2B R3: FDA.G.k.4.r.14.9 Military Flag");

    public final String label;
    public final String tootTip;

}
