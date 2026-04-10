package web.caseintake.intakeitems.bulkprint.ELEM_119380;

import data.enums.AppUser;
import data.models.caseintake.InboxComponentModel;
import domain.web.featuresimpl.caseintake.intakeitems.*;
import helpers.IntakeItemsHelper;
import io.qameta.allure.Description;
import io.qameta.allure.TmsLink;
import io.qameta.allure.TmsLinks;
import org.testng.annotations.Test;
import web.caseintake.CIBaseWebTest;

import java.util.Arrays;

public class VerifyIntakeBulkPrintTimestampOnBellNotificationTest extends CIBaseWebTest {

    @TmsLinks(@TmsLink("ELEM-120196"))
    @Description("CI || US BU || Bell Notification Date Format || Intake Print and Bulk Print")
    @Test(groups = {"Regression"})
    public void verifyIntakeBulkPrintTimestampOnBellNotificationTest() {
        InboxComponentModel intakeItemOne = IntakeItemsHelper.IntakeItem.createIntakeItem();
        InboxComponentModel intakeItemTwo = IntakeItemsHelper.IntakeItem.createIntakeItem();
        String intakesItems = intakeItemOne.getIntakeItem() + "," + intakeItemTwo.getIntakeItem();
        add(new verifyGenerateIntakeBulkPrintFeature(Arrays.asList(intakeItemOne, intakeItemTwo), true))
                .add(new VerifyBulkPrintBellNotificationTime(intakesItems, false, AppUser.US_GLOBAL_INTAKE_USER_1))
                .add(new VerifyBulkPrintPDFTimestamp(intakesItems, AppUser.US_GLOBAL_INTAKE_USER_1))
                .trigger(AppUser.US_GLOBAL_INTAKE_USER_1);

        add(new GeneratePrintReportFeature(intakeItemOne, true))
                .add(new VerifyIntakePrintBellNotificationTimeFeature(intakeItemOne, AppUser.US_GLOBAL_INTAKE_USER_1))
                .triggerWithoutLogin();

        add(new verifyGenerateIntakeBulkPrintFeature(Arrays.asList(intakeItemOne, intakeItemTwo), true))
                .add(new VerifyBulkPrintBellNotificationTime(intakesItems, false, AppUser.PDT_GLOBAL_USER))
                .add(new VerifyBulkPrintPDFTimestamp(intakesItems, AppUser.PDT_GLOBAL_USER))
                .triggerCI(AppUser.PDT_GLOBAL_USER);

        add(new GeneratePrintReportFeature(intakeItemOne, true))
                .add(new VerifyIntakePrintBellNotificationTimeFeature(intakeItemOne, AppUser.PDT_GLOBAL_USER))
                .triggerWithoutLogin();
    }
}