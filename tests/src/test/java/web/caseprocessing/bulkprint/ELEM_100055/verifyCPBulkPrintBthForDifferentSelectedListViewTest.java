package web.caseprocessing.bulkprint.ELEM_100055;

import domain.web.featuresimpl.caseprocessing.VerifyBulkCasePrintBtnForDifferentListViewFeature;
import io.qameta.allure.Description;
import io.qameta.allure.TmsLink;
import io.qameta.allure.TmsLinks;
import data.models.salesforce.UserModel;
import org.testng.annotations.Test;
import repository.user.ConsumerUserDataRepo;
import web.caseintake.CIBaseWebTest;

public class verifyCPBulkPrintBthForDifferentSelectedListViewTest extends CIBaseWebTest {

    @TmsLinks({@TmsLink("ELEM-100232")})
    @Description("CP Bulk Print || The Bulk Print button availability")
    @Test(groups = {"ELEM-100232", "Sanity", "SanityV7", "CP", "BulkPrint"})
    public void verifyCPBulkPrintBtnForListViews() {
        UserModel cpAdminUser = new ConsumerUserDataRepo().getCPSupervisorUser();
        add(new VerifyBulkCasePrintBtnForDifferentListViewFeature(false, true))
                .triggerCP(cpAdminUser);
    }
}
