package web.promethium.localmanagement.V8;

import com.codeborne.selenide.Selenide;
import data.SystemProperties;
import data.constans.UIStrings;
import data.dto.*;
import data.enums.AppUser;
import data.enums.caseintake.StorageFileName;
import data.enums.salesforce.SfAppName;
import data.models.caseintake.AttachmentComponentModel;
import data.models.caseintake.TaskComponentModel;
import data.models.caseprocessing.LocalEventComponentModel;
import data.models.caseprocessing.LocalNarrativeAndCaseCommentsComponentModel;
import data.models.caseprocessing.LocalPackageModel;
import data.models.caseprocessing.LocalProductModel;
import data.picklists.*;
import domain.web.featuresimpl.caseintake.attachment.CreateAttachmentFromCasePageFeature;
import domain.web.featuresimpl.caseintake.attachment.VerifyIfAttachmentEditButtonsIsEnabledOnCasePageFeature;
import domain.web.featuresimpl.caseprocessing.ClickLocalManagementInNavigationMenuFeature;
import domain.web.featuresimpl.caseprocessing.NavigateToCaseFeature;
import domain.web.featuresimpl.caseprocessing.VerifyCPRecordPageHeaderFields;
import domain.web.featuresimpl.caseprocessing.localmanagement.*;
import domain.web.featuresimpl.globalheader.AssignToSelfThroughMultifunctionalMenu_Impl;
import domain.web.featuresimpl.salesforce.login.LoginAndSwitchApp_Impl;
import domain.web.featuresimpl.salesforce.login.SwitchAppFeature;
import domain.web.featuresimpl.submissions.ScheduleSubmissionsReportFeature;
import domain.web.featuresimpl.technetium.task.CreateTask;
import io.qameta.allure.TmsLink;
import io.qameta.allure.TmsLinks;
import org.assertj.core.internal.bytebuddy.utility.RandomString;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;
import utils.TestData;
import web.salesforce.NoLoginWebTest;

import java.util.Map;

public class ELEM_158571_Local_Packet_UI_Changes extends NoLoginWebTest {
    private LocalPackageFieldsBooleanDto localPackageFieldsBooleanDto;
    private LocalPackageModel localPackageModel;
    private LocalEventComponentModel localEventComponentModel;
    private LocalEventProductAssessmentsFieldsBooleanDto localEventProductAssessmentsFieldsBooleanDto;
    private LocalNarrativeAndCaseCommentsFieldsBooleanDto localNarrativeAndCaseCommentsFieldsBooleanDto;
    private LocalProductFieldsBooleanDto localProductFieldsBooleanDto;
    private TaskComponentModel taskModel;
    private Map<String, String> linksAndExpectedPageHeaders;
    private AttachmentComponentModel attachmentUploadedOriginalComponentModel;
    private String attachmentFilePath;
    private LocalNarrativeAndCaseCommentsComponentModel localNarrativeAndCaseCommentsComponentModel;
    private LocalProductModel localProductModel;
    private final String localPacketPageTitle = UIStrings.LOCAL_PACKAGE_CANADA;
    private final String taskSubject = "Close Case";
    private final String taskDescription = RandomString.make(15);
    private final String productNameAsReported = "Covishield";
    private final String productName = "Vaxzevria";
    private final String eventNameAsReported = "Fall Injury";
    private final String epaEventName = "Anal abscess";
    private SubmissionsReportFormDto submissionsReportFormDto;
    private SubmissionsSearchParametersDto submissionsSearchParametersDto;
    private String caseId;
    private String caseNumber;
    private String csrNumber;
    @BeforeClass(alwaysRun = true)
    public void beforeClass_ELEM_158571_CI() {
        caseId = TestData.csvMap.get("ELEM-158571-CASE01").getCSR_ID().get(0);
        csrNumber = TestData.csvMap.get("ELEM-158571-CASE01").getCSR_NUMBER().get(0);
        caseNumber = TestData.csvMap.get("ELEM-158571-CASE01").getCASE_NUMBER().get(0);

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
                .csrLocalID(csrNumber + "-" + CountrySnowflake.CA.getCode())
                .country(CountrySnowflake.CA.getLabelLocalized())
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
        localProductFieldsBooleanDto = LocalProductFieldsBooleanDto.builder()
                .productName(false)
                .approvalName(false)
                .productIndicator(false)
                .productCategory(false)
                .build();
        localProductModel = LocalProductModel.builder()
                .productName(productName)
                .approvalNameFormula("")
                .productIndicator(ProductIndicatorSnowflake.VACCINE.name())
                .productCategory( "")
                .build();
        taskModel = TaskComponentModel.builder()
                .subject(taskSubject)
                .priority(TaskPriority.HIGH)
                .description(taskDescription)
                .build();

        linksAndExpectedPageHeaders = Map.of(
                UIStrings.GLOBAL_CASE, Section.CASE_OVERVIEW.getValue(),
                UIStrings.LOCAL_MANAGEMENT, UIStrings.LOCAL_MANAGEMENT
        );
        attachmentFilePath = SystemProperties.EMAIL_ATTACHMENTS_FOLDER_PATH + StorageFileName.CIOMS.getName();

        attachmentUploadedOriginalComponentModel = AttachmentComponentModel.builder()
                .attachmentName(StorageFileName.CIOMS.getName())
                .containsPII(false)
                .build();


        submissionsSearchParametersDto = SubmissionsSearchParametersDto.builder()
                .caseNumber(csrNumber)
                .build();

        submissionsReportFormDto = SubmissionsReportFormDto.builder()
                .reportingDestination("Health Canada")
                .reportForm("CIOMS-I")
                .product("Vaxzevria | Unk | Unk")
                .licenseNameCountryRegionNumberCategory("AZ COVID VACCINE | CA | PRE-NDA-COVID-003 | MKT")
                .reportTimeline("3")
                .build();

    }

