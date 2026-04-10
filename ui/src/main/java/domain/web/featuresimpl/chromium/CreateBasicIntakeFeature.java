package domain.web.featuresimpl.chromium;

import domain.web.featuresimpl.Feature;
import domain.web.featuresimpl.caseintake.intakeitems.IntakeRecordBaseFeature;
import domain.web.pageobjects.pages.CaseIntakePageFactory;
import utils.TestContext;
import data.enums.AppUser;
import utils.wsc.api_query.CaseQuery;

public class CreateBasicIntakeFeature implements Feature {
    @Override
    public void init() {

    }

    @Override
    public void execute() {
        new IntakeRecordBaseFeature().openIntakeItemPage();
        CaseIntakePageFactory.getIntakeCreationPage()
                .createBasicIntake();
        String intakeNumber = CaseIntakePageFactory.getIntakeScreenPage()
                .getIntakeItemNumber();
        String intakeId = CaseQuery.getIntakeIdByIntakeNumber(intakeNumber, AppUser.CASE_INTAKE_US_SUPERVISOR);
        TestContext.setIntakeId(intakeId);
    }
}
