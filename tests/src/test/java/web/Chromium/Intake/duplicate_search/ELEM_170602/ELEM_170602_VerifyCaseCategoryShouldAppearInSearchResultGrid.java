package web.Chromium.Intake.duplicate_search.ELEM_170602;

import data.constans.UIStrings;
import data.dto.DuplicateSearchResultsDto;
import data.enums.AppUser;
import data.enums.caseintake.DuplicateSearchResultColumns;
import data.enums.salesforce.SfAppName;
import data.models.caseintake.CaseComponentModel;
import data.models.caseintake.IntakeComponentModel;
import data.picklists.*;
import domain.web.featuresimpl.api.CreateCaseFeature;
import domain.web.featuresimpl.api.CreateIntakeFeature;
import domain.web.featuresimpl.caseintake.duplicatesearch.VerifyCaseNumberPresentInSearchResultsFeature;
import domain.web.featuresimpl.caseintake.duplicatesearch.VerifyDuplicateSearchResultGridHaveColumns;
import domain.web.featuresimpl.caseintake.intakeitems.*;
import domain.web.featuresimpl.salesforce.login.LoginAndSwitchApp_Impl;
import io.qameta.allure.Description;
import io.qameta.allure.TmsLink;
import io.qameta.allure.TmsLinks;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;
import utils.TestContext;
import web.salesforce.NoLoginWebTest;

import java.time.LocalDate;
import java.util.List;

import static data.constans.UIStrings.CASE_CATEGORY;
import static data.constans.UIStrings.LOCAL_RECEIPT_DATE;

public class ELEM_170602_VerifyCaseCategoryShouldAppearInSearchResultGrid extends NoLoginWebTest {

    List<String> gridColumnsDisplayed = List.of(DuplicateSearchResultColumns.CASE_CATEGORY.getValue());
    private CaseComponentModel caseModel;
    private IntakeComponentModel intakeModel;

    @BeforeClass(alwaysRun = true)
    public void beforeClass_ELEM_170602_VerifyCaseCategoryShouldAppearInSearchResultGrid() {

        caseModel = CaseComponentModel.builder()
                .caseOwner(AppUser.CASE_PROCESSING_SUPERVISOR)
                .countryOfIncidence(CountrySnowflake.US)
                .caseCategory(CaseCategorySnowflake.SPONTANEOUS)
                .caseType(CaseTypeSnowflake.SOLICITED)
                .periodicReportingCaseType(PeriodicReportingCaseTypeSnowflake.CT_SPON)
                .businessUnit(BusinessUnit.BU_US_GBL)
                .build();

        intakeModel = IntakeComponentModel.builder()
                .countryOfIncidence(CountrySnowflake.US.getLabelLocalized())
                .caseCategory(CaseCategorySnowflake.CLINICAL_TRIAL.getLabelLocalized())
                .caseType(CaseTypeSnowflake.SOLICITED.getCode())
                .periodicReportingCaseType(PeriodicReportingCaseTypeSnowflake.CT_SPON.getCode())
                .localReceiptDate(LocalDate.now().minusDays(2))
                .manufacturerReceiptDate(LocalDate.now().minusDays(1))
                .build();
    }

    @TmsLinks({@TmsLink("ELEM-170602")})
    @Description("Full IVP - True | Duplicate Search | Simple Search | Verify Case Category should appear in search result grid")
    @Test(groups = {"ELEM-170602", "Smoke", "Formal", "Regression", "V9", "Chromium", "English"})
    public void ELEM_170602_VerifyCaseCategoryShouldAppearInSearchResultGrid() {

        add(new LoginAndSwitchApp_Impl(AppUser.CASE_INTAKE_US_SUPERVISOR, SfAppName.CASE_INTAKE)).trigger();
        add(new CreateCaseFeature(caseModel)).trigger();
        add(new CreateIntakeFeature(AppUser.CASE_INTAKE_US_SUPERVISOR, intakeModel)).trigger();
        add(new NavigateToIntake_Impl(intakeModel.getIntakeId())).trigger();
        add(new LaunchDuplicateSearch()).trigger();
        add(new ClickOnSimpleSearchCheckboxAndClearAllButton()).trigger();
        add(new VerifyThatDuplicateSearchScreenAllFieldsAreBlank()).trigger();
        add(new FillCaseNumberOnDuplicateSearchFeature(caseModel.getCaseNumber())).trigger();
        add(new PerformSearchOnDuplicateSearchPageFeature()).trigger();
        add(new VerifyCaseNumberPresentInSearchResultsFeature(caseModel.getCaseNumber())).trigger();
        add(new VerifyDuplicateSearchResultGridHaveColumns(gridColumnsDisplayed)).trigger();
        add(new VerifyResultsOnDuplicateSearchGridFeature(
                DuplicateSearchResultsDto.builder()
                        .caseNumber(TestContext.getCaseNumber())
                        .caseCategory(UIStrings.SPONTANEOUS)
                        .build())).trigger();
        add(new VerifyColumnDisplayedAfterColumnOnDuplicateSearchGridFeature(LOCAL_RECEIPT_DATE, CASE_CATEGORY)).trigger();
    }
}