package web.Chromium.Intake.case_merge;

import data.dto.ReportFieldsDto;
import data.enums.AppUser;
import data.enums.caseintake.MarketedDevice;
import data.enums.caseintake.MarketedDrug;
import data.enums.salesforce.SfAppName;
import data.models.caseintake.*;
import data.picklists.InitialFollowUp;
import data.picklists.Justification;
import data.picklists.RelationshipStatus;
import data.picklists.Section;
import db.labels.UiSheetLabelsFromSnowflake_A_C;
import db.labels.UiSheetLabelsFromSnowflake_D_L;
import db.labels.UiSheetLabelsFromSnowflake_M_Z;
import domain.web.featuresimpl.caseintake.intakeitems.*;
import domain.web.featuresimpl.chromium.*;
import domain.web.featuresimpl.salesforce.login.LoginAndSwitchApp_Impl;
import domain.web.featuresimpl.salesforce.login.LoginAnotherUserFeature;
import domain.web.pageobjects.pages.CaseIntakePageFactory;
import domain.web.pageobjects.pages.CaseProcessingPageFactory;
import io.qameta.allure.Description;
import io.qameta.allure.TmsLink;
import io.qameta.allure.TmsLinks;
import io.restassured.response.Response;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;
import reporting.CustomOperations.DataInsert_ExtentReport;
import synapsert.models.TestArtifactsCollection;
import utils.DateUtil;
import utils.TestData;
import web.salesforce.NoLoginWebTest;

import java.io.File;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

import static data.constans.UIStrings.C;
import static data.constans.UIStrings.I;

public class ELEM_157861_VerifyCaseOverviewAndProductFieldsInScreensAndReports extends NoLoginWebTest {
    private IntakeComponentModel intakeModel;
    private CaseComponentModel caseModel;
    private ReportFieldsDto initialPartnerReceiptDateReportDto;
    private ReportFieldsDto latestPartnerReceiptDateReportDto;
    private ReportFieldsDto contactNameReportDto;
    private ReportFieldsDto routeOfAdministrationEDQMReportDto;
    private ReportFieldsDto formulationEDQMReportDto;
    private ReportFieldsDto parentRouteOfAdministrationEDQMReportDto;
    private String initialPartnerReceiptDateFieldLabel;
    private String latestPartnerReceiptDateFieldLabel;
    private String contactNameFieldLabel;
    private String routeOfAdministrationEDQMFieldLabel;
    private String parentRouteOfAdministrationEDQMFieldLabel;
    private String parentRouteOfAdministrationFieldLabel;
    private String formulationEDQMFieldLabel;
    private InitialFollowUpComponentModel initialFollowUpModel;
    private String edqmFieldLabel = "(EDQM)";
    private String initialPartnerReceiptDate = "01-JAN-2023 12:00 AM";
    private String initialPartnerReceiptDDMMYYYYDate ="01-JAN-2023";
    private String latestPartnerReceiptDate = "01-DEC-2022 12:00 AM";
    private String latestPartnerReceiptDDMMYYYYDate = "01-DEC-2022";
    private String initialPartnerReceiptDateDeltaJson = "2023-01-01T00:00:00.000Z";
    private String latestPartnerReceiptDateJson = "2022-12-01T00:00:00.000Z";
    private String contactNameCase = "Contact1";
    private String contactNameIntake = "Contact2";
    private String EDQMCase = "20062000";
    private String EDQMIntake = "20003000";
    private String formulationEDQMCase = "Formulation1";
    private String formulationEDQMIntake = "Formulation2";
    private List<ProductComponentModel> productModelDrug = new ArrayList<>();
    private List<ProductComponentModel> productModelDevice = new ArrayList<>();

