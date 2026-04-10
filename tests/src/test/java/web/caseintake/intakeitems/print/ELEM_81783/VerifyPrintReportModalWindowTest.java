package web.caseintake.intakeitems.print.ELEM_81783;

import domain.web.featuresimpl.caseintake.intakeitems.GeneratePrintReportFeature;
import domain.web.featuresimpl.caseintake.intakeitems.VerifyPrintModalWindowFeature;
import helpers.IntakeItemsHelper;
import io.qameta.allure.Description;
import io.qameta.allure.TmsLink;
import io.qameta.allure.TmsLinks;
import data.models.caseintake.InboxComponentModel;
import org.testng.annotations.Test;
import web.caseintake.CIBaseWebTest;

public class VerifyPrintReportModalWindowTest extends CIBaseWebTest {

    @TmsLinks({@TmsLink("ELEM-82459"), @TmsLink("ELEM-82464"), @TmsLink("ELEM-82466")})
    @Description("The file was uploaded by user to the manually created Intake record")
    @Test
    public void verifyPrintReportModalWindowTest() {
        InboxComponentModel intake = IntakeItemsHelper.IntakeItem.createIntakeItem();
        add(new VerifyPrintModalWindowFeature(intake))
                .add(new GeneratePrintReportFeature(intake, true))
                .trigger();
    }
}
