package web.actinium.v_7_2;

import data.constans.UIStrings;
import data.enums.AppUser;
import data.enums.InterfaceLanguage;
import data.sobjectfields.CaseFields;
import data.sobjectfields.IntakeFields;
import data.picklists.CountrySnowflake;
import domain.web.featuresimpl.chromium.*;
import io.qameta.allure.TmsLink;
import io.qameta.allure.TmsLinks;
import data.models.caseintake.IntakeComponentModel;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;
import utils.LocalizationUtils;
import utils.TestContext;
import web.caseintake.CIBaseWebTest;

import java.time.LocalDate;
import java.util.Map;

@Listeners(utils.TestListener.class)
public class ELEM_124886_Verify_Japan_DVCs_for_Case_overview_which_prevalent_for_both_CI_and_CP extends CIBaseWebTest {

    private final IntakeComponentModel intakeModelWithLrdAndCrdOnly() {
        return IntakeComponentModel.builder()
                .localReceiptDate(LocalDate.now().minusDays(1))
                .centralReceiptDate(LocalDate.now().minusDays(1))
                .build();
    }

    private final IntakeComponentModel intakeModelWithCoiOnly() {
        return IntakeComponentModel.builder()
                .countryOfIncidence(CountrySnowflake.JP.getLabelLocalized())
                .build();
    }

    private final IntakeComponentModel intakeModelWithEmptyCoiOnly() {
        return IntakeComponentModel.builder()
                .countryOfIncidence("")
                .build();
    }

    private final Map<String, String> fieldLabelsAndExpectedWarnings() {
        return Map.of(
                LocalizationUtils.translate(IntakeFields.CASE_TYPE.getLabel()), LocalizationUtils.translate(UIStrings.CASE_TYPE_IS_MISSING),
                LocalizationUtils.translate(IntakeFields.CASE_CATEGORY.getLabel()), LocalizationUtils.translate(UIStrings.CASE_CATEGORY_IS_MISSING)
        );
    }

    private final Map<String, String> fieldLabelsAndExpectedErrors() {
        return Map.of(
                LocalizationUtils.translate(CaseFields.COUNTRY_OF_INCIDENCE_ID.getLabel()), LocalizationUtils.translate(UIStrings.COUNTRY_OF_INCIDENCE_IS_MISSING)
        );
    }

    @TmsLinks({@TmsLink("ELEM-124886")})
    @Test(description = "V7 | Verify Japan DVCs for Case overview which prevalent for both CI and CP",
            groups = {"ELEM-124886", "Smoke", "Formal", "Japan","Actinium_Smoke"})
    public void ELEM_124886_Verify_Japan_DVCs_for_Case_overview_which_prevalent_for_both_CI_and_CP() {
        TestContext.setCurrentLocalization(InterfaceLanguage.JAPANESE);
        add(new CreateIntakeFeature(intakeModelWithLrdAndCrdOnly())).trigger(AppUser.CASE_INTAKE_JAPAN_SUPERVISOR);
        add(new VerifyWarningsForFieldsOnCaseFullViewPageFeature(fieldLabelsAndExpectedWarnings())).triggerWithoutLogin();
        add(new VerifyErrorsForFieldsOnCaseFullViewPageFeature(fieldLabelsAndExpectedErrors())).triggerWithoutLogin();
        add(new EditCaseFillFieldsAndSaveFeature(intakeModelWithCoiOnly())).triggerWithoutLogin();

        // commenting out as below steps as scope as on 24-01-2024 is for only CI mode

        /* add(new CreateCaseFromIntakeWithProceedAnywayFeature(AppUser.CASE_PROCESSING_JAPAN_SUPERVISOR)).triggerWithoutLogin();
        add(new ChangeCaseOwnerFeature(TestContext.getCaseId(), AppUser.CASE_PROCESSING_JAPAN_SUPERVISOR)).triggerWithoutLogin();
        add(new LoginAnotherUserFeature(AppUser.CASE_PROCESSING_JAPAN_SUPERVISOR)).triggerWithoutLogin();
        add(new OpenCaseProcessingAppAndOpenCaseByIdFeature(TestContext.getCaseId())).triggerWithoutLogin();
        add(new VerifyWarningsForFieldsOnCaseFullViewPageFeature(fieldLabelsAndExpectedWarnings())).triggerWithoutLogin();
        add(new EditCaseFillFieldsAndSaveFeature(intakeModelWithEmptyCoiOnly())).triggerWithoutLogin();
        add(new VerifyErrorsForFieldsOnCaseFullViewPageFeature(fieldLabelsAndExpectedErrors())).triggerWithoutLogin();
   */
    }

}
