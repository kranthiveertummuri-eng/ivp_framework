package web.promethium.PriorityAssignment.V8;

import data.dto.RecordPageHeaderDto;
import data.enums.AppUser;
import data.enums.salesforce.SfAppName;
import data.models.caseintake.CaseComponentModel;
import data.picklists.BusinessUnit;
import data.picklists.CaseCategorySnowflake;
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

public class ELEM_139092_VerifyToastMessageWhileRoutingDEtoMR extends NoLoginWebTest {

    private CaseComponentModel caseModel;
    private CaseComponentModel caseModelEdit;

    @BeforeClass(alwaysRun = true)
    public void beforeClass_ELEM_139092_CP() {
        caseModel = CaseComponentModel.builder()
                .caseOwner(AppUser.CI_CP_EU_GBL_USER)
                .countryOfIncidence(CountrySnowflake.DE)
                .caseType(CaseTypeSnowflake.SOLICITED)
                .caseCategory(CaseCategorySnowflake.CLINICAL_TRIAL)
                .businessUnit(BusinessUnit.BU_EU_GBL)
                .build();
    }


    @TmsLinks({@TmsLink("ELEM-139092")})
    @Description("Security | CP | Auto BU Assignment | Verify 'Toast Message' after task completion & case is moving Data entry to Medical review with same BU.")
    @Test(groups = {"ELEM-139092", "Formal", "V8", "Promethium"})
    public void verifyToastMessageWhileRoutingDEtoMR() {
        add(new LoginAndSwitchApp_Impl(AppUser.CI_CP_EU_USER, SfAppName.CASE_PROCESSING)).trigger();
        add(new CreateCaseFeature(caseModel)).trigger();
        add(new NavigateToCaseFeature(caseModel.getCaseId())).trigger();

        add(new RouteCaseFromDataEntryToReview()).trigger();
        add(new VerifyCPRecordPageHeaderFields(RecordPageHeaderDto.builder()
                .caseNumber(caseModel.getCaseNumber())
                .businessUnit(BusinessUnit.BU_EU_GBL.getName()).build())).trigger();
    }
}
