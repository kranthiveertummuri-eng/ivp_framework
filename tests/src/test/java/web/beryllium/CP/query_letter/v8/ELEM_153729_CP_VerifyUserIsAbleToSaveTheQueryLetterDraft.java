package web.beryllium.CP.query_letter.v8;

import data.dto.QueryLetterWidgetDto;
import data.enums.AppUser;
import data.enums.salesforce.SfAppName;
import data.models.caseintake.CaseComponentModel;
import data.models.caseintake.QueryLetterComponentModel;
import data.picklists.*;
import domain.web.featuresimpl.api.CreateCaseFeature;
import domain.web.featuresimpl.caseintake.queryletter.SaveQueryLetterAndCloseQueryLetterTabFeature;
import domain.web.featuresimpl.caseintake.queryletter.VerifyQueryLetterDetailsInQlWidgetFeature;
import domain.web.featuresimpl.caseprocessing.NavigateToCase;
import domain.web.featuresimpl.salesforce.login.LoginAndSwitchApp_Impl;
import domain.web.pageobjects.pages.APIPageFactory;
import io.qameta.allure.TmsLink;
import io.qameta.allure.TmsLinks;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;
import utils.TestContext;
import web.salesforce.NoLoginWebTest;

public class ELEM_153729_CP_VerifyUserIsAbleToSaveTheQueryLetterDraft extends NoLoginWebTest {
    private final int queryLetterId = 1;
    private CaseComponentModel caseModel;
    private QueryLetterComponentModel queryLetterModel;
    private QueryLetterWidgetDto queryLetterWidgetDto;

    @BeforeClass(alwaysRun = true)
    public void beforeClass_ELEM_153729_CI() {

        caseModel = CaseComponentModel.builder()
                .caseOwner(AppUser.CASE_PROCESSING_SUPERVISOR)
                .countryOfIncidence(CountrySnowflake.US)
                .caseCategory(CaseCategorySnowflake.SPONTANEOUS)
                .caseType(CaseTypeSnowflake.SOLICITED)
                .businessUnit(BusinessUnit.BU_US_GBL)
                .periodicReportingCaseType(PeriodicReportingCaseTypeSnowflake.CT_SPON)
                .build();
    }


    @TmsLinks({@TmsLink("ELEM-153729")})
    @Test(groups = {"Beryllium", "ELEM-153729", "English", "Formal", "Smoke", "V8"},
            alwaysRun = true, description = "CP | Query letter | Verify user is able to save the query letter draft")
    public void ELEM153729_CP() {
        queryLetterModel = QueryLetterComponentModel.builder()
                .from(APIPageFactory.getUserQuery().getUserEmail(AppUser.CASE_PROCESSING_SUPERVISOR))
                .build();
        queryLetterWidgetDto = QueryLetterWidgetDto.builder()
                .letterId(queryLetterId)
                .status(QueryLetterStatusSnowflake.DRAFT.getLabelLocalized())
                .build();
        add(new LoginAndSwitchApp_Impl(AppUser.CASE_PROCESSING_SUPERVISOR, SfAppName.CASE_PROCESSING)).trigger();
        add(new CreateCaseFeature(caseModel)).trigger();
        add(new NavigateToCase(TestContext.getCaseId())).trigger();
        add(new SaveQueryLetterAndCloseQueryLetterTabFeature(queryLetterModel)).trigger();
        add(new VerifyQueryLetterDetailsInQlWidgetFeature(queryLetterWidgetDto)).trigger();
    }
}
