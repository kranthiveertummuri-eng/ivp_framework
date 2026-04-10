package web.caseprocessing.print.ELEM_86808;

import domain.web.featuresimpl.caseintake.intakeitems.CreateIntakeManuallyFeature;
import domain.web.featuresimpl.caseintake.intakeitems.CreateNewCaseFromIntakeFeature;
import domain.web.featuresimpl.caseintake.intakeitems.FillPatientComponentFeature;
import domain.web.featuresimpl.caseprocessing.ClosePrintReportWindowFeature;
import domain.web.featuresimpl.caseprocessing.GenerateCasePrintFeature;
import domain.web.featuresimpl.caseprocessing.VerifyCasePrintReportNotificationFeature;
import domain.web.featuresimpl.caseprocessing.VerifyPatientCasePrintPIIReportFeature;
import helpers.DateHelper;
import helpers.SOQLHelpers;
import io.qameta.allure.Description;
import io.qameta.allure.TmsLink;
import io.qameta.allure.TmsLinks;
import data.models.caseintake.InboxComponentModel;
import data.models.caseintake.InitialFollowUpComponentModel;
import data.models.caseintake.PatientComponentModel;
import data.models.salesforce.UserModel;
import org.testng.annotations.Test;
import repository.user.ConsumerUserDataRepo;
import web.caseintake.CIBaseWebTest;

import static data.picklists.CountrySnowflake.US;
import static org.assertj.core.internal.bytebuddy.utility.RandomString.make;
import static org.testng.Assert.assertEquals;

public class VerifyCasePrintPIIReadOnlyUserTest extends CIBaseWebTest {

    private static final String FIRST_NAME = make(5);
    private static final String LAST_NAME = make(5);

    @TmsLinks({@TmsLink("ELEM-87844")})
    @Description("CP | Case Print | 'PII Protected' = Y for US BU ->Read-Only User -> COI of Case = US (Case assigned to the US Global BU) -> " +
            "'Protect Confidentiality' checkbox = TRUE and ENABLED-> Generated Print report has PROTECTED values for PII fields")
    @Test(groups = {"ELEM-87844"})
    public void verifyCasePrintPIIReadOnlyUserTest() {
        assertEquals("Y", SOQLHelpers.getPIIProtectedValueByBU("US Global BU"), "PII protected value was changed!");

        UserModel cpUser = new ConsumerUserDataRepo().getCPReadOnlyUser();
        add(new CreateIntakeManuallyFeature(getCaseModel()))
                .trigger();

        InboxComponentModel intake = getUpdatedIntakeModel();
        add(new FillPatientComponentFeature(intake, getPatientModel()))
                .add(new CreateNewCaseFromIntakeFeature(intake))
                .triggerWithoutLogin();

        InboxComponentModel caseModel = SOQLHelpers.getCaseModelByIntakeId(intake.getId());

        add(new GenerateCasePrintFeature(caseModel, false, true))
                .add(new VerifyCasePrintReportNotificationFeature(caseModel))
                .add(new VerifyPatientCasePrintPIIReportFeature(caseModel, getPatientModel(), true))
                .add(new ClosePrintReportWindowFeature())
                .add(new GenerateCasePrintFeature(caseModel, true, true))
                .add(new VerifyCasePrintReportNotificationFeature(caseModel))
                .add(new VerifyPatientCasePrintPIIReportFeature(caseModel, getPatientModel(), false))
                .triggerCP(cpUser);
    }

    private InitialFollowUpComponentModel getCaseModel() {
        return InitialFollowUpComponentModel.builder()
                .localReceiptDate(DateHelper.getPastDate())
                .centralReceiptDate(DateHelper.getPastDate())
                .countryOfIncidence(US)
                .build();
    }

    private PatientComponentModel getPatientModel() {
        return PatientComponentModel.builder()
                .firstName(FIRST_NAME)
                .lastName(LAST_NAME)
                .build();
    }
}
