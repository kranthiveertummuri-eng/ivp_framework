package web.beryllium.CP.auto_narrative.v_7;

import data.constans.UIStrings;
import data.enums.AppUser;
import data.enums.salesforce.SfAppName;
import data.models.caseintake.CaseComponentModel;
import data.picklists.*;
import domain.web.featuresimpl.api.CreateCaseFeature;
import domain.web.featuresimpl.caseprocessing.NavigateToCase;
import domain.web.featuresimpl.salesforce.login.LoginAndSwitchApp_Impl;
import domain.web.featuresimpl.whole_test.beryllium.auto_narrative.ELEM130178_Impl;
import domain.web.pageobjects.pages.APIPageFactory;
import io.qameta.allure.TmsLink;
import io.qameta.allure.TmsLinks;
import lombok.SneakyThrows;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;
import utils.DateUtil;
import utils.TestContext;
import web.salesforce.NoLoginWebTest;

public class ELEM_130178_CP_VerifyUserIsAbleToReplaceTheNarrativeByClickingOnReplaceButton extends NoLoginWebTest {
    private final String caseNarrativeInitial = "Initial Case Narrative";
    private CaseComponentModel caseModel;

    @BeforeClass(alwaysRun = true)
    public void beforeClass_ELEM_130178_CI() {

        caseModel = CaseComponentModel.builder()
                .caseOwner(AppUser.CASE_PROCESSING_SUPERVISOR)
                .countryOfIncidence(CountrySnowflake.US)
                .caseCategory(CaseCategorySnowflake.CLINICAL_TRIAL)
                .caseType(CaseTypeSnowflake.SOLICITED)
                .periodicReportingCaseType(PeriodicReportingCaseTypeSnowflake.CT_SPON)
                .businessUnit(BusinessUnit.BU_US_GBL)
                .build();
    }

    @TmsLinks({@TmsLink("ELEM-130178")})
    @SneakyThrows
    @Test(groups = {"Beryllium", "ELEM-130178", "English", "Sanity", "V7"},
            alwaysRun = true, description = "CI/CP | Narrative and Case Comment -> Verify user is able to replace the narrative by clicking on Replace button")
    public void ELEM130178_CP() {
        add(new LoginAndSwitchApp_Impl(AppUser.CASE_PROCESSING_SUPERVISOR, SfAppName.CASE_PROCESSING)).trigger();
        add(new CreateCaseFeature(caseModel)).trigger();
        add(new NavigateToCase(caseModel.getCaseId())).trigger();

        String mrd = TestContext.getCaseId() == null ? DateUtil.changeDateFormatOfStringDateValue(APIPageFactory.getCSRVersionQuery().getMRDByIntakeId(TestContext.getIntakeId()), "yyyy-MM-dd", "dd-MMM-yyyy").toUpperCase() :
                DateUtil.changeDateFormatOfStringDateValue(APIPageFactory.getCaseQuery().getMRDByCaseId(caseModel.getCaseId(), AppUser.CASE_PROCESSING_SUPERVISOR), "yyyy-MM-dd", "dd-MMM-yyyy").toUpperCase();

        String caseNarrative = "This clinical trial case "
                + "(" + caseModel.getCaseNumber() + ") received on " + mrd
                + " was reported by a reporter (qualification unknown), and concerned a patient in United States."
                + System.lineSeparator() + System.lineSeparator()
                + "The case concerned a patient of unknown age and gender."
                + System.lineSeparator() + System.lineSeparator()
                + "This case was deemed not serious.";

        add(new ELEM130178_Impl(UIStrings.SPONTANEOUS_NARRATIVE,
                caseNarrativeInitial,
                caseNarrative))
                .trigger();
    }

}
