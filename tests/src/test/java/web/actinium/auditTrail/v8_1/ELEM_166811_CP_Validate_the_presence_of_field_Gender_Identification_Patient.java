package web.actinium.auditTrail.v8_1;

import data.enums.AppUser;
import data.enums.salesforce.SfAppName;
import data.models.caseintake.CaseComponentModel;
import data.models.caseintake.IntakeComponentModel;
import data.picklists.*;
import domain.web.featuresimpl.api.CreateCaseFeature;
import domain.web.featuresimpl.api.CreateIntakeFeature;
import domain.web.featuresimpl.caseintake.intakeitems.NavigateToIntake_Impl;
import domain.web.featuresimpl.caseprocessing.NavigateToCase;
import domain.web.featuresimpl.salesforce.login.LoginAndSwitchApp_Impl;
import domain.web.featuresimpl.whole_test.actinium.ELEM_166808_Validate_the_presence_of_field_Gender_Identification_Patient_In_Audit_Trail_Impl;
import domain.web.featuresimpl.whole_test.actinium.ELEM_166811_Validate_the_presence_of_field_Gender_Identification_Patient_In_Audit_Trail_Impl;
import io.qameta.allure.TmsLink;
import io.qameta.allure.TmsLinks;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;
import utils.TestContext;
import web.salesforce.NoLoginWebTest;

import java.time.LocalDate;

@Listeners(utils.TestListener.class)
public class ELEM_166811_CP_Validate_the_presence_of_field_Gender_Identification_Patient extends NoLoginWebTest {

    private CaseComponentModel caseModel;

    @BeforeClass(alwaysRun = true)
    public void beforeClass_ELEM_153933_CP() {
        caseModel = CaseComponentModel.builder()
                .caseOwner(AppUser.CASE_PROCESSING_SUPERVISOR)
                .countryOfIncidence(CountrySnowflake.US)
                .caseCategory(CaseCategorySnowflake.SPONTANEOUS)
                .caseType(CaseTypeSnowflake.SOLICITED)
                .periodicReportingCaseType(PeriodicReportingCaseTypeSnowflake.CT_SPON)
                .businessUnit(BusinessUnit.BU_US_GBL)
                .build();
    }


    @TmsLinks({@TmsLink("ELEM-166811")})
    @Test(description = " V8 | CP | Verify the presence of field Gender Identification ",
            groups = { "Actinium_Formal"})

    public void ELEM_166808_Validate_the_presence_of_field_Gender_Identification_Patient() {

        add(new LoginAndSwitchApp_Impl(AppUser.CASE_PROCESSING_SUPERVISOR, SfAppName.CASE_PROCESSING)).trigger();
        add(new CreateCaseFeature(caseModel)).trigger();
        add(new NavigateToCase(TestContext.getCaseId())).trigger();
        add(new ELEM_166811_Validate_the_presence_of_field_Gender_Identification_Patient_In_Audit_Trail_Impl(TestContext.getCaseNumber())).trigger();
    }
}
