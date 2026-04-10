package web.caseintake.smokeconfluence;

import data.enums.AppUser;
import data.models.caseintake.InboxComponentModel;
import data.models.caseintake.InitialFollowUpComponentModel;
import data.models.caseintake.StudyComponentModel;
import domain.web.featuresimpl.caseintake.inboxrecord.VerifyAccessToIntakeRecord;
import domain.web.featuresimpl.caseintake.intakeitems.CreateIntakeManuallyFeature;
import domain.web.featuresimpl.caseintake.intakeitems.FillStudyComponentUsingBrowserFeature;
import domain.web.featuresimpl.salesforce.login.LoginAnotherUserFeature;
import helpers.DateHelper;
import io.qameta.allure.Description;
import io.qameta.allure.TmsLink;
import org.testng.annotations.Test;
import web.caseintake.CIBaseWebTest;

public class StudySecurityUser2Test extends CIBaseWebTest {

    @TmsLink("20")
    @Description("SG security: US2 -> US1 -> Supervisor")
    @Test
    public void verifyProductSecurityUser2Test() {
        add(new CreateIntakeManuallyFeature(getInitialModel()))
                .trigger(AppUser.US_GLOBAL_INTAKE_USER_2);

        InboxComponentModel intake = getUpdatedIntakeModel();

        add(new FillStudyComponentUsingBrowserFeature(intake, getStudyModel(), 0))
                .add(new LoginAnotherUserFeature(AppUser.US_GLOBAL_INTAKE_USER_1))
                .add(new VerifyAccessToIntakeRecord(intake, false))
                .add(new LoginAnotherUserFeature(AppUser.CASE_INTAKE_US_SUPERVISOR))
                .add(new VerifyAccessToIntakeRecord(intake, true))
                .triggerWithoutLogin();
    }

    private InitialFollowUpComponentModel getInitialModel() {
        return InitialFollowUpComponentModel.builder()
                .centralReceiptDate(DateHelper.getCurrentDate())
                .localReceiptDate(DateHelper.getCurrentDate())
                .build();
    }

    private StudyComponentModel getStudyModel() {
        return StudyComponentModel.builder()
                .protocolId("IVP003")
                .build();
    }
}
