package web.caseintake.intakeitems.ELEM_117412;

import data.enums.AppUser;
import data.enums.caseintake.UserType;
import data.models.caseintake.InboxComponentModel;
import domain.web.featuresimpl.japan.caseintake.bulkprint.GenerateIntakeBulkPrintJPFeature;
import domain.web.featuresimpl.japan.caseintake.bulkprint.VerifyBulkPrintBellNotificationTimeJPFeature;
import helpers.SOQLHelpers;
import io.qameta.allure.Description;
import io.qameta.allure.TmsLink;
import io.qameta.allure.TmsLinks;
import org.testng.annotations.Test;
import web.caseintake.CIBaseWebTest;

import java.util.Arrays;
import java.util.List;

public class JapanCIBulkPrintBellNotificationTest extends CIBaseWebTest {

    @TmsLinks(@TmsLink("ELEM-117204"))
    @Description("Japan || CI Bulk Print || Bell Notification")
    @Test(groups = {"Japan", "BulkPrint", "Notifications", "Regression", "Sanity"})
    public void japanCIBulkPrintBellNotificationTest() {
        List<InboxComponentModel> intakes = SOQLHelpers.getLatestIntakesForUser(UserType.JP_USER);
        String intakesItems = intakes.get(0).getIntakeItem() + "," + intakes.get(1).getIntakeItem();
        add(new GenerateIntakeBulkPrintJPFeature(Arrays.asList(intakes.get(0), intakes.get(1)), true))
                .add(new VerifyBulkPrintBellNotificationTimeJPFeature(intakesItems, true, AppUser.GLOBAL_INTAKE_JAPAN_USER_1))
                .trigger(AppUser.GLOBAL_INTAKE_JAPAN_USER_1);
    }
}
