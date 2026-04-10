package domain.web.featuresimpl.chromium;

import domain.web.featuresimpl.Feature;
import domain.web.page_objects_unified.pages.UnifiedPageFactory;
import domain.web.pageobjects.pages.CaseIntakePageFactory;
import domain.web.pageobjects.pages.IntakeItem.IIntakeItemScreen;

public class CreateCaseFromIntakeWithoutProceedAnywayForCIOnlyFeature implements Feature {

    private final IIntakeItemScreen intakeScreenPage = CaseIntakePageFactory.getIntakeScreenPage();

    public CreateCaseFromIntakeWithoutProceedAnywayForCIOnlyFeature() {
    }

    @Override
    public void init() {

    }

    @Override
    public void execute() {
        UnifiedPageFactory.getWrappedGlobalHeader()
                .waitUntilCreateNewCaseMultifunctionalMenuItemExists();
        intakeScreenPage.createCaseFromIntakeWithoutProceedAnywayForCIOnly();
    }
}