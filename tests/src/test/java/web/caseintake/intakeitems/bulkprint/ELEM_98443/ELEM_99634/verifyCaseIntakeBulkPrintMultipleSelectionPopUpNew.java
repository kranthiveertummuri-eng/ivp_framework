package web.caseintake.intakeitems.bulkprint.ELEM_98443.ELEM_99634;

import data.enums.AppUser;
import domain.web.featuresimpl.caseintake.intakeitems.VerifyBulkPrintFeature;
import io.qameta.allure.Description;
import io.qameta.allure.TmsLink;
import io.qameta.allure.TmsLinks;
import org.testng.annotations.Test;
import web.caseintake.CIBaseWebTest;

public class verifyCaseIntakeBulkPrintMultipleSelectionPopUpNew extends CIBaseWebTest {

    @TmsLinks({@TmsLink("ELEM-99634")})
    @Description("CI Bulk Print || Multiple Selection Pop Ups || Verify Bulk Print Btn Displayed")
    @Test(groups = {"ELEM-99634", "SanityV7", "BulkPrint"})
    public void verifyBulkPrintReportModalWindowNewTest() {
        add(new VerifyBulkPrintFeature(11, false, false, false))
                .add(new VerifyBulkPrintFeature(10, true, true, true))
                .add(new VerifyBulkPrintFeature(1, true, true, true))
                .add(new VerifyBulkPrintFeature(0, false, false, false))
                .trigger(AppUser.CASE_INTAKE_EU_USER1);
    }
}
