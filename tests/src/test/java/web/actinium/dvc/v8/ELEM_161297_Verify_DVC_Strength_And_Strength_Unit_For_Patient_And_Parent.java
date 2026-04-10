package web.actinium.dvc.v8;

import data.enums.AppUser;
import data.enums.salesforce.SfAppName;
import data.models.caseintake.CaseComponentModel;
import data.models.caseintake.IntakeComponentModel;
import data.picklists.*;
import domain.web.featuresimpl.api.CreateCaseFeature;
import domain.web.featuresimpl.caseprocessing.NavigateToCase;
import domain.web.featuresimpl.salesforce.login.LoginAndSwitchApp_Impl;
import domain.web.featuresimpl.whole_test.actinium.Verify_DVC_Related_to_new_fields_under_Product_Administration;
import domain.web.featuresimpl.whole_test.actinium.Verify_DVC_Strength_And_Strength_Unit_For_Patient_And_Parent;
import io.qameta.allure.TmsLink;
import io.qameta.allure.TmsLinks;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;
import utils.TestContext;
import web.salesforce.NoLoginWebTest;

import java.time.LocalDate;

@Listeners(utils.TestListener.class)
public class ELEM_161297_Verify_DVC_Strength_And_Strength_Unit_For_Patient_And_Parent extends NoLoginWebTest {

    private CaseComponentModel caseModel;


    @BeforeClass(alwaysRun = true)
    public void beforeClass_CI() {
        caseModel = CaseComponentModel.builder()
                .caseOwner(AppUser.CASE_PROCESSING_SUPERVISOR)
                .countryOfIncidence(CountrySnowflake.US)
                .caseCategory(CaseCategorySnowflake.SPONTANEOUS)
                .caseType(CaseTypeSnowflake.SOLICITED)
                .periodicReportingCaseType(PeriodicReportingCaseTypeSnowflake.CT_SPON)
                .businessUnit(BusinessUnit.BU_US_GBL)
                .build();
    }

    @TmsLinks({@TmsLink("ELEM-161297")})
    @Test(description = "V8 | CP | Verify the DVCs for field Strength & Strength [Unit] under Substance information for Patient & Parent",
            groups = { "Actinium_Formal", "Actinium_V8","Formal","V8"})

    public void ELEM_161297_Verify_DVC_Strength_And_Strength_Unit_For_Patient_And_Parent() {

        add(new LoginAndSwitchApp_Impl(AppUser.CASE_PROCESSING_SUPERVISOR, SfAppName.CASE_PROCESSING)).trigger();
        add(new CreateCaseFeature(caseModel)).trigger();
        add(new NavigateToCase(TestContext.getCaseId())).trigger();
        add(new Verify_DVC_Strength_And_Strength_Unit_For_Patient_And_Parent()).trigger();

    }

}
