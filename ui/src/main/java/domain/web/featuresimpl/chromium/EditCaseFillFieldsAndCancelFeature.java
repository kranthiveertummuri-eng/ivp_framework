package domain.web.featuresimpl.chromium;

import data.models.caseintake.IntakeComponentModel;
import domain.web.featuresimpl.Feature;
import domain.web.page_objects_unified.pages.UnifiedPageFactory;
import domain.web.pageobjects.pages.CaseIntakePageFactory;

public class EditCaseFillFieldsAndCancelFeature implements Feature {

    private final IntakeComponentModel intakeModel;

    public EditCaseFillFieldsAndCancelFeature(IntakeComponentModel intakeModel) {
        this.intakeModel = intakeModel;
    }

    @Override
    public void init() {
    }

    @Override
    public void execute() {
        CaseIntakePageFactory.getIntakeScreenPage()
                .clickOnEditButton();

        UnifiedPageFactory.getCaseOverviewFullViewEdit()
                .fillFields(intakeModel)
                .clickOnCancelButtonFullView();

    }

}
