package web.polonium.CI.japan.inbox.V9;

import data.constans.UIStrings;
import data.enums.AppUser;
import data.enums.InterfaceLanguage;
import data.enums.caseintake.ItemsCategory;
import data.enums.salesforce.SfAppName;
import data.models.caseintake.CaseComponentModel;
import data.models.caseintake.IntakeComponentModel;
import data.picklists.*;
import domain.web.featuresimpl.api.CreateCaseFeature;
import domain.web.featuresimpl.api.CreateIntakeFeature;
import domain.web.featuresimpl.caseintake.intakeitems.ELEM_169883_VerifyCaseComparisonScreenContainsRelationshipLabelFeature;
import domain.web.featuresimpl.caseintake.intakeitems.NavigateToIntake_Impl;
import domain.web.featuresimpl.caseintake.intakeitems.VerifyIntakeListViewColumnsFeature;
import domain.web.featuresimpl.chromium.LaunchDuplicateSearchAndSearchCaseByNumberAndClickOnCompareButtonFeature;
import domain.web.featuresimpl.chromium.SelectRelationshipStatusAndProvideJustificationFeature;
import domain.web.featuresimpl.salesforce.login.LoginAndSwitchApp_Impl;
import io.qameta.allure.Description;
import io.qameta.allure.TmsLink;
import io.qameta.allure.TmsLinks;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;
import utils.LocalizationUtils;
import utils.TestContext;
import web.salesforce.NoLoginWebTest;

import java.time.LocalDate;
import java.util.Collections;
import java.util.List;

public class ELEM_169883_CI_JP_GeneralVerifyTheJapaneseTranslationIsCorrectlyDisplayedInTheUi5 extends NoLoginWebTest {

    private IntakeComponentModel intakeModel;
    private CaseComponentModel caseModel;

    @BeforeClass(alwaysRun = true)
    public void beforeClass_ELEM_169883_CI() {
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

    @TmsLinks({@TmsLink("ELEM-169883")})
    @Description("General | Verify the Japanese translation is correctly displayed in the UI - 5")
    @Test(groups = {"ELEM-169883", "Japan", "V9", "Formal", "Polonium"})
    public void ELEM_169883_CI_JP_GeneralVerifyTheJapaneseTranslationIsCorrectlyDisplayedInTheUi5() {
        add(new LoginAndSwitchApp_Impl(AppUser.CASE_INTAKE_JAPAN_SUPERVISOR, SfAppName.CASE_INTAKE)).trigger();
        add(new CreateIntakeFeature(AppUser.CASE_INTAKE_JAPAN_SUPERVISOR, intakeModel)).trigger();
        add(new CreateCaseFeature(caseModel)).trigger();

        add(new VerifyIntakeListViewColumnsFeature(ItemsCategory.GENERAL, Collections.singletonList(LocalizationUtils.translate(UIStrings.LOCAL_RECEIPT_DATE)))).trigger();
        add(new VerifyIntakeListViewColumnsFeature(ItemsCategory.INVALID, List.of(LocalizationUtils.translate(UIStrings.INVALID_DATE), LocalizationUtils.translate(UIStrings.INVALID_BY)))).trigger();

        add(new NavigateToIntake_Impl(intakeModel.getIntakeId())).trigger();
        add(new LaunchDuplicateSearchAndSearchCaseByNumberAndClickOnCompareButtonFeature(caseModel.getCaseNumber())).trigger();
        add(new ELEM_169883_VerifyCaseComparisonScreenContainsRelationshipLabelFeature()).trigger();


    }

}
