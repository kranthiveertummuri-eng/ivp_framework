package web.promethium.localmanagement.V8;

import data.SystemProperties;
import data.constans.UIStrings;
import data.dto.LocalEventProductAssessmentsFieldsBooleanDto;
import data.dto.LocalNarrativeAndCaseCommentsFieldsBooleanDto;
import data.dto.LocalPackageFieldsBooleanDto;
import data.dto.LocalProductFieldsBooleanDto;
import data.enums.AppUser;
import data.enums.caseintake.EventEncodingTerms;
import data.enums.caseintake.ProductEncodingTerms;
import data.enums.caseintake.StorageFileName;
import data.enums.salesforce.SfAppName;
import data.models.caseintake.*;
import data.models.caseprocessing.LocalEventComponentModel;
import data.models.caseprocessing.LocalNarrativeAndCaseCommentsComponentModel;
import data.models.caseprocessing.LocalPackageModel;
import data.models.caseprocessing.LocalProductModel;
import data.picklists.*;
import domain.web.featuresimpl.api.CreateCaseFeature;
import domain.web.featuresimpl.caseintake.attachment.CreateAttachmentFromCasePageFeature;
import domain.web.featuresimpl.caseintake.attachment.VerifyIfAttachmentPresentOnCasePageFeature;
import domain.web.featuresimpl.caseintake.case_narrative.EditNarrativeAndCaseComment;
import domain.web.featuresimpl.caseintake.event.EncodeEventAndSaveFeature;
import domain.web.featuresimpl.caseintake.product.EncodeProductViaEnterAndVerifyEncoding_Impl;
import domain.web.featuresimpl.caseintake.reporter.CreateReporterThroughUI_Impl;
import domain.web.featuresimpl.caseprocessing.ClickLocalManagementInNavigationMenuFeature;
import domain.web.featuresimpl.caseprocessing.NavigateToCase;
import domain.web.featuresimpl.caseprocessing.localmanagement.*;
import domain.web.featuresimpl.globalheader.AssignToSelfThroughMultifunctionalMenu_Impl;
import domain.web.featuresimpl.salesforce.login.LoginAndSwitchApp_Impl;
import domain.web.featuresimpl.technetium.task.CreateTask;
import helpers.DateHelper;
import io.qameta.allure.TmsLink;
import io.qameta.allure.TmsLinks;
import org.assertj.core.internal.bytebuddy.utility.RandomString;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;
import web.salesforce.NoLoginWebTest;

import java.util.Map;

import static data.picklists.CountrySnowflake.US;

public class ELEM_158892_Verify_UI_Changes_On_Local_COI extends NoLoginWebTest {
    private LocalPackageFieldsBooleanDto localPackageFieldsBooleanDto;
    private LocalPackageModel localPackageModel;
    private LocalEventComponentModel localEventComponentModel;
    private LocalEventProductAssessmentsFieldsBooleanDto localEventProductAssessmentsFieldsBooleanDto;
    private LocalNarrativeAndCaseCommentsFieldsBooleanDto localNarrativeAndCaseCommentsFieldsBooleanDto;
    private LocalProductFieldsBooleanDto localProductFieldsEnabledBooleanDto;
    private LocalNarrativeAndCaseCommentsComponentModel localNarrativeAndCaseCommentsComponentModel;
    private NarrativeCaseCommentsModel narrativeCaseCommentsModel;
    private LocalProductModel localProductModel;
    private final String localPacketPageTitle = "Local Package - United States";
    private final String taskSubject = "Close Case";
    private final String taskDescription = RandomString.make(15);
    private final String productNameAsReportedVaccine = ProductEncodingTerms.COVISHIELD;
    private final String productNameVaccine = ProductEncodingTerms.VAXZEVRIA;
    private final String epaEventName = EventEncodingTerms.PYREXIA;
    private ReportersComponentModel reportersComponentModel;
    private AttachmentComponentModel attachmentUploadedOriginalComponentModel;

    private CaseComponentModel caseModel;
    private final String productNameAsReported1 = ProductEncodingTerms.WONDER_FLOSSER_CA;
    private final String productNameAsReported2 = ProductEncodingTerms.COVISHIELD;
    private final String eventNameAsReported = EventEncodingTerms.FEVER;
    private TaskComponentModel taskModel;
    private Map<String, String> linksAndExpectedPageHeaders;
    private String attachmentFilePath = SystemProperties.EMAIL_ATTACHMENTS_FOLDER_PATH + StorageFileName.CIOMS.getName();


