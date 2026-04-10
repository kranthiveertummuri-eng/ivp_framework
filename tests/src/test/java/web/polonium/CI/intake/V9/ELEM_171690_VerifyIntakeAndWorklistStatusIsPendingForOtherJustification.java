package web.polonium.CI.intake.V9;

import data.constans.UIErrors;
import data.constans.UIStrings;
import data.dto.ToasterPopupDto;
import data.enums.AppUser;
import data.enums.InterfaceLanguage;
import data.enums.salesforce.SfAppName;
import data.models.caseintake.CaseComponentModel;
import data.models.caseintake.IntakeComponentModel;
import data.picklists.*;
import domain.web.featuresimpl.api.CreateCaseFeature;
import domain.web.featuresimpl.api.CreateIntakeFeature;
import domain.web.featuresimpl.caseintake.CloseActiveSubtabInCIFeature;
import domain.web.featuresimpl.caseintake.intakeitems.*;
import domain.web.featuresimpl.caseintake.listviews.VerifyInvalidJustificationColumnValue;
import domain.web.featuresimpl.caseintake.listviews.VerifyStatusColumnValueFeature;
import domain.web.featuresimpl.chromium.LaunchDuplicateSearchAndSearchCaseByNumberAndClickOnCompareButtonFeature;
import domain.web.featuresimpl.globalheader.VerifyToasterPopupDisplayedFeature;
import domain.web.featuresimpl.salesforce.login.LoginAndSwitchApp_Impl;
import io.qameta.allure.Description;
import io.qameta.allure.TmsLink;
import io.qameta.allure.TmsLinks;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;
import utils.LocalizationUtils;
import utils.RandomUtil;
import utils.TestContext;
import web.salesforce.NoLoginWebTest;

import java.time.LocalDate;
import java.util.Map;

import static data.enums.caseintake.ItemStatus.PENDING;
import static data.enums.caseintake.ItemsCategory.ALL;

public class ELEM_171690_VerifyIntakeAndWorklistStatusIsPendingForOtherJustification extends NoLoginWebTest {
    private IntakeComponentModel intakeModel;
    private CaseComponentModel caseModel;
    private final String justification = RandomUtil.getRandomString();


    @BeforeClass(alwaysRun = true)
    public void beforeClass_ELEM_171690_VerifyIntakeAndWorklistStatusIsPendingForOtherJustification() {

        TestContext.setCurrentLocalization(InterfaceLanguage.JAPANESE);

        intakeModel = IntakeComponentModel.builder()
                .countryOfIncidence(CountrySnowflake.JP.getLabelLocalized())
                .caseCategory(CaseCategorySnowflake.CLINICAL_TRIAL.getLabelLocalized())
                .caseType(CaseTypeSnowflake.SOLICITED.getCode())
                .periodicReportingCaseType(PeriodicReportingCaseTypeSnowflake.CT_SPON.getCode())
                .localReceiptDate(LocalDate.now().minusDays(2))
                .manufacturerReceiptDate(LocalDate.now().minusDays(1))
                .build();
        caseModel = CaseComponentModel.builder()
                .caseOwner(AppUser.CASE_PROCESSING_JAPAN_SUPERVISOR)
                .countryOfIncidence(CountrySnowflake.JP)
                .caseCategory(CaseCategorySnowflake.SPONTANEOUS)
                .caseType(CaseTypeSnowflake.UNSOLICITED)
                .periodicReportingCaseType(PeriodicReportingCaseTypeSnowflake.CT_SPON)
                .businessUnit(BusinessUnit.JP_GBL_BU)
                .build();
    }

    @TmsLinks({@TmsLink("ELEM-171690")})
    @Description("JP | CI | Other | On-Hold | Verify the intake status and worklist status should be pending.")
    @Test(groups = {"ELEM-171690", "V9", "Sanity", "SanityV9", "Formal", "Japan", "Regression"})
    public void ELEM_171690_VerifyIntakeAndWorklistStatusIsPendingForOtherJustification() {
        add(new LoginAndSwitchApp_Impl(AppUser.CASE_INTAKE_JAPAN_SUPERVISOR, SfAppName.CASE_INTAKE)).trigger();
        add(new CreateCaseFeature(caseModel)).trigger();
        add(new CreateIntakeFeature(AppUser.CASE_INTAKE_JAPAN_SUPERVISOR, intakeModel)).trigger();
        add(new NavigateToIntake_Impl(intakeModel.getIntakeId())).trigger();
        add(new VerifyIntakeOnHoldOtherJustificationFeature(justification)).trigger();
        add(new ClickOnRedDotOnIntakeHeaderAndVerifyJustificationFeature(justification)).trigger();
        add(new NavigateToWorkListForIntake(ALL)).trigger();
        add(new VerifyInvalidJustificationColumnValue(Map.of(intakeModel.getIntakeNumber(), justification))).trigger();
        add(new VerifyStatusColumnValueFeature(Map.of(intakeModel.getIntakeNumber(), PENDING.getLabel()))).trigger();
        add(new NavigateToIntake_Impl(intakeModel.getIntakeId())).trigger();
        add(new LaunchDuplicateSearchAndSearchCaseByNumberAndClickOnCompareButtonFeature(caseModel.getCaseNumber(), false)).trigger();
        add(new VerifyToasterPopupDisplayedFeature(ToasterPopupDto.builder().title((LocalizationUtils.translate(UIStrings.ERROR) + "!"))
                .message(LocalizationUtils.translate(UIErrors.YOU_CAN_NOT_PERFORM_THIS_ACTION_WHILE_THE_INTAKE_ITEM_HAS_PENDING_STATUS))
                .build())).trigger();
        add(new CloseActiveSubtabInCIFeature()).trigger();
        add(new ReleaseHoldIntakeFeature(intakeModel.getIntakeNumber())).trigger();

    }
}
