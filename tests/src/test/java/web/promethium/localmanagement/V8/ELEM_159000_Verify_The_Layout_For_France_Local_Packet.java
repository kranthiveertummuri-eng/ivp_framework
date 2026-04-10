package web.promethium.localmanagement.V8;

import data.constans.UIStrings;
import data.dto.*;
import data.enums.AppUser;
import data.enums.caseintake.ProductEncodingTerms;
import data.enums.casesubmission.reportscheduler.Destination;
import data.enums.casesubmission.reportscheduler.License;
import data.enums.salesforce.SfAppName;
import data.models.caseprocessing.LocalEventComponentModel;
import data.models.caseprocessing.LocalImputabilityAssessmentComponentModel;
import data.models.caseprocessing.LocalNarrativeAndCaseCommentsComponentModel;
import data.models.caseprocessing.LocalPackageModel;
import data.picklists.CountrySnowflake;
import data.picklists.InitialFollowUp;
import domain.web.featuresimpl.caseprocessing.ClickLocalManagementInNavigationMenuFeature;
import domain.web.featuresimpl.caseprocessing.NavigateToCaseFeature;
import domain.web.featuresimpl.caseprocessing.localmanagement.*;
import domain.web.featuresimpl.globalheader.AssignToSelfThroughMultifunctionalMenu_Impl;
import domain.web.featuresimpl.salesforce.login.LoginAndSwitchApp_Impl;
import domain.web.featuresimpl.submissions.ScheduleSubmissionsReportFeature;
import io.qameta.allure.TmsLink;
import io.qameta.allure.TmsLinks;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;
import utils.TestData;
import web.salesforce.NoLoginWebTest;

import static data.constans.UIStrings.*;

public class ELEM_159000_Verify_The_Layout_For_France_Local_Packet extends NoLoginWebTest {
    private LocalPackageFieldsBooleanDto localPackageFieldsBooleanDto;
    private LocalPackageModel localPackageModel;
    private LocalEventComponentModel localEventComponentModel;
    private LocalEventProductAssessmentsFieldsBooleanDto localEventProductAssessmentsFieldsBooleanDto;
    private LocalNarrativeAndCaseCommentsFieldsBooleanDto localNarrativeAndCaseCommentsFieldsBooleanDto;
    private LocalImputabilityAssessmentComponentModel localImputabilityAssessmentComponentModel;
    private LocalNarrativeAndCaseCommentsComponentModel localNarrativeAndCaseCommentsComponentModel;
    private LocalImputabilityAssessmentFieldsBooleanDto localImputabilityAssessmentFieldsBooleanDto;

    private final String localPacketPageTitle = "Local Package - France";
    private final String eventNameAsReported = UIStrings.FALL_INJURY;
    private final String epaEventName = UIStrings.ANAL_ABSCESS;
    private final String prductAsReported = ProductEncodingTerms.ASTHMA_INHALER;
    private String caseId;
    private SubmissionsSearchParametersDto submissionsSearchParametersDto;
    private SubmissionsReportFormDto submissionsReportFormDto;
    private String csrNumber;


    @BeforeClass(alwaysRun = true)
    public void beforeClass_ELEM_159000_CP() {
        caseId = TestData.csvMap.get("ELEM-159000-CASE01").getCSR_ID().get(0);
        csrNumber = TestData.csvMap.get("ELEM-159000-CASE01").getCSR_NUMBER().get(0);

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
                .build();

        localPackageModel = LocalPackageModel.builder()
                .csrLocalID(csrNumber + "-" + CountrySnowflake.FR.getCode())
                .country(CountrySnowflake.FR.getLabelLocalized())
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

        localImputabilityAssessmentFieldsBooleanDto = LocalImputabilityAssessmentFieldsBooleanDto.builder()
                .event(true)
                .product(true)
                .chronology(true)
                .semiology(true)
                .bibliography_Extrinsic_Accountability(true)
                .algorithmic_Assessment(false)
                .imputabilityScore(true)
                .build();

        localImputabilityAssessmentComponentModel = LocalImputabilityAssessmentComponentModel.builder()
                .event(eventNameAsReported)
                .product(prductAsReported)
                .chronology(DOUBTFUL)
                .semiology(LIKELY)
                .bibliography_Extrinsic_Accountability(UNPUBLISHED_EFFECT)
                .imputabilityScore(I0_INCOMPATIBLE)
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
                .reportingDestination(Destination.HA_FRANCE.getDestination())
                .licenseNameCountryRegionNumberCategory(License.FR_98543_MKT.getLicense())
                .reportTimeline("3")
                .build();
    }

    @TmsLinks({@TmsLink("ELEM-159000")})
    @Test(groups = {"ELEM-159000", "Sanity", "SanityV8", "English", "V8", "Promethium"},
            description = "To verify the Layout for France Local packet")
    public void ELEM159000_CP() {
        add(new LoginAndSwitchApp_Impl(AppUser.CASE_PROCESSING_SUPERVISOR, SfAppName.SUBMISSIONS)).trigger();
        add(new ScheduleSubmissionsReportFeature(submissionsSearchParametersDto, submissionsReportFormDto)).trigger();
        add(new LoginAndSwitchApp_Impl(AppUser.CI_CP_EU_USER, SfAppName.CASE_PROCESSING)).trigger();
        add(new NavigateToCaseFeature(caseId)).trigger();
        add(new ClickLocalManagementInNavigationMenuFeature()).trigger();
        add(new ClickCaseInGridThatContainsCellOnLocalManagementPage(UIStrings.REST_OF_WORLD, CountrySnowflake.FR.getLabelLocalized())).trigger();
        add(new AssignToSelfThroughMultifunctionalMenu_Impl()).trigger();
        add(new VerifyLocalHeaderTitleFeature(localPacketPageTitle)).trigger();
        add(new VerifyLocalPackageFieldsEnabledFeature(localPackageFieldsBooleanDto)).trigger();
        add(new VerifyLocalPackageFieldsFeature(localPackageModel)).trigger();
        add(new VerifyLocalEventFieldsFeature(localEventComponentModel)).trigger();
        add(new VerifyLocalEventProductAssessmentFieldsEnabledFeature(epaEventName, localEventProductAssessmentsFieldsBooleanDto)).trigger();
        add(new VerifyLocalCaseNarrativeFieldsFeature(localNarrativeAndCaseCommentsComponentModel)).trigger();
        add(new VerifyLocalCaseNarrativeFieldsEnabledFeature(localNarrativeAndCaseCommentsFieldsBooleanDto)).trigger();
        add(new AddImputabilityAssessmentFieldsFeature(localImputabilityAssessmentComponentModel)).trigger();
        add(new VerifyLocalImputabilityAssessmentFieldsEnableFeature(localImputabilityAssessmentFieldsBooleanDto)).trigger();
        add(new VerifyIfProductsGridIsDisplayedOnLocalPacketFeature(false)).trigger();
    }

}