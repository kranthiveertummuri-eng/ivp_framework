package web.caseintake.intakeitems.print.ELEM_81785;

import data.enums.AppUser;
import data.enums.caseintake.UserType;
import data.models.caseintake.InboxComponentModel;
import domain.web.featuresimpl.caseintake.intakeitems.DownloadPrintReportFeature;
import domain.web.featuresimpl.caseintake.intakeitems.GeneratePrintReportFeature;
import domain.web.featuresimpl.caseintake.intakeitems.VerifyPrintReportNotificationFeature;
import helpers.IntakeItemsHelper;
import io.qameta.allure.Description;
import io.qameta.allure.TmsLink;
import io.qameta.allure.TmsLinks;
import org.testng.annotations.Test;
import web.caseintake.CIBaseWebTest;

public class NotOwnerDownloadPrintReportTest extends CIBaseWebTest {

    @TmsLinks({@TmsLink("ELEM-84202")})
    @Description("CI | Intake Print | Print report was successfully Generated for the current User (Not owner of Intake)")
    @Test(groups = {"ELEM-84202", "Sanity", "Smoke", "SmokeV7", "IntakePrint", "SanityV7"})
    public void notOwnerDownloadPrintReportTest() {
        InboxComponentModel intake = IntakeItemsHelper.IntakeItem.createIntakeItem(UserType.EU_STANDARD_USER);
        add(new GeneratePrintReportFeature(intake, true))
                .add(new VerifyPrintReportNotificationFeature(intake))
                .add(new DownloadPrintReportFeature(intake))
                .trigger(AppUser.CASE_INTAKE_EU_SUPERVISOR);
    }
}
