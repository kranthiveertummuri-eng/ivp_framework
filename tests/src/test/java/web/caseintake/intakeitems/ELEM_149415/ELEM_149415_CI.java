package web.caseintake.intakeitems.ELEM_149415;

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

public class ELEM_149415_CI extends NoLoginWebTest {

    private final String noCompanyProductSignal = "無効な会社の製品シグナルがありません";
    private final String noDeviceVarLicensed = "デバイス変数が無効です。 認可済み。";
    private final String compoundedNonValid = "無効な複合無効。";
    private final String notValidAEInformation = "Translation Needed";
    private final String other = "その他";
    private final Map<String, String> intakeInvalidReasons = new HashMap<>();
    private IntakeComponentModel intakeModel;

    @BeforeClass(alwaysRun = true)
    public void beforeClass_ELEM_149415_CI() {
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

    @TmsLinks({@TmsLink("ELEM-149415")})
    @Test(groups = {"ELEM-149415", "Japan", "Regression", "Formal", "V7.2"},
            description = "CI | Intake | Invalid Justification - 3 | Verify whether the Invalid Justification Column values displays in Japanese in the Intake Worklist.")
    public void ELEM_149415_CI() {
        add(new LoginAndSwitchApp_Impl(AppUser.CASE_INTAKE_JAPAN_SUPERVISOR, SfAppName.CASE_INTAKE)).trigger();

        add(new VerifySnowflakePicklistValueFeature(InvalidJustificationSnowflake.NO_COMPANY_PRODUCT_SIGNAL, noCompanyProductSignal, String.format("There is no invalid justification %s on UI", noCompanyProductSignal))).trigger();
        add(new CreateIntakeFeature(AppUser.CASE_INTAKE_JAPAN_SUPERVISOR, intakeModel)).trigger();
        add(new NavigateToIntake_Impl(TestContext.getIntakeId())).trigger();
        add(new MarkItemAsInvalidAndSaveChangesFeature(InvalidJustificationSnowflake.NO_COMPANY_PRODUCT_SIGNAL)).trigger();
        add(new VerifyIntakeStatus(LocalizationUtils.translate(INVALID.getCategory()))).trigger();
        intakeInvalidReasons.put(TestContext.getIntakeNumber(), noCompanyProductSignal);

        add(new VerifySnowflakePicklistValueFeature(InvalidJustificationSnowflake.NO_DEVICE_VAR_LICENSED, noDeviceVarLicensed, String.format("There is no invalid justification %s on UI", noDeviceVarLicensed))).trigger();
        add(new CreateIntakeFeature(AppUser.CASE_INTAKE_JAPAN_SUPERVISOR, intakeModel)).trigger();
        add(new NavigateToIntake_Impl(TestContext.getIntakeId())).trigger();
        add(new MarkItemAsInvalidAndSaveChangesFeature(InvalidJustificationSnowflake.NO_DEVICE_VAR_LICENSED)).trigger();
        add(new VerifyIntakeStatus(LocalizationUtils.translate(INVALID.getCategory()))).trigger();
        intakeInvalidReasons.put(TestContext.getIntakeNumber(), noDeviceVarLicensed);

        add(new VerifySnowflakePicklistValueFeature(InvalidJustificationSnowflake.COMPOUNDED_NON_VALID, compoundedNonValid, String.format("There is no invalid justification %s on UI", compoundedNonValid))).trigger();
        add(new CreateIntakeFeature(AppUser.CASE_INTAKE_JAPAN_SUPERVISOR, intakeModel)).trigger();
        add(new NavigateToIntake_Impl(TestContext.getIntakeId())).trigger();
        add(new MarkItemAsInvalidAndSaveChangesFeature(InvalidJustificationSnowflake.COMPOUNDED_NON_VALID)).trigger();
        add(new VerifyIntakeStatus(LocalizationUtils.translate(INVALID.getCategory()))).trigger();
        intakeInvalidReasons.put(TestContext.getIntakeNumber(), compoundedNonValid);

        add(new VerifySnowflakePicklistValueFeature(InvalidJustificationSnowflake.NOT_VALID_AE_INFORMATION, notValidAEInformation, String.format("There is no invalid justification %s on UI", notValidAEInformation))).trigger();
        add(new CreateIntakeFeature(AppUser.CASE_INTAKE_JAPAN_SUPERVISOR, intakeModel)).trigger();
        add(new NavigateToIntake_Impl(TestContext.getIntakeId())).trigger();
        add(new MarkItemAsInvalidAndSaveChangesFeature(InvalidJustificationSnowflake.NOT_VALID_AE_INFORMATION)).trigger();
        add(new VerifyIntakeStatus(LocalizationUtils.translate(INVALID.getCategory()))).trigger();
        intakeInvalidReasons.put(TestContext.getIntakeNumber(), notValidAEInformation);

        add(new VerifySnowflakePicklistValueFeature(InvalidJustificationSnowflake.OTHER, other, String.format("There is no invalid justification %s on UI", other))).trigger();
        add(new CreateIntakeFeature(AppUser.CASE_INTAKE_JAPAN_SUPERVISOR, intakeModel)).trigger();
        add(new NavigateToIntake_Impl(TestContext.getIntakeId())).trigger();
        add(new MarkItemAsInvalidAndSaveChangesFeature(InvalidJustificationSnowflake.OTHER)).trigger();
        add(new VerifyIntakeStatus(LocalizationUtils.translate(INVALID.getCategory()))).trigger();
        intakeInvalidReasons.put(TestContext.getIntakeNumber(), other);

        add(new NavigateToWorkListForIntake(INVALID)).trigger();
        add(new VerifyInvalidJustificationColumnValue(intakeInvalidReasons)).trigger();
    }
}
