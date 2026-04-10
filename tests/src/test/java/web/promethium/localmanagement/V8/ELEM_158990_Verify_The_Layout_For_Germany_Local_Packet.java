package web.promethium.localmanagement.V8;

import data.constans.UIStrings;
import data.dto.*;
import data.enums.AppUser;
import data.enums.caseintake.EventEncodingTerms;
import data.enums.caseintake.ProductEncodingTerms;
import data.enums.caseprocessing.ReportForm;
import data.enums.caseprocessing.ReportingDestination;
import data.enums.salesforce.SfAppName;
import data.models.caseprocessing.LocalEventComponentModel;
import data.models.caseprocessing.LocalNarrativeAndCaseCommentsComponentModel;
import data.models.caseprocessing.LocalPackageModel;
import data.picklists.*;
import domain.web.featuresimpl.caseprocessing.ClickLocalManagementInNavigationMenuFeature;
import domain.web.featuresimpl.caseprocessing.NavigateToCaseFeature;
import domain.web.featuresimpl.caseprocessing.localmanagement.*;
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

public class ELEM_158990_Verify_The_Layout_For_Germany_Local_Packet extends NoLoginWebTest {
    private LocalPackageFieldsBooleanDto localPackageFieldsBooleanDto;
    private LocalPackageModel localPackageModel;
    private LocalEventComponentModel localEventComponentModel;
    private LocalEventProductAssessmentsFieldsBooleanDto localEventProductAssessmentsFieldsBooleanDto;
    private LocalNarrativeAndCaseCommentsFieldsBooleanDto localNarrativeAndCaseCommentsFieldsBooleanDto;
    private LocalNarrativeAndCaseCommentsComponentModel localNarrativeAndCaseCommentsComponentModel;
    private final String localPacketPageTitle = UIStrings.LOCAL_PACKAGE_GERMANY;
    private final String eventNameAsReported = EventEncodingTerms.FALL_INJURY;
    private final String epaEventName = EventEncodingTerms.ANAL_ABSCESS;
    private String caseId;
    private SubmissionsSearchParametersDto submissionsSearchParametersDto;
    private SubmissionsReportFormDto submissionsReportFormDto;
    private String csrNumber;


