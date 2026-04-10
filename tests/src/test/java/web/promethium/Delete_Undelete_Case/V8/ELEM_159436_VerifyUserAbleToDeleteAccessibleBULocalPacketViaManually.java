package web.promethium.Delete_Undelete_Case.V8;

import data.constans.UIStrings;
import data.dto.SubmissionsReportFormDto;
import data.dto.SubmissionsSearchParametersDto;
import data.enums.AppUser;
import data.enums.salesforce.SfAppName;
import data.picklists.CountrySnowflake;
import domain.web.featuresimpl.caseprocessing.ClickLocalManagementInNavigationMenuFeature;
import domain.web.featuresimpl.caseprocessing.NavigateToCaseFeature;
import domain.web.featuresimpl.caseprocessing.localmanagement.ClickCaseInGridThatContainsCellOnLocalManagementPage;
import domain.web.featuresimpl.globalheader.AssignToSelfThroughMultifunctionalMenu_Impl;
import domain.web.featuresimpl.salesforce.login.LoginAndSwitchApp_Impl;
import domain.web.featuresimpl.salesforce.login.SwitchAppFeature;
import domain.web.featuresimpl.submissions.ScheduleSubmissionsReportFeature;
import domain.web.featuresimpl.whole_test.promethium.ELEM_159436_Impl;
import io.qameta.allure.TmsLink;
import io.qameta.allure.TmsLinks;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;
import utils.TestData;
import web.salesforce.NoLoginWebTest;

public class ELEM_159436_VerifyUserAbleToDeleteAccessibleBULocalPacketViaManually extends NoLoginWebTest {
    private String caseId;
    private String csrNumber;
    private String csrLocalIdCa;
    private SubmissionsSearchParametersDto submissionsSearchParametersDto;
    private SubmissionsReportFormDto submissionsReportFormCanadaDto;
    private SubmissionsReportFormDto submissionsReportForGermanyDto;


    @BeforeClass(alwaysRun = true)
    public void beforeClass_ELEM_159436_CI() {
        caseId = TestData.csvMap.get("ELEM-159436-CASE01").getCSR_ID().get(0);
        csrNumber = TestData.csvMap.get("ELEM-159436-CASE01").getCSR_NUMBER().get(0);
        csrLocalIdCa = csrNumber + "-" + CountrySnowflake.CA.getCode();

        submissionsSearchParametersDto = SubmissionsSearchParametersDto.builder()
                .caseNumber(csrNumber)
                .build();

        submissionsReportFormCanadaDto = SubmissionsReportFormDto.builder()
                .reportingDestination("Health Canada")
                .reportForm("CIOMS-I")
                .product("Vaxzevria | Unk | Unk")
                .licenseNameCountryRegionNumberCategory("AZ COVID VACCINE | CA | PRE-NDA-COVID-003 | MKT")
                .reportTimeline("3")
                .build();

        submissionsReportForGermanyDto = SubmissionsReportFormDto.builder()
                .reportingDestination("HA Germany (receiver)")
                .reportForm("CIOMS-I")
                .product("Vaxzevria | Unk | Unk")
                .licenseNameCountryRegionNumberCategory("AZ COVID VACCINE | DE | COVID EUDRACT 1 | MKT")
                .reportTimeline("3")
                .build();

    }

    @TmsLinks({@TmsLink("ELEM-159436")})
    @Test(groups = {"ELEM-159436", "Smoke", "English", "V8"},
            description = "Verify user able to delete accessible BU Local packet via manually when reports are linked")
    public void ELEM159436_CI() {
        add(new LoginAndSwitchApp_Impl(AppUser.CASE_PROCESSING_SUPERVISOR, SfAppName.SUBMISSIONS)).trigger();
        add(new ScheduleSubmissionsReportFeature(submissionsSearchParametersDto, submissionsReportFormCanadaDto)).trigger();
        add(new ScheduleSubmissionsReportFeature(submissionsSearchParametersDto, submissionsReportForGermanyDto)).trigger();
        add(new SwitchAppFeature(SfAppName.CASE_PROCESSING)).trigger();
        add(new NavigateToCaseFeature(caseId)).trigger();
        add(new ClickLocalManagementInNavigationMenuFeature()).trigger();
        add(new ClickCaseInGridThatContainsCellOnLocalManagementPage(UIStrings.REST_OF_WORLD, CountrySnowflake.CA.getLabelLocalized())).trigger();
        add(new AssignToSelfThroughMultifunctionalMenu_Impl()).trigger();
        add(new ELEM_159436_Impl(csrLocalIdCa)).trigger();
    }

}