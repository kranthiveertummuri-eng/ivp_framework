package web.promethium.PriorityAssignment.V8;

import data.dto.RecordPageHeaderDto;
import data.enums.AppUser;
import data.enums.salesforce.SfAppName;
import data.models.caseintake.CaseComponentModel;
import data.picklists.BusinessUnit;
import data.picklists.CaseTypeSnowflake;
import data.picklists.CountrySnowflake;
import domain.web.featuresimpl.api.CreateCaseFeature;
import domain.web.featuresimpl.caseprocessing.*;
import domain.web.featuresimpl.salesforce.login.LoginAndSwitchApp_Impl;
import io.qameta.allure.Description;
import io.qameta.allure.TmsLink;
import io.qameta.allure.TmsLinks;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;
import web.salesforce.NoLoginWebTest;

public class ELEM_121355_VerifySolicitedCaseBuChangesBasedOnPriorityDifferenceInCoi extends NoLoginWebTest {

    private CaseComponentModel caseModel;
    private CaseComponentModel caseModelEdit;

    @BeforeClass(alwaysRun = true)
    public void beforeClass_ELEM_121355_CP() {
        caseModel = CaseComponentModel.builder()
                .caseOwner(AppUser.CASE_PROCESSING_SUPERVISOR)
                .countryOfIncidence(CountrySnowflake.US)
                .caseType(CaseTypeSnowflake.SOLICITED)
                .businessUnit(BusinessUnit.BU_US_GBL)
                .build();
        caseModelEdit = CaseComponentModel.builder()
                .countryOfIncidence(CountrySnowflake.FR)
                .build();


    }


    @TmsLinks({@TmsLink("ELEM-121355")})
    @Description("Security | CP | Verify the Solicited Case BU changes based on Priority difference in COI")
    @Test(groups = {"ELEM-121355", "SanityV8", "V8", "Promethium"})
    public void verifySolicitedCaseBuChangesBasedOnPriorityDifferenceInCoi() {
        add(new LoginAndSwitchApp_Impl(AppUser.CASE_PROCESSING_SUPERVISOR, SfAppName.CASE_PROCESSING)).trigger();
        add(new CreateCaseFeature(caseModel)).trigger();
        add(new NavigateToCaseFeature(caseModel.getCaseId())).trigger();
        add(new VerifyCPRecordPageHeaderFields(RecordPageHeaderDto.builder()
                .businessUnit(BusinessUnit.BU_US_GBL.getName()).build())).trigger();
        add(new EditCaseFillAllFieldsAndSaveFeature(caseModelEdit)).trigger();
        add(new RouteCaseFromDataEntryToReview()).trigger();
        add(new VerifyIfCaseIsPresentInAllCasesWorklistFeature(caseModel.getCaseNumber(), false)).trigger();
        add(new LoginAndSwitchApp_Impl(AppUser.CI_CP_EU_GBL_USER, SfAppName.CASE_PROCESSING)).trigger();
        add(new VerifyIfCaseIsPresentInAllCasesWorklistFeature(caseModel.getCaseNumber(), true)).trigger();
        add(new NavigateToCaseFeature(caseModel.getCaseId())).trigger();
        add(new VerifyCPRecordPageHeaderFields(RecordPageHeaderDto.builder()
                .businessUnit(BusinessUnit.BU_EU_GBL.getName()).build())).trigger();
    }
}
