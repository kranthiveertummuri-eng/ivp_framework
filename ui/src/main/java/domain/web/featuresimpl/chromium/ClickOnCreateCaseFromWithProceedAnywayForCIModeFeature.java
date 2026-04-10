package domain.web.featuresimpl.chromium;

import domain.web.featuresimpl.Feature;
import domain.web.pageobjects.pages.CaseIntakePageFactory;
import domain.web.pageobjects.pages.IntakeItem.IIntakeItemScreen;

public class ClickOnCreateCaseFromWithProceedAnywayForCIModeFeature implements Feature {

    private final IIntakeItemScreen intakeScreenPage = CaseIntakePageFactory.getIntakeScreenPage();

    @Override
    public void init() {
    }

    @Override
    public void execute() {
        intakeScreenPage.createCaseFromIntakeWithProceedAnywayForCIOnly();
    }
}
