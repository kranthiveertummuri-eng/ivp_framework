package web.caseintake.intakeitems.ELEM_149413;

import data.enums.AppUser;
import data.enums.InterfaceLanguage;
import data.picklists.CaseCategorySnowflake;
import data.picklists.CaseTypeSnowflake;
import data.picklists.CountrySnowflake;
import data.picklists.PeriodicReportingCaseTypeSnowflake;
import data.enums.salesforce.SfAppName;
import data.picklists.InvalidJustificationSnowflake;
import domain.web.featuresimpl.api.CreateIntakeFeature;
import domain.web.featuresimpl.caseintake.intakeitems.MarkItemAsInvalidAndSaveChangesFeature;
import domain.web.featuresimpl.caseintake.intakeitems.NavigateToIntake_Impl;
import domain.web.featuresimpl.caseintake.intakeitems.NavigateToWorkListForIntake;
import domain.web.featuresimpl.caseintake.listviews.VerifyInvalidJustificationColumnValue;
import domain.web.featuresimpl.chromium.VerifyIntakeStatus;
import domain.web.featuresimpl.db.VerifySnowflakePicklistValueFeature;
import domain.web.featuresimpl.salesforce.login.LoginAndSwitchApp_Impl;
import io.qameta.allure.TmsLink;
import io.qameta.allure.TmsLinks;
import data.models.caseintake.IntakeComponentModel;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;
import utils.LocalizationUtils;
import utils.TestContext;
import web.salesforce.NoLoginWebTest;

import java.time.LocalDate;
import java.util.HashMap;
import java.util.Map;

import static data.enums.caseintake.ItemsCategory.INVALID;

public class ELEM_149413_CI extends NoLoginWebTest {

    private final String noReporter = "報告者が無効です";
    private final String noPatient = "無効な患者なし";
    private final String noAuthorLitOnly = "無効な作成者なし";
    private final String noLitMetaAnalysis = "無効な Lit メタ分析";
    private final String noAEwSpecialSituation = "特殊な状況を伴う無効な有害事象なし";
    private final Map<String, String> intakeInvalidReasons = new HashMap<>();
    private IntakeComponentModel intakeModel;

    @BeforeClass(alwaysRun = true)
    public void beforeClass_ELEM_149413_CI() {
        TestContext.setCurrentLocalization(InterfaceLanguage.JAPANESE);

        intakeModel = IntakeComponentModel.builder()
                .countryOfIncidence(CountrySnowflake.JP.getLabelLocalized())
                .caseCategory(CaseCategorySnowflake.CLINICAL_TRIAL.getLabelLocalized())
                .caseType(CaseTypeSnowflake.SOLICITED.getCode())
                .periodicReportingCaseType(PeriodicReportingCaseTypeSnowflake.CT_SPON.getCode())
                .localReceiptDate(LocalDate.now().minusDays(2))
                .manufacturerReceiptDate(LocalDate.now().minusDays(1))
                .build();

    }

