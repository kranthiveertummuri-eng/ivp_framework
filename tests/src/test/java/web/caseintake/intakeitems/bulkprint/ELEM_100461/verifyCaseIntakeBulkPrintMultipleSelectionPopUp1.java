package web.caseintake.intakeitems.bulkprint.ELEM_100461;

import domain.web.featuresimpl.caseintake.intakeitems.VerifyIntakePrintPopupFeature;
import io.qameta.allure.Description;
import io.qameta.allure.TmsLink;
import io.qameta.allure.TmsLinks;
import org.testng.annotations.Test;
import web.caseintake.CIBaseWebTest;

public class verifyCaseIntakeBulkPrintMultipleSelectionPopUp1 extends CIBaseWebTest {
    @TmsLinks({@TmsLink("ELEM-100461")})
    @Description("CI Bulk Print || PDF Report Generation || Protect Confidentiality check box is TRUE")
    @Test
    public void verifyPrintReportModalWindowTest2() {
        add(new VerifyIntakePrintPopupFeature(true, true))
                .trigger();
    }
}
