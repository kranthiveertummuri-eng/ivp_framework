package web.caseintake.intakeitems.print.ELEM_81785;

import domain.web.featuresimpl.caseintake.intakeitems.DownloadPrintReportFeature;
import domain.web.featuresimpl.caseintake.intakeitems.GeneratePrintReportFeature;
import domain.web.featuresimpl.caseintake.intakeitems.VerifyPrintReportNotificationFeature;
import helpers.IntakeItemsHelper;
import io.qameta.allure.Description;
import io.qameta.allure.TmsLink;
import io.qameta.allure.TmsLinks;
import data.models.caseintake.InboxComponentModel;
import org.testng.annotations.Test;
import web.caseintake.CIBaseWebTest;

public class OwnerDownloadPrintReportTest extends CIBaseWebTest {

    @TmsLinks({@TmsLink("ELEM-82711")})
    @Description("CI | Print Intake Feature | Intake page layout -> Print report was successfully accepted-> " +
            "Bell notification displays the successful status -> Click on the notification -> Download generated Report " +
            "and Click on the 'Print report' button")
    @Test(groups = {"ELEM-82711", "Sanity", "SanityV7", "IntakePrint"})
    public void ownerDownloadPrintReportTest() {
        InboxComponentModel intake = IntakeItemsHelper.IntakeItem.createIntakeItem();
        add(new GeneratePrintReportFeature(intake, true))
                .add(new VerifyPrintReportNotificationFeature(intake))
                .add(new DownloadPrintReportFeature(intake))
                .trigger();
    }
}