    @BeforeClass(alwaysRun = true)
    public void beforeClass_ELEM_157861() {

        caseModel = CaseComponentModel.builder()
                .caseId(String.valueOf(TestData.csvMap.get("ELEM-157861-CASE01").getCSR_ID().get(0)))
                .caseNumber(String.valueOf(TestData.csvMap.get("ELEM-157861-CASE01").getCSR_NUMBER().get(0)))
                .build();

        intakeModel = IntakeComponentModel.builder()
                .intakeId(String.valueOf(TestData.csvMap.get("ELEM-157861-INTAKE01").getINTAKE_ID().get(0)))
                .intakeNumber(String.valueOf(TestData.csvMap.get("ELEM-157861-INTAKE01").getINTAKE_NUMBER().get(0)))
                .build();

        initialPartnerReceiptDateFieldLabel = UiSheetLabelsFromSnowflake_D_L.INITIAL_PARTNER_RECEIPT_DATE__CASE_OVERVIEW__INITIAL_FOLLOW_UP.getLocalizedLabel();
        latestPartnerReceiptDateFieldLabel = UiSheetLabelsFromSnowflake_D_L.LATEST_PARTNER_RECEIPT_DATE__CASE_OVERVIEW__INITIAL_FOLLOW_UP.getLocalizedLabel();
        contactNameFieldLabel = UiSheetLabelsFromSnowflake_A_C.CONTACT_NAME__DEVICE__MANUFACTURER_DETAILS.getLocalizedLabel();
        routeOfAdministrationEDQMFieldLabel = UiSheetLabelsFromSnowflake_M_Z.ROUTE_OF_ADMINISTRATION_EDQM__DRUG_VACCINE_COSMETIC__DOSAGE_INFORMATION.getLocalizedLabel();
        parentRouteOfAdministrationEDQMFieldLabel = UiSheetLabelsFromSnowflake_M_Z.PARENT_ROUTE_OF_ADMINISTRATION_EDQM__DRUG_VACCINE_COSMETIC__DOSAGE_INFORMATION.getLocalizedLabel();
        formulationEDQMFieldLabel = UiSheetLabelsFromSnowflake_D_L.FORMULATION_EDQM__DRUG_VACCINE_COSMETIC__PRODUCT_INFORMATION.getLocalizedLabel();

        initialPartnerReceiptDateReportDto = ReportFieldsDto.builder()
                .section(Section.CASE_OVERVIEW.getValue())
                .subsection(Section.CASE_OVERVIEW.getValue())
                .fieldLabel(initialPartnerReceiptDateFieldLabel)
                .caseValue(initialPartnerReceiptDate)
                .intakeValue(initialPartnerReceiptDate)
                .build();

        latestPartnerReceiptDateReportDto = ReportFieldsDto.builder()
                .section(Section.CASE_OVERVIEW.getValue())
                .subsection(Section.CASE_OVERVIEW.getValue())
                .fieldLabel(latestPartnerReceiptDateFieldLabel)
                .caseValue(latestPartnerReceiptDate)
                .intakeValue(latestPartnerReceiptDate)
                .build();

        contactNameReportDto = ReportFieldsDto.builder()
                .section(Section.PRODUCT.getValue())
                .subsection(productInformationSubsection1Name)
                .fieldLabel(contactNameFieldLabel)
                .caseValue(contactNameCase)
                .intakeValue(contactNameIntake)
                .build();

        formulationEDQMReportDto = ReportFieldsDto.builder()
                .section(Section.PRODUCT.getValue())
                .subsection(productInformationSubsection1Name)
                .fieldLabel(formulationEDQMFieldLabel)
                .caseValue(formulationEDQMCase)
                .intakeValue(formulationEDQMIntake)
                .build();

        parentRouteOfAdministrationEDQMReportDto = ReportFieldsDto.builder()
                .section(Section.PRODUCT.getValue())
                .subsection(productName2)
                .fieldLabel(parentRouteOfAdministrationEDQMFieldLabel)
                .caseValue(EDQMCase)
                .intakeValue(EDQMIntake)
                .build();

        routeOfAdministrationEDQMReportDto = ReportFieldsDto.builder()
                .section(Section.PRODUCT.getValue())
                .subsection(productInformationSubsection2Name)
                .fieldLabel(routeOfAdministrationEDQMFieldLabel)
                .caseValue(EDQMCase)
                .intakeValue(EDQMIntake).build();

        initialFollowUpModel = InitialFollowUpComponentModel.builder()
                .initialPartnerReceiptDateDate(DateUtil.convertInputDateToLocalDate(initialPartnerReceiptDDMMYYYYDate))
                .latestPartnerReceiptDateDate(DateUtil.convertInputDateToLocalDate(latestPartnerReceiptDDMMYYYYDate))
                .initialFollowUp(InitialFollowUp.INITIAL)
                .build();

        parentRouteOfAdministrationFieldLabel = UiSheetLabelsFromSnowflake_M_Z.PARENT_ROUTE_OF_ADMINISTRATION__DRUG_VACCINE_COSMETIC__DOSAGE_INFORMATION.getLocalizedLabel();
        productModelDrug.add(ProductComponentModel.builder().formulationEDQM(formulationEDQMIntake).productNameAsReported(MarketedDrug.WONDER_DRUG_US_COMBO.getValue()).dosageModel(DosageComponentModel.builder().routeOfAdministrationEDQM(EDQMIntake).parentRouteOfAdministrationEDQM(EDQMIntake).build()).build());
        productModelDevice.add(ProductComponentModel.builder().productNameAsReported(MarketedDevice.SOLOSTAR_300.getValue()).contactName(contactNameIntake).build());
     }

