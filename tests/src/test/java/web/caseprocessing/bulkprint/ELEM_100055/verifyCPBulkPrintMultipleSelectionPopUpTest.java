package web.caseprocessing.bulkprint.ELEM_100055;

import domain.web.featuresimpl.caseprocessing.VerifyBulkCasePrintMultiSelectionFeature;
import io.qameta.allure.Description;
import io.qameta.allure.TmsLink;
import io.qameta.allure.TmsLinks;
import data.models.salesforce.UserModel;
import org.testng.annotations.Test;
import repository.user.ConsumerUserDataRepo;
import web.caseintake.CIBaseWebTest;

public class verifyCPBulkPrintMultipleSelectionPopUpTest extends CIBaseWebTest {

    @TmsLinks({@TmsLink("ELEM-100833")})
    @Description("CP Bulk Print || Multiple Selection Pop Ups")
    @Test(groups = {"SanityV7", "CP", "BulkPrint"})
    public void verifyCaseBulkPrintMultipleSelectionPopUp() {
        UserModel cpUser = new ConsumerUserDataRepo().getCPSupervisorUser();
        add(new VerifyBulkCasePrintMultiSelectionFeature(11, false))
                .add(new VerifyBulkCasePrintMultiSelectionFeature(10, true))
                .add(new VerifyBulkCasePrintMultiSelectionFeature(1, true))
                .add(new VerifyBulkCasePrintMultiSelectionFeature(0, false))
                .triggerCP(cpUser);
    }
}
