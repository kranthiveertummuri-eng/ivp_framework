package web.promethium.localmanagement.V8;

import data.constans.UIStrings;
import data.dto.SubmissionsReportFormDto;
import data.dto.SubmissionsSearchParametersDto;
import data.enums.AppUser;
import data.enums.caseprocessing.ReportingDestination;
import data.enums.casesubmission.reportscheduler.License;
import data.enums.casesubmission.reportscheduler.ReportForm;
import data.enums.salesforce.SfAppName;
import data.models.caseintake.CaseComponentModel;
import data.models.caseintake.IntakeComponentModel;
import data.picklists.CountrySnowflake;
import domain.web.featuresimpl.caseprocessing.*;
import domain.web.featuresimpl.caseprocessing.localmanagement.ClickCaseInGridThatContainsCellOnLocalManagementPage;
import domain.web.featuresimpl.chromium.EditCaseFillFieldsAndSaveFeature;
import domain.web.featuresimpl.globalheader.AssignToSelfThroughMultifunctionalMenu_Impl;
import domain.web.featuresimpl.salesforce.login.LoginAndSwitchApp_Impl;
import domain.web.featuresimpl.salesforce.login.SwitchAppFeature;
import domain.web.featuresimpl.submissions.ScheduleSubmissionsReportFeature;
import io.qameta.allure.TmsLink;
import io.qameta.allure.TmsLinks;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;
import utils.TestData;
import web.salesforce.NoLoginWebTest;

public class ELEM_167304_VerifyUndeleteSectionDisplayedInUndeletedLocalCase extends NoLoginWebTest {

    private String csrLocalIdBE, csrLocalIdDE, csrLocalIdUS;
    private SubmissionsSearchParametersDto submissionsSearchParametersDto;
    private SubmissionsReportFormDto submissionsReportFormUSDto;
    private SubmissionsReportFormDto submissionsReportForGermanyDto;
    private CaseComponentModel caseModel;


    @BeforeClass(alwaysRun = true)
    public void beforeClass_ELEM_167304_CI() {
        caseModel = CaseComponentModel.builder()
                .caseId(String.valueOf(TestData.csvMap.get("ELEM-167304-CASE01").getCSR_ID().get(0)))
                .caseNumber(String.valueOf(TestData.csvMap.get("ELEM-167304-CASE01").getCSR_NUMBER().get(0)))
                .build();

        csrLocalIdBE = caseModel.getCaseNumber() + "-" + CountrySnowflake.BE.getCode();
        csrLocalIdDE = caseModel.getCaseNumber() + "-" + CountrySnowflake.DE.getCode();
        csrLocalIdUS = caseModel.getCaseNumber() + "-" + CountrySnowflake.US.getCode();


        submissionsSearchParametersDto = SubmissionsSearchParametersDto.builder()
                .caseNumber(caseModel.getCaseNumber())
                .build();

        submissionsReportFormUSDto = SubmissionsReportFormDto.builder()
                .reportingDestination(ReportingDestination.FDA.getName())
                .reportForm(ReportForm.CIOMS_I.getReportForm())
                .licenseNameCountryRegionNumberCategory(License.HC_2020_MKT_0001_CA.getLicense())
                .reportTimeline("3")
                .build();

        submissionsReportForGermanyDto = SubmissionsReportFormDto.builder()
                .reportingDestination(ReportingDestination.HA_GERMANY_RECEIVER.getName())
                .licenseNameCountryRegionNumberCategory(License.HC_2020_MKT_0001_CA.getLicense())
                .reportTimeline("3")
                .build();

    }