    @TmsLinks({@TmsLink("ELEM-149413")})
    @Test(groups = {"ELEM-149413", "Japan", "Regression", "V7.2"},
            description = "CI | Intake | Invalid Justification - 2 | Verify whether the Invalid Justification values displays in Japanese in the Invalid Intake Worklist.")
    public void ELEM_149413_CI() {
        add(new LoginAndSwitchApp_Impl(AppUser.CASE_INTAKE_JAPAN_SUPERVISOR, SfAppName.CASE_INTAKE)).trigger();

        add(new VerifySnowflakePicklistValueFeature(InvalidJustificationSnowflake.NO_REPORTER, noReporter, String.format("There is no invalid justification %s on UI", noReporter))).trigger();
        add(new CreateIntakeFeature(AppUser.CASE_INTAKE_JAPAN_SUPERVISOR, intakeModel)).trigger();
        add(new NavigateToIntake_Impl(TestContext.getIntakeId())).trigger();
        add(new MarkItemAsInvalidAndSaveChangesFeature(InvalidJustificationSnowflake.NO_REPORTER)).trigger();
        add(new VerifyIntakeStatus(LocalizationUtils.translate(INVALID.getCategory()))).trigger();
        intakeInvalidReasons.put(TestContext.getIntakeNumber(), noReporter);

        add(new VerifySnowflakePicklistValueFeature(InvalidJustificationSnowflake.NO_PATIENT, noPatient, String.format("There is no invalid justification %s on UI", noPatient))).trigger();
        add(new CreateIntakeFeature(AppUser.CASE_INTAKE_JAPAN_SUPERVISOR, intakeModel)).trigger();
        add(new NavigateToIntake_Impl(TestContext.getIntakeId())).trigger();
        add(new MarkItemAsInvalidAndSaveChangesFeature(InvalidJustificationSnowflake.NO_PATIENT)).trigger();
        add(new VerifyIntakeStatus(LocalizationUtils.translate(INVALID.getCategory()))).trigger();
        intakeInvalidReasons.put(TestContext.getIntakeNumber(), noPatient);

        add(new VerifySnowflakePicklistValueFeature(InvalidJustificationSnowflake.NO_AUTHOR_LIT_ONLY, noAuthorLitOnly, String.format("There is no invalid justification %s on UI", noAuthorLitOnly))).trigger();
        add(new CreateIntakeFeature(AppUser.CASE_INTAKE_JAPAN_SUPERVISOR, intakeModel)).trigger();
        add(new NavigateToIntake_Impl(TestContext.getIntakeId())).trigger();
        add(new MarkItemAsInvalidAndSaveChangesFeature(InvalidJustificationSnowflake.NO_AUTHOR_LIT_ONLY)).trigger();
        add(new VerifyIntakeStatus(LocalizationUtils.translate(INVALID.getCategory()))).trigger();
        intakeInvalidReasons.put(TestContext.getIntakeNumber(), noAuthorLitOnly);

        add(new VerifySnowflakePicklistValueFeature(InvalidJustificationSnowflake.NO_LIT_META_ANALYSIS, noLitMetaAnalysis, String.format("There is no invalid justification %s on UI", noLitMetaAnalysis))).trigger();
        add(new CreateIntakeFeature(AppUser.CASE_INTAKE_JAPAN_SUPERVISOR, intakeModel)).trigger();
        add(new NavigateToIntake_Impl(TestContext.getIntakeId())).trigger();
        add(new MarkItemAsInvalidAndSaveChangesFeature(InvalidJustificationSnowflake.NO_LIT_META_ANALYSIS)).trigger();
        add(new VerifyIntakeStatus(LocalizationUtils.translate(INVALID.getCategory()))).trigger();
        intakeInvalidReasons.put(TestContext.getIntakeNumber(), noLitMetaAnalysis);

        add(new VerifySnowflakePicklistValueFeature(InvalidJustificationSnowflake.NO_AE_W_SPECIAL_SITUATION, noAEwSpecialSituation, String.format("There is no invalid justification %s on UI", noAEwSpecialSituation))).trigger();
        add(new CreateIntakeFeature(AppUser.CASE_INTAKE_JAPAN_SUPERVISOR, intakeModel)).trigger();
        add(new NavigateToIntake_Impl(TestContext.getIntakeId())).trigger();
        add(new MarkItemAsInvalidAndSaveChangesFeature(InvalidJustificationSnowflake.NO_AE_W_SPECIAL_SITUATION)).trigger();
        add(new VerifyIntakeStatus(LocalizationUtils.translate(INVALID.getCategory()))).trigger();
        intakeInvalidReasons.put(TestContext.getIntakeNumber(), noAEwSpecialSituation);

        add(new NavigateToWorkListForIntake(INVALID)).trigger();
        add(new VerifyInvalidJustificationColumnValue(intakeInvalidReasons)).trigger();
    }
}
