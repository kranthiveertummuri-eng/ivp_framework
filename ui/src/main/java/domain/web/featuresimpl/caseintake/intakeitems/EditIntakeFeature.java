package domain.web.featuresimpl.caseintake.intakeitems;

import data.models.caseintake.IntakeComponentModel;
import domain.web.featuresimpl.Feature;
import domain.web.page_objects_unified.pages.UnifiedPageFactory;
import domain.web.pageobjects.pages.CaseIntakePageFactory;

public class EditIntakeFeature implements Feature {

    private final IntakeComponentModel intakeModel;

    public EditIntakeFeature(IntakeComponentModel intakeModel) {
        this.intakeModel = intakeModel;
    }

    @Override
    public void init() {

    }

    @Override
    public void execute() {
        UnifiedPageFactory.getCaseOverviewFullView().clickOnEditButtonFullView();
        UnifiedPageFactory.getCaseOverviewFullViewEdit()
                .fillFields(intakeModel)
                .clickOnSaveButtonFullView();
    }

}
