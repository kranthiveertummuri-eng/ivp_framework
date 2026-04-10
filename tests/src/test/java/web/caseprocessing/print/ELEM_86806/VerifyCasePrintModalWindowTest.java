package web.caseprocessing.print.ELEM_86806;

import data.enums.caseprocessing.CaseStage;
import domain.web.featuresimpl.caseprocessing.GenerateCasePrintFeature;
import domain.web.featuresimpl.caseprocessing.VerifyCasePrintOverlayFeature;
import helpers.SOQLHelpers;
import io.qameta.allure.Description;
import io.qameta.allure.TmsLink;
import io.qameta.allure.TmsLinks;
import data.models.caseintake.InboxComponentModel;
import data.models.salesforce.UserModel;
import org.testng.annotations.Test;
import repository.user.ConsumerUserDataRepo;
import web.caseintake.CIBaseWebTest;

public class VerifyCasePrintModalWindowTest extends CIBaseWebTest {

    @TmsLinks({@TmsLink("ELEM-87285"), @TmsLink("ELEM-87261")})
    @Description("CP | Case Print Feature | Case page layout -> Multifunctional button -> 'Print Options' " +
            "Pop-up is displayed -> 'Generate' button clicked -> Print Report generation Request successfully " +
            "sent to MS and Green Toast Message is displayed")
    @Test
    public void verifyCasePrintModalWindowTest() {
        UserModel cpUser = new ConsumerUserDataRepo().getCPSupervisorUser();
        InboxComponentModel caseModel = SOQLHelpers.getCaseByStatusWithStudy(CaseStage.DATA_ENTRY);

        add(new VerifyCasePrintOverlayFeature(caseModel))
                .add(new GenerateCasePrintFeature(caseModel, true, true))
                .triggerCP(cpUser);
    }
}
