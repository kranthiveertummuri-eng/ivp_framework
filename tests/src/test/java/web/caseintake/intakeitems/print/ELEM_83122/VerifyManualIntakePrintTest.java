package web.caseintake.intakeitems.print.ELEM_83122;

import data.dto.PrintDto;
import data.enums.AppUser;
import data.enums.caseintake.UserType;
import data.models.caseintake.InboxComponentModel;
import data.models.caseintake.InitialFollowUpComponentModel;
import data.models.caseintake.PatientComponentModel;
import data.picklists.CountrySnowflake;
import domain.web.featuresimpl.caseintake.intakeitems.CreateIntakeManuallyFeature;
import domain.web.featuresimpl.caseintake.intakeitems.FillPatientComponentFeature;
import domain.web.featuresimpl.caseintake.intakeitems.GeneratePrintReportFeature;
import domain.web.featuresimpl.caseintake.intakeitems.VerifyPrintReportNotificationFeature;
import domain.web.featuresimpl.caseprocessing.VerifyDataOnPrintReportFeature;
import helpers.DateHelper;
import helpers.SOQLHelpers;
import io.qameta.allure.Description;
import io.qameta.allure.TmsLink;
import io.qameta.allure.TmsLinks;
import org.assertj.core.internal.bytebuddy.utility.RandomString;
import org.testng.annotations.Test;
import web.caseintake.CIBaseWebTest;

import java.util.ArrayList;
import java.util.List;

import static org.testng.Assert.assertEquals;

public class VerifyManualIntakePrintTest extends CIBaseWebTest {

    private String FIRST_NAME = RandomString.make(5);

    @TmsLinks({@TmsLink("ELEM-84001"), @TmsLink("ELEM-84004")})
    @Description("CI | Intake Print | 'PII Protected' = Y for Global BU -> Source of AE - Global BU (Manual Intake) -> \"Protect Confidentiality\" checkbox = TRUE/FALSE AND enabled -> " +
            "Generated Print report has PROTECTED/ACTUAL values for PII fields")
    @Test(groups = {"ELEM-84001", "ELEM-84004", "SanityV7", "IntakePrint"})
    public void verifyManualIntakePrintTest() {
        add(new CreateIntakeManuallyFeature(getCaseModel())).trigger(AppUser.CASE_INTAKE_EU_USER1);
        InboxComponentModel intake = getUpdatedIntakeModel(UserType.EU_STANDARD_USER);

        add(new FillPatientComponentFeature(intake, getPatientModel()))
                .add(new GeneratePrintReportFeature(intake, true))
                .add(new VerifyPrintReportNotificationFeature(intake))
                .add(new VerifyDataOnPrintReportFeature(getVerifyPrintModel(true)))

                .add(new GeneratePrintReportFeature(intake, false))
                .add(new VerifyPrintReportNotificationFeature(intake))
                .add(new VerifyDataOnPrintReportFeature(getVerifyPrintModel(false)))
                .triggerWithoutLogin();
    }

    private InitialFollowUpComponentModel getCaseModel() {
        return InitialFollowUpComponentModel.builder()
                .countryOfIncidence(CountrySnowflake.US)
                .localReceiptDate(DateHelper.getPastDate())
                .centralReceiptDate(DateHelper.getPastDate())
                .build();
    }

    private PatientComponentModel getPatientModel() {
        return PatientComponentModel.builder()
                .firstName(FIRST_NAME)
                .build();
    }
    private List<PrintDto> getVerifyPrintModel(boolean isProtected) {
        List<PrintDto> model = new ArrayList<>();
        model.add(new PrintDto("Patient > Patient Details", "First Name", isProtected ? "PROTECTED" : FIRST_NAME));
        return model;
    }
}
