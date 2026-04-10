package domain.web.featuresimpl.chromium;

import data.enums.AppUser;
import domain.web.featuresimpl.Feature;
import domain.web.featuresimpl.caseintake.intakeitems.IntakeRecordBaseFeature;
import domain.web.page_objects_unified.pages.UnifiedPageFactory;
import domain.web.pageobjects.pages.CaseIntakePageFactory;
import data.models.caseintake.IntakeComponentModel;
import utils.TestContext;
import utils.wsc.api_query.CaseQuery;

public class CreateIntakeFeature implements Feature {

    private final IntakeComponentModel intakeModel;

    public CreateIntakeFeature(IntakeComponentModel intakeModel) {
        this.intakeModel = intakeModel;
    }

    @Override
    public void init() {

    }

    @Override
    public void execute() {
        UnifiedPageFactory.getWrappedGlobalHeader().closeAllTabs();
        new IntakeRecordBaseFeature().openIntakeItemPage();

        CaseIntakePageFactory.getIntakeCreationPage()
                .fillFields(intakeModel)
                .clickOnIntakeSubmitButton();
        String intakeNumber = CaseIntakePageFactory.getIntakeScreenPage()
                .getIntakeItemNumber();
        TestContext.setIntakeNumber(intakeNumber);
        intakeModel.setIntakeNumber(intakeNumber);
        String intakeId = CaseQuery.getIntakeIdByIntakeNumber(intakeNumber, AppUser.CASE_INTAKE_US_SUPERVISOR);
        TestContext.setIntakeId(intakeId);
        intakeModel.setIntakeId(intakeId);
    }

}
