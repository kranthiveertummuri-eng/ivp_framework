package web.caseintake.intakeitems.print.ELEM_81784;

import domain.web.featuresimpl.caseintake.intakeitems.GeneratePrintReportFeature;
import domain.web.featuresimpl.caseintake.intakeitems.VerifyPrintReportNotificationFeature;
import helpers.IntakeItemsHelper;
import io.qameta.allure.Description;
import io.qameta.allure.TmsLink;
import io.qameta.allure.TmsLinks;
import data.models.caseintake.InboxComponentModel;
import org.testng.annotations.Test;
import web.caseintake.CIBaseWebTest;

public class VerifySuccessfulNotificationPrintFeatureTest extends CIBaseWebTest {

    @TmsLinks({@TmsLink("ELEM-82461")})
    @Description("CI | Print Intake Feature | Intake page layout -> Print report response was successfully accepted by SF WS -> Bell notification displays the successful status")
    @Test
    public void verifySuccessfulNotificationPrintFeatureTest() {
        InboxComponentModel intake = IntakeItemsHelper.IntakeItem.createIntakeItem();

        add(new GeneratePrintReportFeature(intake, true))
                .add(new VerifyPrintReportNotificationFeature(intake))
                .trigger();
    }
}
