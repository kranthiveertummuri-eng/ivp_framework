package web.caseintake.smoke.studysecurity;

import data.enums.AppUser;
import data.models.caseintake.InboxComponentModel;
import data.models.caseintake.InitialFollowUpComponentModel;
import data.models.caseintake.StudyComponentModel;
import domain.web.featuresimpl.caseintake.intakeitems.CreateIntakeManuallyFeature;
import domain.web.featuresimpl.caseintake.intakeitems.VerifyNotAvailabilityToStudyGroupFeature;
import helpers.DateHelper;
import io.qameta.allure.TmsLink;
import io.qameta.allure.TmsLinks;
import org.testng.annotations.Test;
import web.caseintake.CIBaseWebTest;

public class AvailabilityStudyToUser2Test extends CIBaseWebTest {

    @TmsLinks({@TmsLink("")})
    @Test
    public void verifyAvailabilityStudyToUser2Test() {
        add(new CreateIntakeManuallyFeature(getInitialModel()))
                .trigger(AppUser.US_GLOBAL_INTAKE_USER_2);

        InboxComponentModel intake = getUpdatedIntakeModel();

        add(new VerifyNotAvailabilityToStudyGroupFeature(intake, getStudyModel()))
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
                .protocolId("IVP001")
                .build();
    }
}