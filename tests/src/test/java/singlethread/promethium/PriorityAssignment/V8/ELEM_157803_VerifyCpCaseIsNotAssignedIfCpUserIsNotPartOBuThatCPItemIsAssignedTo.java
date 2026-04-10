package singlethread.promethium.PriorityAssignment.V8;

import data.enums.AppUser;
import data.enums.salesforce.SfAppName;
import data.models.caseintake.CaseComponentModel;
import data.picklists.BusinessUnit;
import domain.web.featuresimpl.caseprocessing.ChangeCaseOwnerFromWorklistPageAndVerifyErrorMessageFeature;
import domain.web.featuresimpl.caseprocessing.VerifyCaseFieldsInWorklistFeature;
import domain.web.featuresimpl.caseprocessing.VerifyIfCaseIsPresentInAllCasesWorklistFeature;
import domain.web.featuresimpl.salesforce.login.LoginAndSwitchApp_Impl;
import domain.web.featuresimpl.utilitybar.SwitchBusinessUnitFeature;
import domain.web.pageobjects.pages.APIPageFactory;
import io.qameta.allure.Description;
import io.qameta.allure.TmsLink;
import io.qameta.allure.TmsLinks;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;
import utils.TestData;
import web.salesforce.NoLoginWebTest;

public class ELEM_157803_VerifyCpCaseIsNotAssignedIfCpUserIsNotPartOBuThatCPItemIsAssignedTo extends NoLoginWebTest {

    private CaseComponentModel caseModel;

    @BeforeClass(alwaysRun = true)
    public void beforeClass_ELEM_157803_CP() {
        executeBeforeClass(this.getClass(), () -> {
            APIPageFactory.getAPIUpdate().changeBusinessUnit(AppUser.MULTIBU_CP_SUPER_USER, BusinessUnit.BU_NS_CASES);
            caseModel = CaseComponentModel.builder()
                    .caseId(String.valueOf(TestData.csvMap.get("ELEM-157803-CASE01").getCSR_ID().get(0)))
                    .caseNumber(String.valueOf(TestData.csvMap.get("ELEM-157803-CASE01").getCSR_NUMBER().get(0)))
                    .caseOwner(AppUser.MULTIBU_CP_SUPER_USER)
                    .build();

        });
    }


    @TmsLinks({@TmsLink("ELEM-157803")})
    @Description("Multiple BU | CP App | Verify CP Case is not assigned if Case Processing user is not part of the BU that the CP Item is assigned to.")
    @Test(groups = {"ELEM-157803", "SanityV8", "V8", "Promethium"})
    public void VerifyCpCaseIsNotAssignedIfCpUserIsNotPartOBuThatCPItemIsAssignedTo() {
        add(new LoginAndSwitchApp_Impl(AppUser.MULTIBU_CP_SUPER_USER, SfAppName.CASE_PROCESSING)).trigger();
        add(new SwitchBusinessUnitFeature(BusinessUnit.BU_NS_CASES)).trigger();
        add(new VerifyIfCaseIsPresentInAllCasesWorklistFeature(caseModel.getCaseNumber(), true)).trigger();
        add(new ChangeCaseOwnerFromWorklistPageAndVerifyErrorMessageFeature(caseModel, AppUser.CASE_PROCESSING_SUPERVISOR)).trigger();
        add(new VerifyCaseFieldsInWorklistFeature(CaseComponentModel.builder()
                .caseNumber(caseModel.getCaseNumber())
                .caseOwner(caseModel.getCaseOwner())
                .build())).trigger();
    }

    @AfterMethod(alwaysRun = true)
    public void afterClass_ELEM_157803_CP() {
        APIPageFactory.getAPIUpdate().changeBusinessUnit(AppUser.MULTIBU_CP_SUPER_USER, BusinessUnit.BU_NS_CASES);
    }

}
