package domain.web.featuresimpl.utilitybar;

import data.picklists.BusinessUnit;
import domain.web.featuresimpl.Feature;
import domain.web.page_objects_unified.pages.UnifiedPageFactory;
import domain.web.pageobjects.pages.caseprocessing.caserecordpage.CaseItemRecordBasePage;

public class SwitchBusinessUnitFeature extends CaseItemRecordBasePage implements Feature {

    private final BusinessUnit targetBU;

    public SwitchBusinessUnitFeature(BusinessUnit targetBU) {
        this.targetBU = targetBU;
    }

    @Override
    public void init() {
    }

    @Override
    public void execute() {

        UnifiedPageFactory.getUtilityBarFooter()
                .switchBusinessUnit(targetBU.getName());
    }
}

