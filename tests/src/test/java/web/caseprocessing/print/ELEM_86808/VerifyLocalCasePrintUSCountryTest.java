package web.caseprocessing.print.ELEM_86808;

import data.enums.AppUser;
import data.enums.salesforce.SfAppName;
import domain.web.featuresimpl.caseprocessing.VerifyPatientCasePrintPIIReportFeature;
import domain.web.featuresimpl.caseprocessing.GenerateCasePrintFeature;
import domain.web.featuresimpl.caseprocessing.VerifyCasePrintProtectConfidentialityCheckboxFeature;
import domain.web.featuresimpl.caseprocessing.VerifyCasePrintReportNotificationFeature;
import domain.web.featuresimpl.salesforce.login.LoginAndSwitchApp_Impl;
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
import web.salesforce.NoLoginWebTest;

import static org.assertj.core.internal.bytebuddy.utility.RandomString.make;
import static org.testng.Assert.assertEquals;

public class VerifyLocalCasePrintUSCountryTest extends NoLoginWebTest {

    private static final String FIRST_NAME = make(5);
    private static final String LAST_NAME = make(5);

    @TmsLinks({@TmsLink("ELEM-87293")})
    @Description("CP | Case Print | 'PII Protected' = Y for US BU -> COI of Case = US -> Case state = Submission -> " +
            "Login under local user with another BU->'Protect Confidentiality' checkbox = TRUE and DISABLED-> " +
            "Generated Print report has PROTECTED values for PII fields")
    @Test
    public void verifyLocalCasePrintUSCountryTest() {
        assertEquals("Y", SOQLHelpers.getPIIProtectedValueByBU("US Global BU"), "PII protected value was changed!");
        assertEquals("Y", SOQLHelpers.getPIIProtectedValueByBU("DE Global BU"), "PII protected value was changed!");

        InboxComponentModel caseModel = SOQLHelpers.getLocalCaseRecordByBU("BU_US_GBL");
        add(new LoginAndSwitchApp_Impl(AppUser.DE_CP_SUPR_USER, SfAppName.CASE_PROCESSING))
                .add(new VerifyCasePrintProtectConfidentialityCheckboxFeature(caseModel, false, true))
                .add(new GenerateCasePrintFeature(caseModel, true, true))
                .add(new VerifyCasePrintReportNotificationFeature(caseModel))
                .add(new VerifyPatientCasePrintPIIReportFeature(caseModel, getPatientModel(), false))
                .trigger();
    }

    private PatientComponentModel getPatientModel() {
        return PatientComponentModel.builder()
                .firstName(FIRST_NAME)
                .lastName(LAST_NAME)
                .build();
    }
}
