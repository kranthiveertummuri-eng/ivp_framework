package web.caseprocessing.print.ELEM_86808;

import data.enums.AppUser;
import data.enums.caseintake.UserType;
import data.enums.salesforce.SfAppName;
import data.models.caseintake.InboxComponentModel;
import data.models.caseintake.InitialFollowUpComponentModel;
import data.models.caseintake.PatientComponentModel;
import domain.web.featuresimpl.caseintake.intakeitems.CreateIntakeManuallyFeature;
import domain.web.featuresimpl.caseintake.intakeitems.CreateNewCaseFromIntakeFeature;
import domain.web.featuresimpl.caseintake.intakeitems.FillPatientComponentFeature;
import domain.web.featuresimpl.caseprocessing.ClosePrintReportWindowFeature;
import domain.web.featuresimpl.caseprocessing.GenerateCasePrintFeature;
import domain.web.featuresimpl.caseprocessing.VerifyCasePrintReportNotificationFeature;
import domain.web.featuresimpl.caseprocessing.VerifyPatientCasePrintPIIReportFeature;
import domain.web.featuresimpl.salesforce.login.LoginAndSwitchApp_Impl;
import domain.web.featuresimpl.salesforce.login.Logout_Impl;
import helpers.DateHelper;
import helpers.SOQLHelpers;
import io.qameta.allure.Description;
import io.qameta.allure.TmsLink;
import io.qameta.allure.TmsLinks;
import org.testng.annotations.Test;
import web.caseintake.CIBaseWebTest;

import static data.picklists.CountrySnowflake.FR;
import static org.assertj.core.internal.bytebuddy.utility.RandomString.make;
import static org.testng.Assert.assertEquals;

public class VerifyCasePrintFRCountryTest extends CIBaseWebTest {

    private static final String FIRST_NAME = make(5);
    private static final String LAST_NAME = make(5);

    @TmsLinks({@TmsLink("ELEM-87291"), @TmsLink("ELEM-87292")})
    @Description("CP | Case Print | 'PII Protected' = N for FR BU -> COI of Case = France " +
            "(Case assigned to the FR Global BU) -> 'Protect Confidentiality' checkbox = TRUE and ENABLED-> " +
            "Generated Print report has PROTECTED values for PII fields")
    @Test(groups = {"CP", "CasePrint"})
    public void verifyCasePrintFRCountryTest() {
        assertEquals("N", SOQLHelpers.getPIIProtectedValueByBU("FR Global BU"), "PII protected value was changed!");
        add(new CreateIntakeManuallyFeature(getCaseModel()))
                .trigger();

        InboxComponentModel intake = getUpdatedIntakeModel();

        add(new FillPatientComponentFeature(intake, getPatientModel()))
                .add(new CreateNewCaseFromIntakeFeature(intake))
                .triggerWithoutLogin();

        InboxComponentModel caseModel = SOQLHelpers.getCaseModelByIntakeId(intake.getId(), UserType.CP_FR_GLOBAL);

        add(new Logout_Impl())
                .add(new LoginAndSwitchApp_Impl(AppUser.FR_CP_SUPR_USER, SfAppName.CASE_PROCESSING))
                .add(new GenerateCasePrintFeature(caseModel, false, true))
                .add(new VerifyCasePrintReportNotificationFeature(caseModel))
                .add(new VerifyPatientCasePrintPIIReportFeature(caseModel, getPatientModel(), true))
                .add(new ClosePrintReportWindowFeature())
                .add(new GenerateCasePrintFeature(caseModel, true, true))
                .add(new VerifyCasePrintReportNotificationFeature(caseModel))
                .add(new VerifyPatientCasePrintPIIReportFeature(caseModel, getPatientModel(), false))
                .triggerWithoutLogin();
    }

    private InitialFollowUpComponentModel getCaseModel() {
        return InitialFollowUpComponentModel.builder()
                .localReceiptDate(DateHelper.getPastDate())
                .centralReceiptDate(DateHelper.getPastDate())
                .countryOfIncidence(FR)
                .build();
    }

    private PatientComponentModel getPatientModel() {
        return PatientComponentModel.builder()
                .firstName(FIRST_NAME)
                .lastName(LAST_NAME)
                .build();
    }
}
