package web.polonium.CI.intake.V9;

import data.constans.UIErrors;
import data.constans.UIStrings;
import data.dto.ToasterPopupDto;
import data.enums.AppUser;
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
import utils.TestContext;
import web.salesforce.NoLoginWebTest;

import java.time.LocalDate;
import java.util.Map;

import static data.enums.caseintake.ItemStatus.PENDING;
import static data.enums.caseintake.ItemsCategory.ALL;
import static data.picklists.CountrySnowflake.US;

public class ELEM_170776_VerifyIntakeAndWorklistStatusIsPendingForFollowUpAwaitedJustification extends NoLoginWebTest {
    private CaseComponentModel caseModel;
    private IntakeComponentModel intakeModel;

    @BeforeClass(alwaysRun = true)
    public void beforeClass_ELEM_170776_VerifyIntakeAndWorklistStatusIsPendingForFollowUpAwaitedJustification() {
        caseModel = CaseComponentModel.builder()
                .caseOwner(AppUser.CASE_PROCESSING_SUPERVISOR)
                .countryOfIncidence(US)
                .caseCategory(CaseCategorySnowflake.SPONTANEOUS)
                .caseType(CaseTypeSnowflake.UNSOLICITED)
                .periodicReportingCaseType(PeriodicReportingCaseTypeSnowflake.CT_SPON)
                .businessUnit(BusinessUnit.BU_US_GBL)
                .build();
        intakeModel = IntakeComponentModel.builder()
                .countryOfIncidence(CountrySnowflake.US.getLabelLocalized())
                .caseCategory(CaseCategorySnowflake.CLINICAL_TRIAL.getLabelLocalized())
                .caseType(CaseTypeSnowflake.SOLICITED.getCode())
                .localReceiptDate(LocalDate.now().minusDays(2))
                .manufacturerReceiptDate(LocalDate.now().minusDays(1))
                .build();
    }

    @TmsLinks({@TmsLink("ELEM-170776")})
    @Description("CI | Follow Up Awaited | On-Hold | Verify the intake status and worklist status should be pending.")
    @Test(groups = {"ELEM-170776", "V9", "FormalV9", "English", "RegressionV9"})
    public void ELEM_170776_VerifyIntakeAndWorklistStatusIsPendingForFollowUpAwaitedJustification() {
        add(new LoginAndSwitchApp_Impl(AppUser.CASE_INTAKE_US_SUPERVISOR, SfAppName.CASE_INTAKE)).trigger();
        add(new CreateCaseFeature(caseModel)).trigger();
        add(new CreateIntakeFeature(AppUser.CASE_INTAKE_US_SUPERVISOR, intakeModel)).trigger();
        add(new NavigateToIntake_Impl(TestContext.getIntakeId())).trigger();
        add(new PutIntakeOnHoldFeature(HoldJustificationSnowflake.FOLLOWUP_AWAITED)).trigger();
        add(new ClickOnRedDotOnIntakeHeaderAndVerifyJustificationFeature(HoldJustificationSnowflake.FOLLOWUP_AWAITED.getLabelLocalized())).trigger();
        add(new NavigateToWorkListForIntake(ALL)).trigger();
        add(new VerifyInvalidJustificationColumnValue(Map.of(intakeModel.getIntakeNumber(), HoldJustificationSnowflake.FOLLOWUP_AWAITED.getLabelLocalized()))).trigger();
        add(new VerifyStatusColumnValueFeature(Map.of(intakeModel.getIntakeNumber(), PENDING.getLabel()))).trigger();
        add(new NavigateToIntake_Impl(intakeModel.getIntakeId())).trigger();
        add(new LaunchDuplicateSearchAndSearchCaseByNumberAndClickOnCompareButtonFeature(caseModel.getCaseNumber(), false)).trigger();
        add(new VerifyToasterPopupDisplayedFeature(ToasterPopupDto.builder().title(UIStrings.ERROR_SMALL + "!")
                .message(UIErrors.YOU_CAN_NOT_PERFORM_THIS_ACTION_WHILE_THE_INTAKE_ITEM_HAS_PENDING_STATUS)
                .build())).trigger();
        add(new CloseActiveSubtabInCIFeature()).trigger();
        add(new ReleaseHoldIntakeFeature(intakeModel.getIntakeNumber())).trigger();
    }
}
