package web.caseintake.intakeitems.bulkprint.ELEM_90061;

import data.enums.AppUser;
import data.models.caseintake.InboxComponentModel;
import domain.web.featuresimpl.caseintake.intakeitems.VerifyBulkPrintBellNotificationTime;
import domain.web.featuresimpl.caseintake.intakeitems.VerifyBulkPrintPDFTimestamp;
import domain.web.featuresimpl.caseintake.intakeitems.verifyGenerateIntakeBulkPrintFeature;
import helpers.IntakeItemsHelper;
import io.qameta.allure.Description;
import io.qameta.allure.TmsLink;
import io.qameta.allure.TmsLinks;
import org.testng.annotations.Test;
import web.caseintake.CIBaseWebTest;

import java.util.Arrays;

public class CIBulkPrintTimestampOnBellNotificationTest extends CIBaseWebTest {

    @TmsLinks(@TmsLink("ELEM-102087"))
    @Description("Verify CI Bulk print timestamp in print bell notification is local user time zone")
    @Test
    public void verifyCIBulkPrintTimestampInPrintBellNotificationIsLocalUserTimeZone() {
        InboxComponentModel intakeItemOne = IntakeItemsHelper.IntakeItem.createIntakeItem();
        InboxComponentModel intakeItemTwo = IntakeItemsHelper.IntakeItem.createIntakeItem();
        String intakesItems = intakeItemOne.getIntakeItem() + "," + intakeItemTwo.getIntakeItem();
        add(new verifyGenerateIntakeBulkPrintFeature(Arrays.asList(intakeItemOne, intakeItemTwo), true))
                .add(new VerifyBulkPrintBellNotificationTime(intakesItems, false, AppUser.US_GLOBAL_INTAKE_USER_1))
                .add(new VerifyBulkPrintPDFTimestamp(intakesItems, AppUser.US_GLOBAL_INTAKE_USER_1))
                .trigger(AppUser.US_GLOBAL_INTAKE_USER_1);
    }
}