    @TmsLinks({@TmsLink("ELEM-158571")})
    @Test(groups = {"ELEM-158571", "Smoke", "English", "V8"},
            description = "To verify the UI changes on Local packet")
    public void ELEM158571_CI() {
        add(new LoginAndSwitchApp_Impl(AppUser.CASE_PROCESSING_SUPERVISOR, SfAppName.SUBMISSIONS)).trigger();
        add(new ScheduleSubmissionsReportFeature(submissionsSearchParametersDto, submissionsReportFormDto)).trigger();
        add(new SwitchAppFeature(SfAppName.CASE_PROCESSING)).trigger();
        add(new NavigateToCaseFeature(caseId)).trigger();
        add(new ClickLocalManagementInNavigationMenuFeature()).trigger();
        add(new ClickCaseInGridThatContainsCellOnLocalManagementPage(UIStrings.REST_OF_WORLD, CountrySnowflake.CA.getLabelLocalized())).trigger();
        add(new AssignToSelfThroughMultifunctionalMenu_Impl()).trigger();
        add(new VerifyLocalHeaderTitleFeature(localPacketPageTitle)).trigger();
        add(new VerifyLocalPackageFieldsEnabledFeature(localPackageFieldsBooleanDto)).trigger();
        add(new VerifyLocalPackageFieldsFeature(localPackageModel)).trigger();
        add(new VerifyLocalEventFieldsFeature(localEventComponentModel)).trigger();
        add(new VerifyLocalEventProductAssessmentFieldsEnabledFeature(epaEventName, localEventProductAssessmentsFieldsBooleanDto)).trigger();
        add(new VerifyLocalCaseNarrativeFieldsEnabledFeature(localNarrativeAndCaseCommentsFieldsBooleanDto)).trigger();
        add(new VerifyLocalCaseNarrativeFieldsFeature(localNarrativeAndCaseCommentsComponentModel)).trigger();
        add(new VerifyLocalProductFieldsEnabledFeature(productNameAsReported, localProductFieldsBooleanDto)).trigger();
        add(new VerifyLocalProductFieldsFeature(productNameAsReported, localProductModel)).trigger();
        add(new CreateTask(taskModel)).trigger();
        add(new AssignToSelfThroughMultifunctionalMenu_Impl()).trigger();
        add(new VerifyCPRecordPageHeaderFields(RecordPageHeaderDto.builder()
                .owner(AppUser.CASE_PROCESSING_SUPERVISOR.getName()).build())).trigger();
        add(new VerifyLocalQuickLinksFeature(linksAndExpectedPageHeaders)).trigger();
        add(new CreateAttachmentFromCasePageFeature(AttachmentComponentModel.builder()
                .attachmentName(StorageFileName.CIOMS.getName())
                .build(), attachmentFilePath)).trigger();
        add(new VerifyIfAttachmentEditButtonsIsEnabledOnCasePageFeature(attachmentUploadedOriginalComponentModel.getAttachmentName(), true)).trigger();
        add(new VerifyLocalUpcomingTasksListIsNotEmptyInTheWidgetFeature()).trigger();

    }

}