    @BeforeClass(alwaysRun = true)
    public void beforeClass_ELEM_158892_CP() {
        caseModel = CaseComponentModel.builder()
                .caseOwner(AppUser.CASE_PROCESSING_SUPERVISOR)
                .countryOfIncidence(CountrySnowflake.US)
                .caseType(CaseTypeSnowflake.SOLICITED)
                .caseCategory(CaseCategorySnowflake.CLINICAL_TRIAL)
                .periodicReportingCaseType(PeriodicReportingCaseTypeSnowflake.CT_SPON)
                .businessUnit(BusinessUnit.BU_US_GBL)
                .build();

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
                .country(CountrySnowflake.US.getLabelLocalized())
                .localLanguageForReporting("")
                .caseVersion(InitialFollowUp.INITIAL.getText())
                .manufacturerReceiptDate(DateHelper.getCurrentDate())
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

        narrativeCaseCommentsModel = NarrativeCaseCommentsModel.builder()
                .caseNarrative("Case Narrative")
                .narrativeSupplement("Narrative Supplement")
                .reporterComment("Reporter Comments")
                .build();

        localProductFieldsEnabledBooleanDto = LocalProductFieldsBooleanDto.builder()
                .productName(false)
                .approvalName(false)
                .productIndicator(false)
                .productCategory(false)
                .build();

        localProductModel = LocalProductModel.builder()
                .productName(productNameVaccine)
                .approvalNameFormula(ProductEncodingTerms.COVISHIELD)
                .productIndicator(ProductIndicatorSnowflake.VACCINE.name())
                .productCategory(ProductEncodingTerms.VACCINE)
                .build();

        taskModel = TaskComponentModel.builder()
                .subject(taskSubject)
                .priority(TaskPriority.HIGH)
                .description(taskDescription)
                .build();

        reportersComponentModel = ReportersComponentModel.builder()
                .country(US)
                .primaryReporter(true)
                .build();

        attachmentUploadedOriginalComponentModel = AttachmentComponentModel.builder()
                .attachmentName(StorageFileName.CIOMS.getName())
//                .attachments("000")
                .containsPII(false)
                .build();

        linksAndExpectedPageHeaders = Map.of(
                UIStrings.GLOBAL_CASE, Section.CASE_OVERVIEW.getValue(),
                UIStrings.LOCAL_MANAGEMENT, UIStrings.LOCAL_MANAGEMENT
        );
    }


    @TmsLinks({@TmsLink("ELEM-158892")})
    @Test(groups = {"ELEM-158892", "SanityV8", "English", "V8", "Promethium"},
            description = "To verify the UI changes on LOCAL-COI.")
    public void ELEM158892_CP() {

        //Step 1
        add(new LoginAndSwitchApp_Impl(AppUser.CASE_PROCESSING_SUPERVISOR, SfAppName.CASE_PROCESSING)).trigger();
        add(new CreateCaseFeature(caseModel)).trigger();
        add(new NavigateToCase(caseModel.getCaseId())).trigger();
        add(new EncodeProductViaEnterAndVerifyEncoding_Impl(ProductTypeSnowflake.COMPANY_SUSPECT, productNameAsReported1)).trigger();
        add(new EncodeProductViaEnterAndVerifyEncoding_Impl(ProductTypeSnowflake.COMPANY_SUSPECT, productNameAsReported2)).trigger();
        add(new EncodeEventAndSaveFeature(eventNameAsReported)).trigger();
        add(new CreateReporterThroughUI_Impl(reportersComponentModel)).trigger();
        add(new EditNarrativeAndCaseComment(narrativeCaseCommentsModel)).trigger();

        //Step 2
        add(new ClickLocalManagementInNavigationMenuFeature()).trigger();
        add(new ClickCaseInGridThatContainsCellOnLocalManagementPage(UIStrings.COUNTRY_OF_INCIDENCE__LOWERCASE_OF, CountrySnowflake.US.getLabelLocalized())).trigger();

        //Step 3
        add(new VerifyLocalHeaderTitleFeature(localPacketPageTitle)).trigger();

       //Step 4
        add(new VerifyLocalPackageFieldsEnabledFeature(localPackageFieldsBooleanDto)).trigger();

        //Step 5, 6, 7
        add(new VerifyLocalPackageFieldsFeature(localPackageModel.builder()
                .csrLocalID(caseModel.getCaseNumber()+ "-" + CountrySnowflake.US.getCode()).build())).trigger();

        //Step 8
        add(new VerifyLocalEventFieldsFeature(localEventComponentModel)).trigger();

        //Step 9
        add(new VerifyLocalEventProductAssessmentFieldsEnabledFeature(epaEventName, localEventProductAssessmentsFieldsBooleanDto)).trigger();

        //Step 10
        add(new VerifyLocalCaseNarrativeFieldsEnabledFeature(localNarrativeAndCaseCommentsFieldsBooleanDto)).trigger();
        add(new VerifyLocalCaseNarrativeFieldsFeature(localNarrativeAndCaseCommentsComponentModel)).trigger();

        //Step 11
        add(new VerifyLocalProductFieldsEnabledFeature(productNameAsReportedVaccine, localProductFieldsEnabledBooleanDto)).trigger();
        add(new VerifyLocalProductFieldsFeature(productNameAsReportedVaccine, localProductModel)).trigger();

        //Step 12
        add(new AssignToSelfThroughMultifunctionalMenu_Impl()).trigger();
        add(new CreateTask(taskModel)).trigger();

        //Step 13
        add(new VerifyLocalQuickLinksFeature(linksAndExpectedPageHeaders)).trigger();

        //STep 14
        add(new CreateAttachmentFromCasePageFeature(attachmentUploadedOriginalComponentModel, attachmentFilePath)).trigger();
        add(new VerifyIfAttachmentPresentOnCasePageFeature(attachmentUploadedOriginalComponentModel.getAttachmentName(), true)).trigger();

        //Step 15
        add(new VerifyLocalUpcomingTasksListIsNotEmptyInTheWidgetFeature()).trigger();
    }

}