    List<String> sectionsToScroll = List.of(Section.STUDY.getValue(),
            Section.REPORTER.getValue(),
            Section.PATIENT.getValue(),
            Section.EVENTS.getValue(),
            Section.PRODUCT.getValue());

    private int rowNumber1 = 1;
    private String contactNameField = "csr_product[1].device_manufacturer_contact.text_en";
    private String routeOfAdministrationEDQMField = "csr_product[0].csr_prod_drug_dosage[0].route_text";
    private String parentRouteOfAdministrationEDQMField = "csr_product[0].csr_prod_drug_dosage[0].parent_route_text";
    private String latestPartnerReceiptDateField = "csr_version[0].partner_receipt_date_followup";
    private String initialPartnerReceiptDateField = "csr_version[0].partner_receipt_date_initial";
    private int columIndex1 = 1;
    private int columIndex2 = 2;
    private String productName1 = "Product #1";
    private String productName2 = "Product #2";
    private String productName3 = "Product #3";
    private String productName4 = "Product #4";
    private String productInformationSubsection1Name = "Product Information #1";
    private String productInformationSubsection2Name = "Product Information #2";
    private String productInformationSubsection3Name = "Product Information #3";
    private String productInformationSubsection4Name = "Product Information #4";
    private String product2DosageSubsection1Name = "Dosage Information #1";
    private String initialFollowUpSubsection1Name = "Initial / Follow Up Information #1";
    private String initialFollowUpSubsection2Name = "Initial / Follow Up Information #2";