    @BeforeClass(alwaysRun = true)
    public void beforeClass_ELEM_158990_CI() {
        caseId = TestData.csvMap.get("ELEM-158990-CASE01").getCSR_ID().get(0);
        csrNumber = TestData.csvMap.get("ELEM-158990-CASE01").getCSR_NUMBER().get(0);

        localPackageFieldsBooleanDto = LocalPackageFieldsBooleanDto.builder()
                .csrLocalID(false)
                .country(false)
                .localLanguageForReporting(true)
                .caseVersion(false)
                .manufacturerReceiptDate(false)
                .primaryReporterCountry(false)
                .countryOfIncidence(false)
                .caseSerious(false)
                .caseCausality(false)
                .caseListedness(false)
                .medicallyConfirmed(false)
                .nicotineUse(true)
                .alcoholAbuse(true)
                .allergicHistory(true)
                .drugAbuse(true)
                .pacemakerUser(true)
                .immunodeficiency(true)
                .contraceptiveUser(true)
                .radiotherapy(true)
                .physiotherapy(true)
                .specialDiet(true)
                .implantUser(true)
                .metabolicDisease(true)
                .otherFreeText(true)
                .build();

        localPackageModel = LocalPackageModel.builder()
                .csrLocalID(csrNumber + "-" + CountrySnowflake.DE.getCode())
                .country(CountrySnowflake.DE.getLabelLocalized())
                .localLanguageForReporting("")
                .caseVersion(InitialFollowUp.INITIAL.getText())
                .manufacturerReceiptDate("26-MAR-2021")
                .primaryReporterCountry(CountrySnowflake.US.getLabelLocalized())
                .countryOfIncidence(CountrySnowflake.US.getLabelLocalized())
                .caseSerious(false)
                .caseCausality("")
                .caseListedness("")
                .medicallyConfirmed("")
                .build();

        localEventComponentModel = LocalEventComponentModel.builder()
                .eventAsReported(eventNameAsReported)
                .eventAsReportedReportingLanguage("")
                .build();

        localEventProductAssessmentsFieldsBooleanDto = LocalEventProductAssessmentsFieldsBooleanDto.builder()
                .eventAsReportedEventMedDraPT(false)
                .seriousness(false)
                .productName(false)
                .reporterCausality(false)
                .companyCausality(false)
                .datasheet(false)
                .listednessAsDetermined(true)
                .listednessAssessmentJustification(true)
                .listednessAssessmentJustificationText(false)
                .build();

        localNarrativeAndCaseCommentsFieldsBooleanDto = LocalNarrativeAndCaseCommentsFieldsBooleanDto.builder()
                .caseNarrative(true)
                .caseNarrativeReportingLanguage(true)
                .narrativeSupplement(false)
                .narrativeSupplementReportingLanguage(true)
                .reporterComments(false)
                .reporterCommentsReportingLanguage(true)
                .localComments(true)
                .build();
        localNarrativeAndCaseCommentsComponentModel = LocalNarrativeAndCaseCommentsComponentModel.builder()
                .caseNarrative("Case Narrative")
                .narrativeSupplement("Narrative Supplement")
                .reporterComments("Reporter Comments")
                .build();

        submissionsSearchParametersDto = SubmissionsSearchParametersDto.builder()
                .caseNumber(csrNumber)
                .build();

        submissionsReportFormDto = SubmissionsReportFormDto.builder()
                .reportingDestination(ReportingDestination.HA_GERMANY_RECEIVER.getName())
                .reportForm(ReportForm.CIOMS_I.getName())
                .product("Vaxzevria | Unk | Unk")
                .licenseNameCountryRegionNumberCategory("AZ COVID VACCINE | CA | PRE-NDA-COVID-003 | MKT")
                .reportTimeline("3")
                .build();
    }

    @TmsLinks({@TmsLink("ELEM-158990")})
    @Test(groups = {"ELEM-158990", "Smoke", "English", "V8"},
            description = "To verify the Layout for Germany Local packet")
    public void ELEM158990_CI() {
        add(new LoginAndSwitchApp_Impl(AppUser.CASE_PROCESSING_SUPERVISOR, SfAppName.SUBMISSIONS)).trigger();
        add(new ScheduleSubmissionsReportFeature(submissionsSearchParametersDto, submissionsReportFormDto)).trigger();

        add(new LoginAndSwitchApp_Impl(AppUser.CI_CP_EU_USER, SfAppName.CASE_PROCESSING)).trigger();
        add(new NavigateToCaseFeature(caseId)).trigger();
        add(new ClickLocalManagementInNavigationMenuFeature()).trigger();
        add(new ClickCaseInGridThatContainsCellOnLocalManagementPage(UIStrings.REST_OF_WORLD, CountrySnowflake.DE.getLabelLocalized())).trigger();
        add(new AssignToSelfThroughMultifunctionalMenu_Impl()).trigger();
        add(new VerifyLocalHeaderTitleFeature(localPacketPageTitle)).trigger();
        add(new VerifyLocalPackageFieldsEnabledFeature(localPackageFieldsBooleanDto)).trigger();
        add(new VerifyLocalPackageFieldsFeature(localPackageModel)).trigger();
        add(new VerifyIfProductsGridIsDisplayedOnLocalPacketFeature(false)).trigger();
        add(new VerifyLocalEventFieldsFeature(localEventComponentModel)).trigger();
        add(new VerifyLocalEventProductAssessmentFieldsEnabledFeature(epaEventName, localEventProductAssessmentsFieldsBooleanDto)).trigger();
        add(new VerifyLocalCaseNarrativeFieldsEnabledFeature(localNarrativeAndCaseCommentsFieldsBooleanDto)).trigger();
        add(new VerifyLocalCaseNarrativeFieldsFeature(localNarrativeAndCaseCommentsComponentModel)).trigger();

    }

}