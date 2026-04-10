package web.caseintake.intakeitems.bulkprint.ELEM_98443.ELEM_99608;

import domain.web.featuresimpl.caseintake.intakeitems.VerifyBulkPrintBtnForDifferentListViewFeature;
import io.qameta.allure.Description;
import io.qameta.allure.TmsLink;
import io.qameta.allure.TmsLinks;
import org.testng.annotations.Test;
import web.caseintake.CIBaseWebTest;

public class verifyBulkPrintBthForDifferentSelectedListViewTest extends CIBaseWebTest {

    @TmsLinks({@TmsLink("ELEM-99608")})
    @Description("Verify bulk print button availability for different selected list view")
    @Test(groups = {"ELEM-99608", "SanityV7", "BulkPrint"})
    public void verifyBulkPrintReportModalWindow() {
        add(new VerifyBulkPrintBtnForDifferentListViewFeature(false, true))
                .trigger();
    }
}
