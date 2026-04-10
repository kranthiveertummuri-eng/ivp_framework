package web.caseintake.intakeitems.ELEM_121693;

import data.enums.AppUser;
import data.enums.InterfaceLanguage;
import data.picklists.CountrySnowflake;
import data.picklists.QualificationDetailSnowflake;
import domain.web.featuresimpl.caseintake.intakeitems.CloseSection;
import domain.web.featuresimpl.caseintake.intakeitems.VerifyAddReporterTranslationFeature;
import domain.web.featuresimpl.chromium.CreateCaseFromIntakeWithProceedAnywayFeature;
import domain.web.featuresimpl.chromium.CreateIntakeFeature;
import io.qameta.allure.TmsLink;
import io.qameta.allure.TmsLinks;
import data.models.caseintake.InboxComponentModel;
import data.models.caseintake.IntakeComponentModel;
import data.models.caseintake.ReportersComponentModel;
import org.testng.annotations.Test;
import utils.TestContext;
import web.caseintake.CIBaseWebTest;

import java.time.LocalDate;

import static data.picklists.CountrySnowflake.US;

@TmsLinks({@TmsLink("ELEM-134392"), @TmsLink("ELEM-139459")})
@Test(description = "[U] |Full IVP-True | Case Processing-Japan | Reporter section | Verify translation button ON\\OFF func and CRU operation on multilanguage fields",
        groups = {"ELEM-134392", "SmokeV7", "ELEM-139459" , "Japan"})
public class ELEM_134392_VerifyReporterSectionTranslationButtonTest extends CIBaseWebTest {
    public void eLEM_134392_VerifyReporterSectionTranslationButtonTest() {
        TestContext.setCurrentLocalization(InterfaceLanguage.JAPANESE);
        add(new CreateIntakeFeature(intakeModel())).trigger(AppUser.CASE_INTAKE_JAPAN_SUPERVISOR);
        add(new VerifyAddReporterTranslationFeature(false, getReporterModel())).triggerWithoutLogin();
        add(new CloseSection(getIntakeModel())).triggerWithoutLogin();
        add(new CreateCaseFromIntakeWithProceedAnywayFeature(AppUser.CASE_PROCESSING_JAPAN_SUPERVISOR)).triggerWithoutLogin();
//Commenting the below steps as we have to implement CI only code as of now. Will uncomment when we have to run cp code
//        add(new ChangeCaseOwnerFeature(TestContext.getCaseId(), AppUser.CASE_PROCESSING_JAPAN_SUPERVISOR)).triggerWithoutLogin();
//        add(new LoginAnotherUserFeature(AppUser.CASE_PROCESSING_JAPAN_SUPERVISOR)).triggerWithoutLogin();
//        add(new OpenCaseProcessingAppAndOpenCaseByIdFeature(TestContext.getCaseId())).triggerWithoutLogin();
//        add(new VerifyAddReporterTranslationFeature(true, getReporterModel())).triggerWithoutLogin();
//        add(new VerifyEditReporterTranslationFeature(true, getReporterModel(), getReporterModelTranslation())).triggerWithoutLogin();
}
    private final IntakeComponentModel intakeModel() {
        return IntakeComponentModel.builder()
                .localReceiptDate(LocalDate.now().minusDays(1))
                .centralReceiptDate(LocalDate.now().minusDays(1))
                .countryOfIncidence(CountrySnowflake.JP.getLabelLocalized())
                .build();
    }
    private ReportersComponentModel getReporterModel() {
        return ReportersComponentModel.builder()
                .primaryReporter(true)
                .country(US)
                .firstName("Japan")
                .middleName("Test")
                .lastName("Case")
                .title("Mr")
                .qualification(QualificationDetailSnowflake.UNKNOWN.getLabelLocalized())
                .qualificationDetail(QualificationDetailSnowflake.UNKNOWN.getLabelLocalized())
                .build();
    }
    private ReportersComponentModel getReporterModelTranslation() {
        return ReportersComponentModel.builder()
                .firstName("TranslationFirstName")
                .middleName("TranslationMiddleName")
                .lastName("TranslationLastName")
                .department("TranslationDepartment")
                .organisation("TranslationOrganisation")
                .build();
    }
    private InboxComponentModel getIntakeModel(){
        return InboxComponentModel.builder()
                .id(TestContext.getIntakeId())
                .intakeItem(TestContext.getIntakeNumber()).build();
    }
}
