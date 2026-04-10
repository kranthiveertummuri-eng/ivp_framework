package web.caseprocessing.print.ELEM_86808;

import domain.web.featuresimpl.caseprocessing.ClosePrintReportWindowFeature;
import domain.web.featuresimpl.caseprocessing.GenerateCasePrintFeature;
import domain.web.featuresimpl.caseprocessing.VerifyCasePrintReportNotificationFeature;
import domain.web.featuresimpl.caseprocessing.VerifyPatientCasePrintPIIReportFeature;
import helpers.SOQLHelpers;
import io.qameta.allure.Description;
import io.qameta.allure.TmsLink;
import io.qameta.allure.TmsLinks;
import data.models.caseintake.InboxComponentModel;
import data.models.caseintake.PatientComponentModel;
import data.models.salesforce.UserModel;
import org.testng.annotations.Test;
import repository.user.ConsumerUserDataRepo;
import web.caseintake.CIBaseWebTest;

import static org.testng.Assert.assertEquals;

public class VerifyLocalCasePrintFRCountryTest extends CIBaseWebTest {

    @TmsLinks({@TmsLink("ELEM-87294"), @TmsLink("ELEM-87295")})
    @Description("CP | Case Print | 'PII Protected' = N for FR BU -> COI of Case = France -> Case state = Submission->" +
            "Login under user with another BU->'Protect Confidentiality' checkbox = FALSE/FALSE and ENABLED-> " +
            "Generated Print report has PROTECTED/ACTUAL values for PII fields")
    @Test
    public void verifyLocalCasePrintFRCountryTest() {
        assertEquals("Y", SOQLHelpers.getPIIProtectedValueByBU("US Global BU"), "PII protected value was changed!");
        assertEquals("N", SOQLHelpers.getPIIProtectedValueByBU("FR Global BU"), "PII protected value was changed!");

        InboxComponentModel caseModel = SOQLHelpers.getLocalCaseRecordByBU("BU_FR_GBL");
        PatientComponentModel patientModel = SOQLHelpers.getPatientModelByCaseId(caseModel.getId());

        UserModel cpUser = new ConsumerUserDataRepo().getCPSupervisorUser();

        add(new GenerateCasePrintFeature(caseModel, true, true))
                .add(new VerifyCasePrintReportNotificationFeature(caseModel))
                .add(new VerifyPatientCasePrintPIIReportFeature(caseModel, patientModel, false))
                .add(new ClosePrintReportWindowFeature())
                .add(new GenerateCasePrintFeature(caseModel, false, true))
                .add(new VerifyCasePrintReportNotificationFeature(caseModel))
                .add(new VerifyPatientCasePrintPIIReportFeature(caseModel, patientModel, true))
                .triggerCP(cpUser);
    }
}