    @TmsLinks({@TmsLink("ELEM-167304")})
    @Test(groups = {"ELEM-167304", "Sanity", "English", "V8"},
            description = "Verify user able to delete accessible BU Local packet via manually when reports are linked")
    public void ELEM167304_CI() {
        add(new LoginAndSwitchApp_Impl(AppUser.CASE_PROCESSING_SUPERVISOR, SfAppName.CASE_PROCESSING)).trigger();
        add(new NavigateToCase(caseModel.getCaseId())).trigger();
        add(new EditCaseFillFieldsAndSaveFeature(intakeModelWithCoiOnly(), false)).trigger();
        add(new RouteCaseFromDEtoSubmission(caseModel)).trigger();
        add(new SwitchAppFeature(SfAppName.SUBMISSIONS)).trigger();
        add(new ScheduleSubmissionsReportFeature(submissionsSearchParametersDto, submissionsReportFormUSDto)).trigger();
        add(new ScheduleSubmissionsReportFeature(submissionsSearchParametersDto, submissionsReportForGermanyDto)).trigger();
        add(new SwitchAppFeature(SfAppName.CASE_PROCESSING)).trigger();

        //UnDelete BE.
        add(new NavigateToCaseFeature(caseModel.getCaseId())).trigger();
        add(new ClickLocalManagementInNavigationMenuFeature()).trigger();
        add(new ClickCaseInGridThatContainsCellOnLocalManagementPage(UIStrings.COUNTRY_OF_INCIDENCE__LOWERCASE_OF,
                CountrySnowflake.BE.getLabelLocalized())).trigger();
        add(new AssignToSelfThroughMultifunctionalMenu_Impl()).trigger();
        add(new DeleteAndUnDeleteLocalPacketAndVerify(true)).trigger();

        //UnDelete US.
        add(new NavigateToCaseFeature(caseModel.getCaseId())).trigger();
        add(new ClickLocalManagementInNavigationMenuFeature()).trigger();
        add(new ClickCaseInGridThatContainsCellOnLocalManagementPage(UIStrings.REST_OF_WORLD,
                CountrySnowflake.US.getLabelLocalized())).trigger();
        add(new AssignToSelfThroughMultifunctionalMenu_Impl()).trigger();
        add(new DeleteAndUnDeleteLocalPacketAndVerify(false)).trigger();
        add (new VerifyDeletedLocalPacketsWorklist(csrLocalIdBE, false)).trigger();
        add (new VerifyDeletedLocalPacketsWorklist(csrLocalIdUS, false)).trigger();

        //Delete BE.
        add(new NavigateToCaseFeature(caseModel.getCaseId())).trigger();
        add(new ClickLocalManagementInNavigationMenuFeature()).trigger();
        add(new ClickCaseInGridThatContainsCellOnLocalManagementPage(UIStrings.COUNTRY_OF_INCIDENCE__LOWERCASE_OF,
                CountrySnowflake.BE.getLabelLocalized())).trigger();
        add(new AssignToSelfThroughMultifunctionalMenu_Impl()).trigger();
        add(new DeleteLocalPacketAndVerify(true)).trigger();
        add (new VerifyDeletedLocalPacketsWorklist(csrLocalIdBE, true)).trigger();

        //Delete US.
        add(new NavigateToCaseFeature(caseModel.getCaseId())).trigger();
        add(new ClickLocalManagementInNavigationMenuFeature()).trigger();
        add(new ClickCaseInGridThatContainsCellOnLocalManagementPage(UIStrings.REST_OF_WORLD,
                CountrySnowflake.US.getLabelLocalized())).trigger();
        add(new AssignToSelfThroughMultifunctionalMenu_Impl()).trigger();
        add(new DeleteLocalPacketAndVerify(false)).trigger();
        add (new VerifyDeletedLocalPacketsWorklist(csrLocalIdUS, true)).trigger();

        //UnDelete DE.
        add(new LoginAndSwitchApp_Impl(AppUser.CI_CP_EU_USER, SfAppName.CASE_PROCESSING)).trigger();
        add(new NavigateToCaseFeature(caseModel.getCaseId())).trigger();
        add(new ClickLocalManagementInNavigationMenuFeature()).trigger();
        add(new ClickCaseInGridThatContainsCellOnLocalManagementPage(UIStrings.REST_OF_WORLD, CountrySnowflake.DE.getLabelLocalized())).trigger();
        add(new AssignToSelfThroughMultifunctionalMenu_Impl()).trigger();
        add(new DeleteAndUnDeleteLocalPacketAndVerify(false)).trigger();
        add (new VerifyDeletedLocalPacketsWorklist(csrLocalIdDE, false)).trigger();


        //Delete DE.
        add(new NavigateToCaseFeature(caseModel.getCaseId())).trigger();
        add(new ClickLocalManagementInNavigationMenuFeature()).trigger();
        add(new ClickCaseInGridThatContainsCellOnLocalManagementPage(UIStrings.REST_OF_WORLD,
                CountrySnowflake.DE.getLabelLocalized())).trigger();
        add(new AssignToSelfThroughMultifunctionalMenu_Impl()).trigger();
        add(new DeleteLocalPacketAndVerify(false)).trigger();
        add (new VerifyDeletedLocalPacketsWorklist(csrLocalIdDE, true)).trigger();
    }


    private final IntakeComponentModel intakeModelWithCoiOnly() {
        return IntakeComponentModel.builder()
                .countryOfIncidence(CountrySnowflake.BE.getLabelLocalized())
               .build();
    }
}