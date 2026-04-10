package web.promethium.localmanagement.V8;

import data.constans.UIStrings;
import data.dto.SubmissionsReportFormDto;
import data.dto.SubmissionsSearchParametersDto;
import data.enums.AppUser;
import data.enums.salesforce.SfAppName;
import data.models.caseintake.CaseComponentModel;
import data.models.caseintake.IntakeComponentModel;
import data.models.caseprocessing.LocalPackageModel;
import data.picklists.CountrySnowflake;
import data.picklists.InitialFollowUp;
import domain.web.featuresimpl.caseprocessing.ClickLocalManagementInNavigationMenuFeature;
import domain.web.featuresimpl.caseprocessing.NavigateToCase;
import domain.web.featuresimpl.caseprocessing.NavigateToCaseFeature;
import domain.web.featuresimpl.caseprocessing.RouteCaseFromDEtoSubmission;
import domain.web.featuresimpl.caseprocessing.localmanagement.VerifyLocalManagementPage;
import domain.web.featuresimpl.chromium.EditCaseFillFieldsAndSaveFeature;
import domain.web.featuresimpl.salesforce.login.LoginAndSwitchApp_Impl;
import domain.web.featuresimpl.salesforce.login.SwitchAppFeature;
import domain.web.featuresimpl.submissions.ScheduleSubmissionsReportFeature;
import io.qameta.allure.TmsLink;
import io.qameta.allure.TmsLinks;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;
import utils.TestData;
import web.salesforce.NoLoginWebTest;

public class ELEM_158369_Verify_local_management_UI_and_associated_data extends NoLoginWebTest {
    private LocalPackageModel localPackageModel, localPackageCOIModel;
    private SubmissionsSearchParametersDto submissionsSearchParametersDto;
    private SubmissionsReportFormDto submissionsReportFormDto, submissionsReportFormDto2;
    private CaseComponentModel caseModel;


    @BeforeClass(alwaysRun = true)
    public void beforeClass_ELEM_158369_CP() {
        caseModel = CaseComponentModel.builder()
                .caseId(String.valueOf(TestData.csvMap.get("ELEM-158369").getCSR_ID().get(0)))
                .caseNumber(String.valueOf(TestData.csvMap.get("ELEM-158369").getCSR_NUMBER().get(0)))
                .build();

        localPackageCOIModel = LocalPackageModel.builder()
                .csrLocalID(caseModel.getCaseNumber() + "-" + CountrySnowflake.US.getCode())
                .caseVersion(InitialFollowUp.INITIAL.getText())
                .country(CountrySnowflake.US.getLabelLocalized())
                .status(UIStrings.LOCAL_ASSESSMENT)
                .owner(AppUser.CASE_PROCESSING_SUPERVISOR.getName())
                .build();

        localPackageModel = LocalPackageModel.builder()
                .csrLocalID(caseModel.getCaseNumber() + "-" + CountrySnowflake.CA.getCode())
                .caseVersion(InitialFollowUp.INITIAL.getText())
                .country(CountrySnowflake.CA.getLabelLocalized())
                .status(UIStrings.LOCAL_ASSESSMENT)
                .owner("QU-US-Data Entry")
                .build();

        submissionsSearchParametersDto = SubmissionsSearchParametersDto.builder()
                .caseNumber(caseModel.getCaseNumber())
                .build();

        submissionsReportFormDto = SubmissionsReportFormDto.builder()
                .reportingDestination("Health Canada")
                .licenseNameCountryRegionNumberCategory("HC-2020-MKT-0001 | CA")
                .reportTimeline("3")
                .build();

        submissionsReportFormDto2 = SubmissionsReportFormDto.builder()
                .reportingDestination("HA Germany (receiver)")
                .licenseNameCountryRegionNumberCategory("HC-2020-MKT-0001 | CA")
                .reportTimeline("3")
                .build();
    }

    @TmsLinks({@TmsLink("ELEM-158369")})
    @Test(groups = {"ELEM-158369", "Smoke", "SmokeV8", "V8", "Promethium"},
            description = "To verify the Local management screen UI and associated data populating under table.")
    public void ELEM158369_CP() {
        add(new LoginAndSwitchApp_Impl(AppUser.CASE_PROCESSING_SUPERVISOR, SfAppName.CASE_PROCESSING)).trigger();
        add(new NavigateToCase(caseModel.getCaseId())).trigger();
        add(new EditCaseFillFieldsAndSaveFeature(intakeModelWithCoiOnly(), false)).trigger();
        add(new ClickLocalManagementInNavigationMenuFeature()).trigger();
        add(new VerifyLocalManagementPage(UIStrings.COUNTRY_OF_INCIDENCE__LOWERCASE_OF, localPackageCOIModel)).trigger();
        add(new RouteCaseFromDEtoSubmission(caseModel)).trigger();

        add(new SwitchAppFeature(SfAppName.SUBMISSIONS)).trigger();
        add(new ScheduleSubmissionsReportFeature(submissionsSearchParametersDto, submissionsReportFormDto)).trigger();
        add(new ScheduleSubmissionsReportFeature(submissionsSearchParametersDto, submissionsReportFormDto2)).trigger();
        add(new SwitchAppFeature(SfAppName.CASE_PROCESSING)).trigger();

        add(new NavigateToCaseFeature(caseModel.getCaseId())).trigger();
        add(new ClickLocalManagementInNavigationMenuFeature()).trigger();
        add(new VerifyLocalManagementPage(UIStrings.COUNTRY_OF_INCIDENCE__LOWERCASE_OF, localPackageCOIModel)).trigger();
        add(new ClickLocalManagementInNavigationMenuFeature()).trigger();
        add(new VerifyLocalManagementPage(UIStrings.REST_OF_WORLD, localPackageModel)).trigger();
    }

    private final IntakeComponentModel intakeModelWithCoiOnly() {
        return IntakeComponentModel.builder()
                .countryOfIncidence(CountrySnowflake.US.getLabelLocalized())
                .build();
    }

}