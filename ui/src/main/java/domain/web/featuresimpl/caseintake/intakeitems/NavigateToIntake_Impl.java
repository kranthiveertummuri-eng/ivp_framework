package domain.web.featuresimpl.caseintake.intakeitems;

import domain.web.featuresimpl.Feature;
import domain.web.pageobjects.pages.CaseIntakePageFactory;
import lombok.extern.java.Log;
import utils.TestContext;

@Log
public class NavigateToIntake_Impl implements Feature {

    private final String intakeId;

    public NavigateToIntake_Impl(String intakeId) {
        this.intakeId = intakeId;
    }

    @Override
    public void init() {
    }

    @Override
    public void execute() {

        CaseIntakePageFactory.getWrappedGlobalHeader()
                .closeAllTabs()
                .navigateToIntakeById(intakeId)
                .waitUntilLoaded();
    }

}