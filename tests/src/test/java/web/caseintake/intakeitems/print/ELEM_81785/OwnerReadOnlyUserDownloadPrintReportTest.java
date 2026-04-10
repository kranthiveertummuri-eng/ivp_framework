package web.caseintake.intakeitems.print.ELEM_81785;

import data.enums.AppUser;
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

public class OwnerReadOnlyUserDownloadPrintReportTest extends CIBaseWebTest {

    @TmsLinks({@TmsLink("ELEM-84206")})
    @Description("CI | Intake Print | Print report was successfully Generated for the Read Only User")
    @Test
    public void ownerReadOnlyUserDownloadPrintReportTest() {
        InboxComponentModel intake = IntakeItemsHelper.IntakeItem.createIntakeItem();
        add(new GeneratePrintReportFeature(intake, true))
                .add(new VerifyPrintReportNotificationFeature(intake))
                .add(new DownloadPrintReportFeature(intake))
                .trigger(AppUser.GLOBAL_INTAKE_READ_ONLY_USER);
    }
}
