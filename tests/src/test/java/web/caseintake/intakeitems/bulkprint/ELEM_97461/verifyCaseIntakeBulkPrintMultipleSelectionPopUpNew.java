package web.caseintake.intakeitems.bulkprint.ELEM_97461;

import domain.web.featuresimpl.caseintake.intakeitems.VerifyIntakePrintPopupFeature;
import io.qameta.allure.Description;
import io.qameta.allure.TmsLink;
import io.qameta.allure.TmsLinks;
import org.testng.annotations.Test;
import web.caseintake.CIBaseWebTest;

public class verifyCaseIntakeBulkPrintMultipleSelectionPopUpNew extends CIBaseWebTest {

    @TmsLinks({@TmsLink("ELEM-99634")})
    @Description("Verify bulk print overlay")
    @Test
    public void verifyPrintReportModalWindowTest() {
        add(new VerifyIntakePrintPopupFeature(true, true))
                .trigger();
    }
}
