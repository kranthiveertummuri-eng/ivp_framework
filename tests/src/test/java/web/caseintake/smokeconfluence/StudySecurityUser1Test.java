package web.caseintake.smokeconfluence;

import data.enums.AppUser;
import data.models.caseintake.InboxComponentModel;
import data.models.caseintake.StudyComponentModel;
import domain.web.featuresimpl.caseintake.inboxrecord.VerifyAccessToIntakeRecord;
import domain.web.featuresimpl.caseintake.intakeitems.FillStudyComponentUsingBrowserFeature;
import domain.web.featuresimpl.salesforce.login.LoginAnotherUserFeature;
import helpers.IntakeItemsHelper;
import io.qameta.allure.Description;
import io.qameta.allure.TmsLink;
import org.testng.annotations.Test;
import web.caseintake.CIBaseWebTest;

public class StudySecurityUser1Test extends CIBaseWebTest {

    @TmsLink("19")
    @Description("SG security: US1 -> US2 -> Supervisor")
    @Test
    public void verifyStudySecurityUser1Test() {
        InboxComponentModel intake = IntakeItemsHelper.IntakeItem.createIntakeItem();
        add(new FillStudyComponentUsingBrowserFeature(intake, getStudyModel(), 0))
                .add(new LoginAnotherUserFeature(AppUser.US_GLOBAL_INTAKE_USER_2))
                .add(new VerifyAccessToIntakeRecord(intake, false))
                .add(new LoginAnotherUserFeature(AppUser.CASE_INTAKE_US_SUPERVISOR))
                .add(new VerifyAccessToIntakeRecord(intake, true))
                .trigger();
    }

    private StudyComponentModel getStudyModel() {
        return StudyComponentModel.builder()
                .protocolId("IVP001")
                .build();
    }
}
