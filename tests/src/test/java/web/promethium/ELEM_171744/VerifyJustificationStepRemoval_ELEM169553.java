package web.promethium.ELEM_171744;

import data.constans.UIStrings;
import data.enums.AppUser;
import data.enums.salesforce.SfAppName;
import data.models.caseintake.BusinessUnitChangeHistoryComponentModel;
import data.models.caseintake.CaseComponentModel;
import data.picklists.*;
import domain.web.featuresimpl.api.CreateCaseFeature;
import domain.web.featuresimpl.caseintake.changeBU.VerifyBUChangeHistoryValuesFeature;
import domain.web.featuresimpl.caseintake.intakeitems.ChangeBusinessUnitAndAssignBackToQueueFeature;
import domain.web.featuresimpl.caseprocessing.NavigateToCase;
import domain.web.featuresimpl.chromium.OpenCaseProcessingAppAndOpenCaseByIdFeature;
import domain.web.featuresimpl.salesforce.login.LoginAndSwitchApp_Impl;
import domain.web.helpers.caseSubmission.CaseHelper;
import io.qameta.allure.Description;
import io.qameta.allure.TmsLink;
import io.qameta.allure.TmsLinks;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;
import utils.TestContext;
import web.salesforce.NoLoginWebTest;

import static data.enums.AppUserGroup.QU_US_DATA_ENTRY;

public class VerifyJustificationStepRemoval_ELEM169553 extends NoLoginWebTest {
    private CaseComponentModel caseModel;
    private BusinessUnitChangeHistoryComponentModel businessUnitChangeHistoryModel;
    private String toastMessage;

    @BeforeClass(alwaysRun = true)
    public void beforeClass_ELEM_169553_CP() {

        caseModel = CaseComponentModel.builder()
                .caseOwner(AppUser.CASE_PROCESSING_SUPERVISOR)
                .countryOfIncidence(CountrySnowflake.US)
                .caseCategory(CaseCategorySnowflake.SPONTANEOUS)
                .caseType(CaseTypeSnowflake.SOLICITED)
                .businessUnit(BusinessUnit.BU_US_GBL)
                .periodicReportingCaseType(PeriodicReportingCaseTypeSnowflake.CT_SPON)
                .build();

        businessUnitChangeHistoryModel = BusinessUnitChangeHistoryComponentModel.builder()
                .targetBusinessUnit(BusinessUnit.BU_US_GBL.getName())
                .originBusinessUnit(BusinessUnit.BU_US_GBL.getName())
                .assignedBy(AppUser.CASE_PROCESSING_SUPERVISOR.getName())
                .justification("User "+AppUser.CASE_PROCESSING_SUPERVISOR.getName()+" has transferred this record to the Queue")
                .build();

        toastMessage = QU_US_DATA_ENTRY.getName() + " now owns the record";
    }

    @TmsLinks({@TmsLink("ELEM-169553")})
    @Description("Security | CP | Remove Justification Step | Verify \"Enter Justification Window\" is removed from CP app\n")
    @Test(groups = {"ELEM-169553", "Formal", "V9", "Promethium"})
    public void verifyJustificationStepRemoval_ELEM169553Test() {
        add(new LoginAndSwitchApp_Impl(AppUser.CASE_PROCESSING_SUPERVISOR, SfAppName.CASE_PROCESSING)).trigger();
        add(new CreateCaseFeature(caseModel)).trigger();
        add(new NavigateToCase(TestContext.getCaseId())).trigger();
        add(new ChangeBusinessUnitAndAssignBackToQueueFeature(UIStrings.CASE,toastMessage, QU_US_DATA_ENTRY.getName())).trigger();
        add(new VerifyBUChangeHistoryValuesFeature(businessUnitChangeHistoryModel)).trigger();
    }
}
