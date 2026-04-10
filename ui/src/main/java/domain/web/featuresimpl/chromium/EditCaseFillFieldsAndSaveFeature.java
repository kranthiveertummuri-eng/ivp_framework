package domain.web.featuresimpl.chromium;

import domain.web.featuresimpl.Feature;
import domain.web.featuresimpl.caseintake.intakeitems.IntakeRecordBaseFeature;
import domain.web.page_objects_unified.pages.UnifiedPageFactory;
import domain.web.pageobjects.pages.AbstractPage;
import domain.web.pageobjects.pages.CaseIntakePageFactory;
import data.models.caseintake.IntakeComponentModel;

import java.util.Objects;

public class EditCaseFillFieldsAndSaveFeature extends IntakeRecordBaseFeature implements Feature {

    private final IntakeComponentModel intakeModel;
    private Boolean toasterWindowCheck;

    public EditCaseFillFieldsAndSaveFeature(IntakeComponentModel intakeModel) {
        this.intakeModel = intakeModel;
    }

    public EditCaseFillFieldsAndSaveFeature(IntakeComponentModel intakeModel, Boolean toasterWindowCheck) {
        this.intakeModel = intakeModel;
        this.toasterWindowCheck = toasterWindowCheck;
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
                .clickOnSaveButtonFullView();

        if(Objects.nonNull(toasterWindowCheck) && toasterWindowCheck)
            verifyNoToasterWindow();
    }

}
