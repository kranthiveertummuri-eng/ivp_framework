package domain.web.featuresimpl.caseintake.intakeitems;

import domain.web.featuresimpl.Feature;
import domain.web.page_objects_unified.pages.UnifiedPageFactory;
import domain.web.pageobjects.pages.APIPageFactory;
import utils.TestContext;

public class NavigateToIntakeAndAssignToSelfItemFeature extends IntakeRecordBaseFeature implements Feature {

    private final String intakeId;

    public NavigateToIntakeAndAssignToSelfItemFeature(String intakeId) {
        this.intakeId = intakeId;
    }

    @Override
    public void init() {
    }

    @Override
    public void execute() {
        APIPageFactory.getAPIUpdate()
                .changeIntakeOwner(intakeId, TestContext.getAppUser());
        UnifiedPageFactory.getWrappedGlobalHeader()
                .closeAllTabs();
        UnifiedPageFactory.getWrappedGlobalHeader()
                .navigateToIntakeById(intakeId);
    }
}