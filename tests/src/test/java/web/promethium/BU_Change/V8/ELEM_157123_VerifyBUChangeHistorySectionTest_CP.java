package web.promethium.BU_Change.V8;

import data.constans.UIStrings;
import data.enums.AppUser;
import data.enums.salesforce.SfAppName;
import data.models.caseintake.BusinessUnitChangeHistoryComponentModel;
import data.models.caseintake.CaseComponentModel;
import data.picklists.*;
import domain.web.featuresimpl.api.CreateCaseFeature;
import domain.web.featuresimpl.caseintake.intakeitems.VerifyBUChangeHistoryGridAttributeFeature;
import domain.web.featuresimpl.caseprocessing.NavigateToCase;
import domain.web.featuresimpl.salesforce.login.LoginAndSwitchApp_Impl;
import io.qameta.allure.Description;
import io.qameta.allure.TmsLink;
import io.qameta.allure.TmsLinks;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;
import web.salesforce.NoLoginWebTest;

import java.time.LocalDateTime;

public class ELEM_157123_VerifyBUChangeHistorySectionTest_CP extends NoLoginWebTest {

    private CaseComponentModel caseModel;
    private BusinessUnitChangeHistoryComponentModel businessUnitChangeHistoryModel;

    @BeforeClass(alwaysRun = true)
    public void beforeClass_ELEM_157123_CP() {
        caseModel = CaseComponentModel.builder()
                .caseOwner(AppUser.CASE_PROCESSING_SUPERVISOR)
                .countryOfIncidence(CountrySnowflake.US)
                .caseType(CaseTypeSnowflake.SOLICITED)
                .caseCategory(CaseCategorySnowflake.CLINICAL_TRIAL)
                .periodicReportingCaseType(PeriodicReportingCaseTypeSnowflake.CT_SPON)
                .businessUnit(BusinessUnit.BU_US_GBL)
                .build();

        businessUnitChangeHistoryModel = BusinessUnitChangeHistoryComponentModel.builder()
                .targetBusinessUnit(BusinessUnit.BU_US_GBL.getName())
                .originBusinessUnit(BusinessUnit.BU_US_GBL.getName())
                .assignedBy(UIStrings.SYSTEM)
                .justification(Justification.CASE_RECORD_AUTO_ASSIGNED_ON_BU_ASSIGNMENT_CONFIGURATION.getValue())
                .dateTime(LocalDateTime.now())
                .build();
    }

    @TmsLinks({@TmsLink("ELEM-157123")})
    @Description("Security | CP | BU Change History | Verify UI & Attributes of 'Business Unit Change History' section\n")
    @Test(groups = {"ELEM-157123", "SmokeV8", "V8", "Promethium"})
    public void verifyBusinessUnitChangeHistoryUITest_CP() {
        add(new LoginAndSwitchApp_Impl(AppUser.CASE_PROCESSING_SUPERVISOR, SfAppName.CASE_PROCESSING)).trigger();
        add(new CreateCaseFeature(caseModel)).trigger();
        add(new NavigateToCase(caseModel.getCaseId())).trigger();
        add(new VerifyBUChangeHistoryGridAttributeFeature(businessUnitChangeHistoryModel)).trigger();
    }
}
