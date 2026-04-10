package domain.web.featuresimpl.utilitybar;

import data.picklists.BusinessUnit;
import domain.web.featuresimpl.Feature;
import domain.web.page_objects_unified.pages.UnifiedPageFactory;

public class VerifySelectedBusinessUnitFeature implements Feature {

    private final BusinessUnit selectedBU;

    public VerifySelectedBusinessUnitFeature(BusinessUnit selectedBU) {
        this.selectedBU = selectedBU;
    }


    @Override
    public void init() {
    }

    @Override
    public void execute() {
        UnifiedPageFactory.getUtilityBarFooter()
                .clickOnSwitchBusinessUnit()
                .verifySelectedBusinessUnits(selectedBU.getName())
                .clickOnSwitchBusinessUnit();
    }
}

