package web.caseprocessing.print.ELEM_120143;

import data.dto.PrintDto;
import data.models.caseintake.*;
import domain.web.featuresimpl.caseintake.intakeitems.*;
import domain.web.featuresimpl.caseprocessing.GenerateCasePrintFeature;
import domain.web.featuresimpl.caseprocessing.VerifyCasePrintReportNotificationFeature;
import domain.web.featuresimpl.caseprocessing.VerifyCasePrintUnblindingCheckboxFeature;
import domain.web.featuresimpl.caseprocessing.VerifyDataOnPrintReportFeature;
import helpers.DateHelper;
import helpers.SOQLHelpers;
import io.qameta.allure.Description;
import io.qameta.allure.TmsLink;
import io.qameta.allure.TmsLinks;
import data.models.salesforce.UserModel;
import org.testng.annotations.Test;
import repository.user.ConsumerUserDataRepo;
import web.caseintake.CIBaseWebTest;

import java.util.ArrayList;
import java.util.List;

import static data.picklists.CountrySnowflake.US;
import static data.enums.caseintake.ProductEncodingTerms.WONDER_VACCINE_US;
import static data.picklists.ProductIndicatorSnowflake.VACCINE;

public class VerifyManualIntakeResponsiblePhysicianTest extends CIBaseWebTest {


    @TmsLinks({@TmsLink("ELEM-122424")})
    @Description("HCP PII | CI & CP| Print | Reporting / Responsible Physician field should be 'PROTECTED' when case has reporter " +
            "information without HCP Qualification and involves Vaccine product.")
    @Test(groups = {"Regression"})
    public void verifyManualIntakeResponsiblePhysicianTest() {
        UserModel cpUser = new ConsumerUserDataRepo().getCPSupervisorUser();
        add(new CreateIntakeManuallyFeature(getIntakeModel()))
                .trigger();

        InboxComponentModel intake = getUpdatedIntakeModel();

        add(new FillStudyComponentUsingBrowserFeature(intake, getStudyModel(), 0))
                .add(new FillReportersFeature(intake, getReporterModel()))
                .add(new FillProductsComponentFeature(intake, getProductModel()))
                .add(new GeneratePrintReportFeature(intake, true))
                .add(new VerifyPrintReportNotificationFeature(intake))
                .add(new VerifyDataOnPrintReportFeature(getVerifyPrintModel()))
                .add(new CreateNewCaseFromIntakeFeature(intake))
                .triggerWithoutLogin();

        InboxComponentModel caseModel = SOQLHelpers.getCaseModelByIntakeId(intake.getId());
        add(new VerifyCasePrintUnblindingCheckboxFeature(caseModel, false, false, true))
                .add(new GenerateCasePrintFeature(caseModel, true, true))
                .add(new VerifyCasePrintReportNotificationFeature(caseModel))
                .add(new VerifyDataOnPrintReportFeature(getVerifyPrintModel()))
                .triggerCP(cpUser);
    }

    private InitialFollowUpComponentModel getIntakeModel() {
        return InitialFollowUpComponentModel.builder()
                .localReceiptDate(DateHelper.getPastDate())
                .centralReceiptDate(DateHelper.getPastDate())
                .countryOfIncidence(US)
                .build();
    }

    private StudyComponentModel getStudyModel() {
        return StudyComponentModel.builder()
                .protocolId("WNDG002")
                .build();
    }
    private ReportersComponentModel getReporterModel() {
        return ReportersComponentModel.builder()
                .primaryReporter(true)
                .contactCorrespondence("Yes")
                .country(US)
                .firstName("Test")
                .lastName("Validation")
                .middleName("Case")
                .title("Mr")
                .qualification("Consumer")
                .qualificationDetail("Biomedical Engineer")
                .build();
    }
    private ProductComponentModel getProductModel() {
        return ProductComponentModel.builder()
                .productIndicator(VACCINE)
                .productNameAsReported(WONDER_VACCINE_US)
                .responsiblePhysician("Mr Test Case Validation")
                .build();
    }
    private List<PrintDto> getVerifyPrintModel() {
        List<PrintDto> model = new ArrayList<>();
        model.add(new PrintDto("Vaccine > Physician Details - 2", "Physician",  "PROTECTED"));
        model.add(new PrintDto("Reporter - 1", "Primary Reporter",  "true"));
        model.add(new PrintDto("Reporter - 1", "Title / Salutation",  "PROTECTED"));
        model.add(new PrintDto("Reporter - 1", "First Name",  "PROTECTED"));
        model.add(new PrintDto("Reporter - 1", "Middle Name",  "PROTECTED"));
        model.add(new PrintDto("Reporter - 1", "Last Name",  "PROTECTED"));
        return model;
    }
}
