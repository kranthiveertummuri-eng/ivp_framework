package web.caseintake.japan.ELEM_151158;

import data.enums.AppUser;
import data.enums.InterfaceLanguage;
import data.picklists.CaseCategorySnowflake;
import data.picklists.CaseTypeSnowflake;
import data.picklists.CountrySnowflake;
import data.picklists.PeriodicReportingCaseTypeSnowflake;
import domain.web.featuresimpl.api.CreateIntakeFeature;
import domain.web.featuresimpl.caseintake.intakeitems.NavigateToIntake_Impl;
import domain.web.featuresimpl.caseintake.intakeitems.VerifyCaseNarrativeTranslationButtonFeature;
import io.qameta.allure.TmsLink;
import io.qameta.allure.TmsLinks;
import data.models.caseintake.IntakeComponentModel;
import data.models.caseintake.NarrativeCaseCommentsModel;
import org.testng.annotations.Test;
import utils.TestContext;
import web.caseintake.CIBaseWebTest;

import java.time.LocalDate;

public class VerifyTranslationButtonCaseNarrativeCITest extends CIBaseWebTest {

    @TmsLinks({@TmsLink("ELEM-139485")})
    @Test(description = "[U] |Full IVP-True | Case intake-Japan | Case Narrative | Verify translation button ON\\OFF func and CRU operation on multilanguage fields",
            groups = {"ELEM-139485", "Smoke", "Japan"})
    public void verifyTranslationButtonCaseNarrativeCI() {
        TestContext.setCurrentLocalization(InterfaceLanguage.JAPANESE);
        IntakeComponentModel intakeModel = IntakeComponentModel.builder()
                .countryOfIncidence(CountrySnowflake.JP.getLabelLocalized())
                .caseCategory(CaseCategorySnowflake.CLINICAL_TRIAL.getLabelLocalized())
                .caseType(CaseTypeSnowflake.SOLICITED.getCode())
                .periodicReportingCaseType(PeriodicReportingCaseTypeSnowflake.CT_SPON.getCode())
                .localReceiptDate(LocalDate.now().minusDays(2))
                .manufacturerReceiptDate(LocalDate.now().minusDays(1))
                .build();
        NarrativeCaseCommentsModel caseCommentsModel = NarrativeCaseCommentsModel.builder()
                .caseNarrative("Case Narrative Initial")
                .reporterComment("Reporter Comment Initial")
                .senderComment("Sender Comment Initial")
                .analysisOfSimilarEvents("Analysis of Similar Events Initial")
                .narrativeSupplement("Narrative Supplement Initial")
                .companyComments("Company Comments Initial")
                .build();

        add(new CreateIntakeFeature(AppUser.CASE_INTAKE_JAPAN_SUPERVISOR, intakeModel)).triggerWithoutLogin();
        add(new NavigateToIntake_Impl(intakeModel.getIntakeId()))
                .add(new VerifyCaseNarrativeTranslationButtonFeature(caseCommentsModel))
                .trigger(AppUser.CASE_INTAKE_JAPAN_SUPERVISOR);
    }
}
