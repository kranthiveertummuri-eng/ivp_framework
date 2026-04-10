package domain.web.page_objects_unified.overlays;

import java.util.List;

public interface IUtilityBarFooter {

    IUtilityBarFooter clickOnSwitchBusinessUnit();
    IUtilityBarFooter verifySwitchBusinessUnitPresent(boolean isPresent);

    ISwitchBusinessUnitOverlay selectBusinessUnit(String value);

    IUtilityBarFooter verifyAvailableBusinessUnits(List<String> value);

    IUtilityBarFooter verifySelectedBusinessUnits(String value);

    IUtilityBarFooter switchBusinessUnit(String value);
}
