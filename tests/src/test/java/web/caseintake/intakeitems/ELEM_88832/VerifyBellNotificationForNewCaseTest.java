package web.caseintake.intakeitems.ELEM_88832;

import domain.web.featuresimpl.caseintake.intakeitems.CreateIntakeManuallyFeature;
import domain.web.featuresimpl.caseintake.intakeitems.CreateNewCaseFromIntakeFeature;
import domain.web.featuresimpl.caseintake.intakeitems.VerifyBellNotificationFeature;
import helpers.DateHelper;
import helpers.SOQLHelpers;
import io.qameta.allure.Description;
import io.qameta.allure.TmsLink;
import io.qameta.allure.TmsLinks;
import data.models.caseintake.InboxComponentModel;
import data.models.caseintake.InitialFollowUpComponentModel;
import org.testng.annotations.Test;
import web.caseintake.CIBaseWebTest;

import static data.picklists.CountrySnowflake.US;

public class VerifyBellNotificationForNewCaseTest extends CIBaseWebTest {

    @TmsLinks({@TmsLink("ELEM-91593")})
    @Description("Full IVP mode | Intake record with Status = \"In progress\" -> New Case Created ->" +
            " Bell Notification is displayed with the appropriate details")
    @Test
    public void verifyBellNotificationForNewCaseTest() {
        add(new CreateIntakeManuallyFeature(getCaseModel())).trigger();
        InboxComponentModel intake = getUpdatedIntakeModel();

        add(new CreateNewCaseFromIntakeFeature(intake)).triggerWithoutLogin();
        String notificationMessage = String.format("New Case %s from %s has been successfully created as per your request.",
                SOQLHelpers.getCaseModelByIntakeId(intake.getId()).getCaseNumber(), intake.getIntakeItem());

        add(new VerifyBellNotificationFeature(intake, notificationMessage))
                .triggerWithoutLogin();
    }

    private InitialFollowUpComponentModel getCaseModel() {
        return InitialFollowUpComponentModel.builder()
                .localReceiptDate(DateHelper.getPastDate())
                .centralReceiptDate(DateHelper.getPastDate())
                .countryOfIncidence(US)
                .build();
    }
}