    @TmsLinks({@TmsLink("ELEM-157861")})
    @Description("FCCM | Full IVP | Active | Un-Matched | Product & Case Overview Section | Verify the fields are available in Case Compare screen, Difference Report and Summary report")
    @Test(groups = {"ELEM-157861", "Sanity", "Regression", "Formal", "V8"})
    public void ELEM_157861() {

        add(new LoginAndSwitchApp_Impl(AppUser.CASE_INTAKE_US_SUPERVISOR, SfAppName.CASE_INTAKE)).trigger();
        add(new NavigateToIntake_Impl(intakeModel.getIntakeId())).trigger();
        add(new LaunchDuplicateSearchAndSearchCaseByNumberAndClickOnCompareButtonFeature(caseModel.getCaseNumber())).trigger();
        add(new VerifyUnmatchedFieldValuesForCaseOrIntakeOnCaseCompareFeature(Section.CASE_OVERVIEW.getValue(), Section.CASE_OVERVIEW.getValue(), initialPartnerReceiptDateFieldLabel, initialPartnerReceiptDate, columIndex1)).trigger();
        add(new VerifyUnmatchedFieldValuesForCaseOrIntakeOnCaseCompareFeature(Section.CASE_OVERVIEW.getValue(), Section.CASE_OVERVIEW.getValue(), latestPartnerReceiptDateFieldLabel, latestPartnerReceiptDate, columIndex1)).trigger();
        add(new VerifyNewFieldValuesForCaseOrIntakeOnCaseCompareFeature(Section.CASE_OVERVIEW.getValue(), Section.CASE_OVERVIEW.getValue(), initialPartnerReceiptDateFieldLabel, initialPartnerReceiptDate, columIndex1 )).trigger();
        add(new VerifyNewFieldValuesForCaseOrIntakeOnCaseCompareFeature(Section.CASE_OVERVIEW.getValue(), Section.CASE_OVERVIEW.getValue(), latestPartnerReceiptDateFieldLabel, latestPartnerReceiptDate, columIndex1)).trigger();
        add(new VerifyUnmatchedFieldValuesForCaseOrIntakeOnCaseCompareFeature(Section.PRODUCT.getValue(), productName1, contactNameFieldLabel, contactNameCase, columIndex1)).trigger();
        add(new VerifyUnmatchedFieldValuesForCaseOrIntakeOnCaseCompareFeature(Section.PRODUCT.getValue(), productName2, formulationEDQMFieldLabel , formulationEDQMCase, columIndex1)).trigger();
        add(new VerifyUnmatchedFieldValuesForCaseOrIntakeOnCaseCompareFeature(Section.PRODUCT.getValue(), productName2, routeOfAdministrationEDQMFieldLabel, EDQMCase, columIndex1)).trigger();
        add(new VerifyUnmatchedFieldValuesForCaseOrIntakeOnCaseCompareFeature(Section.PRODUCT.getValue(), productName2, parentRouteOfAdministrationEDQMFieldLabel, EDQMCase, columIndex1)).trigger();
        add(new VerifyNewFieldValuesForCaseOrIntakeOnCaseCompareFeature(Section.PRODUCT.getValue(), productName3, contactNameFieldLabel, contactNameIntake, columIndex1)).trigger();
        add(new VerifyNewFieldValuesForCaseOrIntakeOnCaseCompareFeature(Section.PRODUCT.getValue(), productName4, formulationEDQMFieldLabel, formulationEDQMIntake, columIndex1)).trigger();
        add(new VerifyNewFieldValuesForCaseOrIntakeOnCaseCompareFeature(Section.PRODUCT.getValue(), productName4, routeOfAdministrationEDQMFieldLabel, EDQMIntake, columIndex1)).trigger();
        add(new VerifyNewFieldValuesForCaseOrIntakeOnCaseCompareFeature(Section.PRODUCT.getValue(), productName4, parentRouteOfAdministrationEDQMFieldLabel, EDQMIntake, columIndex1)).trigger();

        add(new SwitchToDifferenceReportAndVerifyItOpenedFeature()).trigger();

        File differenceReport = CaseProcessingPageFactory.getCaseProcessingComponents().downloadSummaryReport();
        TestArtifactsCollection.addingArtifact("ELEM-157861", differenceReport.getName());

        add(new VerifyFieldValuesForCaseOrIntakeOnDifferenceOrSummaryReportFeature(Section.CASE_OVERVIEW.getValue(), initialFollowUpSubsection1Name, initialPartnerReceiptDateFieldLabel, initialPartnerReceiptDate, columIndex1)).trigger();
        add(new VerifyUnmatchedFieldsRedForCaseAndIntakeOnDifferenceReportFeature(differenceReport, initialPartnerReceiptDateFieldLabel, columIndex1)).trigger();
        add(new VerifyFieldValuesForCaseOrIntakeOnDifferenceOrSummaryReportFeature(Section.CASE_OVERVIEW.getValue(), initialFollowUpSubsection1Name, latestPartnerReceiptDateFieldLabel, latestPartnerReceiptDate, columIndex1)).trigger();
        add(new VerifyUnmatchedFieldsRedForCaseAndIntakeOnDifferenceReportFeature(differenceReport,  latestPartnerReceiptDateFieldLabel, columIndex1)).trigger();
        add(new VerifyFieldValuesForCaseOrIntakeOnDifferenceOrSummaryReportFeature(Section.CASE_OVERVIEW.getValue(), initialFollowUpSubsection2Name, initialPartnerReceiptDateFieldLabel, initialPartnerReceiptDate, columIndex1)).trigger();
        add(new VerifyNewFieldsGreenForCaseAndIntakeOnDifferenceReportFeature(differenceReport, initialPartnerReceiptDateFieldLabel, columIndex2)).trigger();
        add(new VerifyFieldValuesForCaseOrIntakeOnDifferenceOrSummaryReportFeature(Section.CASE_OVERVIEW.getValue(), initialFollowUpSubsection2Name, latestPartnerReceiptDateFieldLabel, latestPartnerReceiptDate, columIndex1)).trigger();
        add(new VerifyNewFieldsGreenForCaseAndIntakeOnDifferenceReportFeature(differenceReport,  latestPartnerReceiptDateFieldLabel, columIndex2)).trigger();
        add(new ScrollToSectionOfReportFeature(sectionsToScroll)).trigger();

        add(new ScrollToSectionOfReportFeature(Collections.singletonList(productInformationSubsection1Name))).trigger();
        add(new VerifyFieldValuesForCaseOrIntakeOnDifferenceOrSummaryReportFeature(Section.PRODUCT.getValue(), productInformationSubsection1Name,contactNameFieldLabel,contactNameCase, columIndex1)).trigger();
        add(new VerifyUnmatchedFieldsRedForCaseAndIntakeOnDifferenceReportFeature(differenceReport, contactNameFieldLabel, columIndex1)).trigger();

        add(new ScrollToSectionOfReportFeature(Collections.singletonList(productInformationSubsection2Name))).trigger();
        add(new VerifyFieldValuesForCaseOrIntakeOnDifferenceOrSummaryReportFeature(Section.PRODUCT.getValue(), productInformationSubsection2Name,formulationEDQMFieldLabel,formulationEDQMCase, columIndex1)).trigger();
        add(new VerifyUnmatchedFieldsRedForCaseAndIntakeOnDifferenceReportFeature(differenceReport, formulationEDQMFieldLabel, columIndex1)).trigger();
        add(new VerifyFieldValuesForCaseOrIntakeOnDifferenceOrSummaryReportFeature(Section.PRODUCT.getValue(), product2DosageSubsection1Name, routeOfAdministrationEDQMFieldLabel, EDQMCase, columIndex1)).trigger();
        add(new VerifyUnmatchedFieldsRedForCaseAndIntakeOnDifferenceReportFeature(differenceReport, routeOfAdministrationEDQMFieldLabel, columIndex1)).trigger();
        add(new VerifyFieldValuesForCaseOrIntakeOnDifferenceOrSummaryReportFeature(Section.PRODUCT.getValue(), product2DosageSubsection1Name, parentRouteOfAdministrationEDQMFieldLabel, EDQMCase, columIndex1)).trigger();
        add(new VerifyUnmatchedFieldsRedForCaseAndIntakeOnDifferenceReportFeature(differenceReport,  parentRouteOfAdministrationEDQMFieldLabel, columIndex1)).trigger();

        add(new ScrollToSectionOfReportFeature(Collections.singletonList(productInformationSubsection3Name))).trigger();
        add(new VerifyFieldValuesForCaseOrIntakeOnDifferenceOrSummaryReportFeature(Section.PRODUCT.getValue(), productInformationSubsection3Name,contactNameFieldLabel,contactNameIntake, columIndex1)).trigger();
        add(new VerifyNewFieldsGreenForCaseAndIntakeOnDifferenceReportFeature(differenceReport, contactNameFieldLabel, columIndex2)).trigger();

        add(new ScrollToSectionOfReportFeature(Collections.singletonList(productInformationSubsection4Name))).trigger();
        add(new VerifyFieldValuesForCaseOrIntakeOnDifferenceOrSummaryReportFeature(Section.PRODUCT.getValue(), productInformationSubsection4Name, formulationEDQMFieldLabel, formulationEDQMIntake, columIndex1)).trigger();
        add(new VerifyNewFieldsGreenForCaseAndIntakeOnDifferenceReportFeature(differenceReport, formulationEDQMFieldLabel, columIndex2)).trigger();
        add(new VerifyFieldValuesForCaseOrIntakeOnDifferenceOrSummaryReportFeature(Section.PRODUCT.getValue(), productInformationSubsection4Name, parentRouteOfAdministrationEDQMFieldLabel, EDQMIntake, columIndex1)).trigger();
        add(new VerifyNewFieldsGreenForCaseAndIntakeOnDifferenceReportFeature(differenceReport, routeOfAdministrationEDQMFieldLabel, columIndex2)).trigger();
        add(new VerifyFieldValuesForCaseOrIntakeOnDifferenceOrSummaryReportFeature(Section.PRODUCT.getValue(), productInformationSubsection4Name, parentRouteOfAdministrationEDQMFieldLabel, EDQMIntake, columIndex1)).trigger();
        add(new VerifyNewFieldsGreenForCaseAndIntakeOnDifferenceReportFeature(differenceReport,  parentRouteOfAdministrationEDQMFieldLabel, columIndex2)).trigger();

        add(new SwitchToCaseComparisonTabFeature()).trigger();
        add(new SelectRelationshipStatusAndProvideJustificationFeature(RelationshipStatus.SUSPECTED_FOLLOW_UP, Justification.INCOMING_FILE_IS_NOT_RELATED_TO_EXISTING_CASE_SELECTED)).trigger();
        add(new WaitUntilFollowUpCreatedFeature(intakeModel.getIntakeId(), AppUser.CASE_INTAKE_US_SUPERVISOR)).trigger();
        add(new ChangeCaseOwnerFeature(caseModel.getCaseId(), AppUser.CASE_PROCESSING_SUPERVISOR)).trigger();
        add(new LoginAnotherUserFeature(AppUser.CASE_PROCESSING_SUPERVISOR)).trigger();
        add(new OpenCaseProcessingAppAndOpenCaseByIdFeature(caseModel.getCaseId())).trigger();
        add(new VerifyPresenceOfFollowUpReceivedNotificationFeature()).trigger();
        add(new ClickOnFollowUpReceivedNotificationFeature()).trigger();
        add(new OpenCaseComparisonFeature()).trigger();
        add(new VerifyUnmatchedFieldValuesForCaseOrIntakeOnCaseCompareFeature(Section.CASE_OVERVIEW.getValue(), Section.CASE_OVERVIEW.getValue(), initialPartnerReceiptDateFieldLabel, initialPartnerReceiptDate, columIndex1)).trigger();
        add(new VerifyUnmatchedFieldValuesForCaseOrIntakeOnCaseCompareFeature(Section.CASE_OVERVIEW.getValue(), Section.CASE_OVERVIEW.getValue(), latestPartnerReceiptDateFieldLabel, latestPartnerReceiptDate, columIndex1)).trigger();
        add(new VerifyNewFieldValuesForCaseOrIntakeOnCaseCompareFeature(Section.CASE_OVERVIEW.getValue(), Section.CASE_OVERVIEW.getValue(), initialPartnerReceiptDateFieldLabel, initialPartnerReceiptDate, columIndex1 )).trigger();
        add(new VerifyNewFieldValuesForCaseOrIntakeOnCaseCompareFeature(Section.CASE_OVERVIEW.getValue(), Section.CASE_OVERVIEW.getValue(), latestPartnerReceiptDateFieldLabel, latestPartnerReceiptDate, columIndex1)).trigger();
        add(new VerifyUnmatchedFieldValuesForCaseOrIntakeOnCaseCompareFeature(Section.PRODUCT.getValue(), productName1, contactNameFieldLabel, contactNameCase, columIndex1)).trigger();
        add(new VerifyUnmatchedFieldValuesForCaseOrIntakeOnCaseCompareFeature(Section.PRODUCT.getValue(), productName2, formulationEDQMFieldLabel , formulationEDQMCase, columIndex1)).trigger();
        add(new VerifyUnmatchedFieldValuesForCaseOrIntakeOnCaseCompareFeature(Section.PRODUCT.getValue(), productName2, routeOfAdministrationEDQMFieldLabel, EDQMCase, columIndex1)).trigger();
        add(new VerifyUnmatchedFieldValuesForCaseOrIntakeOnCaseCompareFeature(Section.PRODUCT.getValue(), productName2, parentRouteOfAdministrationEDQMFieldLabel, EDQMCase, columIndex1)).trigger();
        add(new VerifyNewFieldValuesForCaseOrIntakeOnCaseCompareFeature(Section.PRODUCT.getValue(), productName3, contactNameFieldLabel, contactNameIntake, columIndex1)).trigger();
        add(new VerifyNewFieldValuesForCaseOrIntakeOnCaseCompareFeature(Section.PRODUCT.getValue(), productName4, formulationEDQMFieldLabel, formulationEDQMIntake, columIndex1)).trigger();
        add(new VerifyNewFieldValuesForCaseOrIntakeOnCaseCompareFeature(Section.PRODUCT.getValue(), productName4, routeOfAdministrationEDQMFieldLabel, EDQMIntake, columIndex1)).trigger();
        add(new VerifyNewFieldValuesForCaseOrIntakeOnCaseCompareFeature(Section.PRODUCT.getValue(), productName4, parentRouteOfAdministrationEDQMFieldLabel, EDQMIntake, columIndex1)).trigger();
        add(new SelectRelationshipStatusAndProvideJustificationFeature(RelationshipStatus.PROCEED_TO_MERGE, Justification.INCOMING_FILE_CONTAINS_FOLLOWUP_INFORMATION_TO_EXISTING_CASE_SELECTED)).trigger();
        add(new VerifyCaseMergeScreenDisplayedFeature()).trigger();
        add(new SelectRecordWithNameOnCaseCompareFeature(Section.CASE_OVERVIEW.getValue())).trigger();
        add(new VerifyToggleButtonNotPresentForFieldFeature(initialPartnerReceiptDateFieldLabel)).trigger();
        add(new VerifyToggleButtonNotPresentForFieldFeature(latestPartnerReceiptDateFieldLabel)).trigger();
        add(new ExpandSectionOnCaseCompareFeature(Section.PRODUCT.getValue())).trigger();
        add(new SelectRecordWithNameOnCaseCompareFeature(productName1)).trigger();
        add(new VerifyToggleButtonNotSelectedForFieldFeature(contactNameFieldLabel)).trigger();
        add(new SelectRecordWithNameOnCaseCompareFeature(productName2)).trigger();
        add(new VerifyToggleButtonNotPresentForFieldFeature(formulationEDQMFieldLabel)).trigger();
        add(new VerifyToggleButtonNotPresentForFieldFeature(routeOfAdministrationEDQMFieldLabel)).trigger();
        add(new VerifyToggleButtonNotPresentForFieldFeature(parentRouteOfAdministrationEDQMFieldLabel)).trigger();
        add(new SelectRecordWithNameOnCaseCompareFeature(productName3)).trigger();
        add(new VerifyToggleButtonSelectedForFieldFeature(contactNameFieldLabel)).trigger();
        add(new SelectRecordWithNameOnCaseCompareFeature(productName4)).trigger();
        add(new VerifyToggleButtonNotPresentForFieldFeature(formulationEDQMFieldLabel)).trigger();
        add(new VerifyToggleButtonNotPresentForFieldFeature(routeOfAdministrationEDQMFieldLabel)).trigger();
        add(new VerifyToggleButtonNotPresentForFieldFeature(parentRouteOfAdministrationEDQMFieldLabel)).trigger();
        add(new ClickOnCreateFollowUpAndAcceptPopUpFeature()).trigger();
        add(new VerifyFollowUpCreatedNotificationFeature()).trigger();
//        add(new VerifyInitialFollowUpFieldsFullViewFeature(initialFollowUpModel)).trigger();
        add(new VerifyProductAllFieldsFeature(productModelDrug)).trigger();
        add(new VerifyProductAllFieldsFeature(productModelDevice)).trigger();

        add(new ClickOnDocumentNameAndSwitchToSecondTabFeature()).trigger();

        add(new VerifyFieldValuesForCaseOrIntakeOnDifferenceOrSummaryReportFeature(Section.CASE_OVERVIEW.getValue(), initialFollowUpSubsection1Name, initialPartnerReceiptDateFieldLabel, initialPartnerReceiptDate, columIndex1)).trigger();
        add(new VerifyFieldValuesForCaseOrIntakeOnDifferenceOrSummaryReportFeature(Section.CASE_OVERVIEW.getValue(), initialFollowUpSubsection1Name, latestPartnerReceiptDateFieldLabel, latestPartnerReceiptDate, columIndex1)).trigger();
        add(new VerifyFieldValuesForCaseOrIntakeOnDifferenceOrSummaryReportFeature(Section.CASE_OVERVIEW.getValue(), initialFollowUpSubsection2Name, initialPartnerReceiptDateFieldLabel, initialPartnerReceiptDate, columIndex1)).trigger();
        add(new VerifyFieldValuesForCaseOrIntakeOnDifferenceOrSummaryReportFeature(Section.CASE_OVERVIEW.getValue(), initialFollowUpSubsection2Name, latestPartnerReceiptDateFieldLabel, latestPartnerReceiptDate, columIndex1)).trigger();
        add(new ScrollToSectionOfReportFeature(sectionsToScroll)).trigger();
        add(new VerifyFieldValuesForCaseOrIntakeOnDifferenceOrSummaryReportFeature(Section.PRODUCT.getValue(), productInformationSubsection1Name, contactNameFieldLabel, contactNameCase, columIndex1)).trigger();
        add(new VerifyFieldValuesForCaseOrIntakeOnDifferenceOrSummaryReportFeature(Section.PRODUCT.getValue(), productInformationSubsection2Name, formulationEDQMFieldLabel, formulationEDQMCase, columIndex1)).trigger();
        add(new VerifyFieldValuesForCaseOrIntakeOnDifferenceOrSummaryReportFeature(Section.PRODUCT.getValue(), productInformationSubsection2Name, routeOfAdministrationEDQMFieldLabel, EDQMCase, columIndex1)).trigger();
        add(new VerifyTwoLinedFieldValuesForCaseOrIntakeOnDifferenceOrSummaryReportFeature(Section.PRODUCT.getValue(), productInformationSubsection2Name, parentRouteOfAdministrationFieldLabel, edqmFieldLabel, columIndex1, EDQMCase)).trigger();
        add(new ScrollToSectionOfReportFeature(Collections.singletonList(productInformationSubsection3Name))).trigger();
        add(new VerifyFieldValuesForCaseOrIntakeOnDifferenceOrSummaryReportFeature(Section.PRODUCT.getValue(), productInformationSubsection3Name, contactNameFieldLabel, contactNameIntake, columIndex1)).trigger();
        add(new ScrollToSectionOfReportFeature(Collections.singletonList(productInformationSubsection4Name))).trigger();
        add(new VerifyFieldValuesForCaseOrIntakeOnDifferenceOrSummaryReportFeature(Section.PRODUCT.getValue(), productInformationSubsection4Name, formulationEDQMFieldLabel, formulationEDQMIntake, columIndex1)).trigger();
        add(new VerifyFieldValuesForCaseOrIntakeOnDifferenceOrSummaryReportFeature(Section.PRODUCT.getValue(), productInformationSubsection4Name, routeOfAdministrationEDQMFieldLabel, EDQMIntake, columIndex1)).trigger();
        add(new VerifyTwoLinedFieldValuesForCaseOrIntakeOnDifferenceOrSummaryReportFeature(Section.PRODUCT.getValue(), productInformationSubsection4Name, parentRouteOfAdministrationFieldLabel, edqmFieldLabel,  columIndex1, EDQMIntake)).trigger();

        File summaryReport = CaseProcessingPageFactory.getCaseProcessingComponents().downloadSummaryReport();
        TestArtifactsCollection.addingArtifact("ELEM-157861", summaryReport.getName());

        add(new VerifyUnmatchedFieldsRedForCaseAndIntakeOnSummaryReportFeature(summaryReport, initialPartnerReceiptDateFieldLabel, C, columIndex1)).trigger();
        add(new VerifyUnmatchedFieldsRedForCaseAndIntakeOnSummaryReportFeature(summaryReport, latestPartnerReceiptDateFieldLabel, C, columIndex1)).trigger();
        add(new VerifyNewFieldsGreenForCaseAndIntakeOnSummaryReportFeature(summaryReport, initialPartnerReceiptDateFieldLabel, I, columIndex2)).trigger();
        add(new VerifyNewFieldsGreenForCaseAndIntakeOnSummaryReportFeature(summaryReport, initialPartnerReceiptDateFieldLabel, I, columIndex2)).trigger();
        add(new VerifyUnmatchedFieldsRedForCaseAndIntakeOnSummaryReportFeature(summaryReport, contactNameFieldLabel, C, columIndex1)).trigger();
        add(new VerifyUnmatchedFieldsRedForCaseAndIntakeOnSummaryReportFeature(summaryReport, formulationEDQMFieldLabel, C, columIndex1)).trigger();
        add(new VerifyUnmatchedFieldsRedForCaseAndIntakeOnSummaryReportFeature(summaryReport, routeOfAdministrationEDQMFieldLabel, C, columIndex1)).trigger();
        add(new VerifyUnmatchedFieldsRedForCaseAndIntakeOnSummaryReportFeature(summaryReport, parentRouteOfAdministrationFieldLabel, C, columIndex1)).trigger();

        add(new ScrollToSectionOfReportFeature(Collections.singletonList(productInformationSubsection3Name))).trigger();
        add(new VerifyNewFieldsGreenForCaseAndIntakeOnSummaryReportFeature(summaryReport, contactNameFieldLabel, I, columIndex1)).trigger();
        add(new ScrollToSectionOfReportFeature(Collections.singletonList(productInformationSubsection4Name))).trigger();
        add(new VerifyNewFieldsGreenForCaseAndIntakeOnSummaryReportFeature(summaryReport, formulationEDQMFieldLabel, I, columIndex1)).trigger();
        add(new VerifyNewFieldsGreenForCaseAndIntakeOnSummaryReportFeature(summaryReport, routeOfAdministrationEDQMFieldLabel, I, columIndex1)).trigger();
        add(new VerifyNewFieldsGreenForCaseAndIntakeOnSummaryReportFeature(summaryReport, parentRouteOfAdministrationFieldLabel, I, columIndex1)).trigger();

        Response deltaJsonResponse = CaseIntakePageFactory.getCaseProcessingComponents().getDeltaJson(intakeModel.getIntakeNumber(), String.valueOf(AppUser.CASE_INTAKE_US_SUPERVISOR));
        DataInsert_ExtentReport.jsonDataInsert("Delta Json for: " + intakeModel.getIntakeNumber(), deltaJsonResponse.getBody().asString());

        add(new VerifyDeltaJSONContainsFieldValueFeature(deltaJsonResponse, initialPartnerReceiptDateDeltaJson, initialPartnerReceiptDateField)).trigger();
        add(new VerifyDeltaJSONContainsFieldValueFeature(deltaJsonResponse, latestPartnerReceiptDateJson, latestPartnerReceiptDateField)).trigger();
        add(new VerifyDeltaJSONContainsFieldValueFeature(deltaJsonResponse, contactNameIntake, contactNameField)).trigger();
        add(new VerifyDeltaJSONContainsFieldValueFeature(deltaJsonResponse, EDQMIntake, routeOfAdministrationEDQMField)).trigger();
        add(new VerifyDeltaJSONContainsFieldValueFeature(deltaJsonResponse, EDQMIntake, parentRouteOfAdministrationEDQMField)).trigger();
    }
}