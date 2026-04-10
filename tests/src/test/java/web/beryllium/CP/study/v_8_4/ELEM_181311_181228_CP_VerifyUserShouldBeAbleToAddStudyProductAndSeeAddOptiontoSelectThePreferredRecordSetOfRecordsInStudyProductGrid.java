package web.beryllium.CP.study.v_8_4;

import data.enums.AppUser;
import data.enums.caseintake.ProductEncodingTerms;
import data.enums.salesforce.SfAppName;
import data.models.caseintake.CaseComponentModel;
import data.models.caseintake.IntakeComponentModel;
import data.picklists.*;
import db.models.RefStudyHierarchyModel;
import db.objects.RefStudySnowflake;
import domain.web.featuresimpl.api.CreateCaseFeature;
import domain.web.featuresimpl.api.CreateIntakeFeature;
import domain.web.featuresimpl.caseintake.intakeitems.NavigateToIntake_Impl;
import domain.web.featuresimpl.caseintake.study.ELEM_181311_181228_VerifyUserShouldBeAbleToAddStudyProductAndSeeAddOptionToSelectThePreferredRecordSetOfRecordsInStudyProductGrid_Impl;
import domain.web.featuresimpl.caseprocessing.NavigateToCase;
import domain.web.featuresimpl.salesforce.login.LoginAndSwitchApp_Impl;
import io.qameta.allure.TmsLink;
import io.qameta.allure.TmsLinks;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;
import utils.TestContext;
import web.salesforce.NoLoginWebTest;

import java.time.LocalDate;
import java.util.List;

public class ELEM_181311_181228_CP_VerifyUserShouldBeAbleToAddStudyProductAndSeeAddOptiontoSelectThePreferredRecordSetOfRecordsInStudyProductGrid extends NoLoginWebTest {

    private RefStudyHierarchyModel studyHierarchyModel;
    private String studyProtocolId;
    private String studyArmName;

    private final List<String> productsToAdd = List.of(
            ProductEncodingTerms.IVP_001,
            ProductEncodingTerms.IVP_002);
    private CaseComponentModel caseModel;

    @BeforeClass(alwaysRun = true)
    public void beforeClass_ELEM_181311_181228() {
        studyHierarchyModel = RefStudySnowflake.ABC_001_ARM_001_PV_002.getStudy();
        studyProtocolId = studyHierarchyModel.getProtocolNum();
        studyArmName = studyHierarchyModel.getStudyArmNameLocalized();

        caseModel = CaseComponentModel.builder()
                .caseOwner(AppUser.CASE_PROCESSING_SUPERVISOR)
                .countryOfIncidence(CountrySnowflake.US)
                .caseCategory(CaseCategorySnowflake.SPONTANEOUS)
                .caseType(CaseTypeSnowflake.SOLICITED)
                .businessUnit(BusinessUnit.BU_US_GBL)
                .periodicReportingCaseType(PeriodicReportingCaseTypeSnowflake.CT_SPON)
                .build();

    }

    @TmsLinks({@TmsLink("ELEM-181311"), @TmsLink("ELEM-181228")})
    @Test(groups = {"Beryllium", "ELEM-181311", "ELEM-181228", "English", "Formal", "V8.4"},
            alwaysRun = true, description = "V8.4 | CI/CP | Study | Verify user should be able to see study product(s) are encoded after saving from study product grid via study browser\n" +
            "V8.4 | CI/CP | Study | Verify user should be able to add study product(s) through drop down which appears on selection of 'study arm'")
    public void ELEM_181311_181228_CP_VerifyUserShouldBeAbleToAddStudyProductAndSeeAddOptiontoSelectThePreferredRecordSetOfRecordsInStudyProductGrid() {
        add(new LoginAndSwitchApp_Impl(AppUser.CASE_PROCESSING_SUPERVISOR, SfAppName.CASE_PROCESSING)).trigger();
        add(new CreateCaseFeature(caseModel)).trigger();
        add(new NavigateToCase(TestContext.getCaseId())).trigger();
        add(new ELEM_181311_181228_VerifyUserShouldBeAbleToAddStudyProductAndSeeAddOptionToSelectThePreferredRecordSetOfRecordsInStudyProductGrid_Impl(studyProtocolId, studyArmName, productsToAdd)).trigger();

    }

}
