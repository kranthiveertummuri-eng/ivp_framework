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
import data.models.caseprocessing.LocalProductModel;
import data.picklists.CountrySnowflake;
import data.picklists.InitialFollowUp;
import data.picklists.ProductIndicatorSnowflake;
import db.labels.UiSheetLabelsFromSnowflake_A_C;
import db.labels.UiSheetLabelsFromSnowflake_D_L;
import db.labels.UiSheetLabelsFromSnowflake_M_Z;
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

import java.util.Map;

public class ELEM_159009_Verify_The_Layout_For_United_States_Local_Packet extends NoLoginWebTest {
    private LocalPackageFieldsBooleanDto localPackageFieldsBooleanDto;
    private LocalPackageModel localPackageModel;
    private LocalEventComponentModel localEventComponentModel;
    private LocalEventProductAssessmentsFieldsBooleanDto localEventProductAssessmentsFieldsBooleanDto;
    private LocalNarrativeAndCaseCommentsFieldsBooleanDto localNarrativeAndCaseCommentsFieldsBooleanDto;
    private LocalProductFieldsBooleanDto localProductFieldsEnabledBooleanDto;
    private Map<String, Boolean> shouldVaccineFieldsBePresent;
    private LocalProductVaccineBooleanDto localProductVaccineBooleanDto;
    private LocalProductDeviceBooleanDto localProductDeviceBooleanDto;
    private Map<String, Boolean> shouldDeviceFieldsBePresent;
    private LocalNarrativeAndCaseCommentsComponentModel localNarrativeAndCaseCommentsComponentModel;
    private LocalProductModel localProductModel;
    private final String localPacketPageTitle = UIStrings.LOCAL_PACKAGE_UNITED_STATES;
    private final String productNameAsReportedVaccine = ProductEncodingTerms.COVISHIELD;
    private final String productNameVaccine = ProductEncodingTerms.VAXZEVRIA;
    private final String productNameAsReportedDevice = ProductEncodingTerms.ALCOHOL_PAD;
    private final String productNameDevice = ProductEncodingTerms.ALCOHOL_PAD;
    private final String eventNameAsReported = EventEncodingTerms.FALL_INJURY;
    private final String epaEventName = EventEncodingTerms.ANAL_ABSCESS;
    private String caseId;
    private String csrNumber;
    private SubmissionsSearchParametersDto submissionsSearchParametersDto;
    private SubmissionsReportFormDto submissionsReportFormDto;


    @BeforeClass(alwaysRun = true)
    public void beforeClass_ELEM_159009_CI() {
        caseId = TestData.csvMap.get("ELEM-159009-CASE01").getCSR_ID().get(0);
        csrNumber = TestData.csvMap.get("ELEM-159009-CASE01").getCSR_NUMBER().get(0);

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
                .csrLocalID(csrNumber + "-" + CountrySnowflake.US.getCode())
                .country(CountrySnowflake.US.getLabelLocalized())
                .localLanguageForReporting("")
                .caseVersion(InitialFollowUp.INITIAL.getText())
                .manufacturerReceiptDate("26-MAR-2021")
                .primaryReporterCountry(CountrySnowflake.BE.getLabelLocalized())
                .countryOfIncidence(CountrySnowflake.BE.getLabelLocalized())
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
        localProductFieldsEnabledBooleanDto = LocalProductFieldsBooleanDto.builder()
                .productName(false)
                .approvalName(false)
                .productIndicator(false)
                .productCategory(false)
                .build();
        localProductModel = LocalProductModel.builder()
                .productName(productNameVaccine)
                .approvalNameFormula("")
                .productIndicator(ProductIndicatorSnowflake.VACCINE.name())
                .productCategory("")
                .build();


        shouldVaccineFieldsBePresent = Map.ofEntries(
                Map.entry(UiSheetLabelsFromSnowflake_M_Z.VACCINE_ADMINSTERED_BY__VACCINE__VACCINATION_ADMINISTRATION.getLocalizedLabel(), true),
                Map.entry(UiSheetLabelsFromSnowflake_M_Z.TITLE__VACCINE__VACCINATION_ADMINISTRATION.getLocalizedLabel(), true),
                Map.entry(UiSheetLabelsFromSnowflake_D_L.FIRST_NAME__VACCINE__VACCINATION_ADMINISTRATION.getLocalizedLabel(), true),
                Map.entry(UiSheetLabelsFromSnowflake_M_Z.MIDDLE_NAME__VACCINE__VACCINATION_ADMINISTRATION.getLocalizedLabel(), true),
                Map.entry(UiSheetLabelsFromSnowflake_D_L.LAST_NAME__VACCINE__VACCINATION_ADMINISTRATION.getLocalizedLabel(), true),
                Map.entry(UiSheetLabelsFromSnowflake_M_Z.MILITARY_STATUS__PATIENT__PATIENT_DETAILS.getLocalizedLabel(), false),
                Map.entry(UiSheetLabelsFromSnowflake_A_C.AGE_INTERVAL_AT_VACCINATION__PATIENT__PATIENT_DETAILS.getLocalizedLabel(), false),
                Map.entry(UIStrings.FACILITY_NAME, false),
                Map.entry(UiSheetLabelsFromSnowflake_D_L.FAX_NUMBER__DEVICE__INVESTIGATOR_CONTACT_DETAILS.getLocalizedLabel(), false),
                Map.entry(UiSheetLabelsFromSnowflake_D_L.EMAIL_ADDRESS__DEVICE__IMPORTER.getLocalizedLabel(), false),
                Map.entry(UIStrings.MILITARY_SITE, false),
                Map.entry(UIStrings.SPECIALIZED_PRODUCT_CATEGORY, false),
                Map.entry(UIStrings.FACILITY_TYPE, false)
        );

        localProductVaccineBooleanDto = LocalProductVaccineBooleanDto.builder()
                .vaccineAdminsteredBy(true)
                .title(true)
                .firstName(true)
                .middleName(true)
                .lastName(true)
                .build();

        localProductDeviceBooleanDto = LocalProductDeviceBooleanDto.builder()
                .reprocessorName(true)
                .streetAddress(true)
                .streetAddress2(true)
                .city(true)
                .postalCode(true)
                .country(true)
                .stateOrProvince(true)
                .faxNumber(true)
                .emailAddress(true)
                .build();

        shouldDeviceFieldsBePresent = Map.ofEntries(
                Map.entry(UiSheetLabelsFromSnowflake_D_L.DEVICE_REPORTER_TYPE__DEVICE__IMPORTER.getLocalizedLabel(), true),
                Map.entry(UiSheetLabelsFromSnowflake_M_Z.UF_IMPORTER_REPORT_NUMBER__DEVICE__IMPORTER.getLocalizedLabel(), true),
                Map.entry(UiSheetLabelsFromSnowflake_M_Z.USER_FACILITY_OR_IMPORTER_NAME__DEVICE__IMPORTER.getLocalizedLabel(), true),
                Map.entry(UiSheetLabelsFromSnowflake_M_Z.STREET_ADDRESS__DEVICE__IMPORTER.getLocalizedLabel(), true),
                Map.entry(UiSheetLabelsFromSnowflake_M_Z.STREET_ADDRESS_2__DEVICE__IMPORTER.getLocalizedLabel(), true),
                Map.entry(UiSheetLabelsFromSnowflake_A_C.CITY__DEVICE__IMPORTER.getLocalizedLabel(), true),
                Map.entry(UiSheetLabelsFromSnowflake_M_Z.POSTAL_CODE__DEVICE__IMPORTER.getLocalizedLabel(), true),
                Map.entry(UiSheetLabelsFromSnowflake_A_C.COUNTRY__DEVICE__IMPORTER.getLocalizedLabel(), true),
                Map.entry(UiSheetLabelsFromSnowflake_M_Z.STATE_OR_PROVINCE__DEVICE__IMPORTER.getLocalizedLabel(), true),
                Map.entry(UiSheetLabelsFromSnowflake_A_C.CONTACT_PERSON__DEVICE__IMPORTER.getLocalizedLabel(), true),
                Map.entry(UiSheetLabelsFromSnowflake_M_Z.TITLE_SALUATION__DEVICE__IMPORTER.getLocalizedLabel(), true),
                Map.entry(UiSheetLabelsFromSnowflake_D_L.FIRST_NAME__DEVICE__IMPORTER.getLocalizedLabel(), true),
                Map.entry(UiSheetLabelsFromSnowflake_M_Z.MIDDLE_NAME__DEVICE__IMPORTER.getLocalizedLabel(), true),
                Map.entry(UiSheetLabelsFromSnowflake_D_L.LAST_NAME__DEVICE__IMPORTER.getLocalizedLabel(), true),
                Map.entry(UiSheetLabelsFromSnowflake_M_Z.PHONE_NUMBER__DEVICE__IMPORTER.getLocalizedLabel(), true),
                Map.entry(UiSheetLabelsFromSnowflake_D_L.EMAIL_ADDRESS__DEVICE__IMPORTER.getLocalizedLabel(), true),
                Map.entry(UiSheetLabelsFromSnowflake_D_L.DATE_OF_THIS_REPORT__DEVICE__IMPORTER.getLocalizedLabel(), true),
                Map.entry(UiSheetLabelsFromSnowflake_M_Z.REPORT_SENT_TO_FDA__DEVICE__IMPORTER.getLocalizedLabel(), true),
                Map.entry(UiSheetLabelsFromSnowflake_D_L.DATE_REPORT_WAS_SENT_TO_FDA__DEVICE__IMPORTER.getLocalizedLabel(), true),
                Map.entry(UiSheetLabelsFromSnowflake_M_Z.REPORT_SENT_TO_MANUFACTURER__DEVICE__IMPORTER.getLocalizedLabel(), true),
                Map.entry(UiSheetLabelsFromSnowflake_D_L.DATE_REPORT_WAS_SENT_TO_MANUFACTURER__DEVICE__IMPORTER.getLocalizedLabel(), true),
                Map.entry(UIStrings.PROCODE, false),
                Map.entry(UIStrings.IF_FOLLOW_UP_WHAT_TYPE, false),
                Map.entry(UIStrings.FDA_CORRECTION_REMOVAL_REPORTING_NUMBER, false)
        );

        submissionsSearchParametersDto = SubmissionsSearchParametersDto.builder()
                .caseNumber(csrNumber)
                .build();

        submissionsReportFormDto = SubmissionsReportFormDto.builder()
                .reportingDestination(ReportingDestination.FDA.getName())
                .reportForm(ReportForm.CIOMS_I.getName())
                .product("Vaxzevria | Unk | Unk")
                .licenseNameCountryRegionNumberCategory("AZ COVID VACCINE | CA | PRE-NDA-COVID-003 | MKT")
                .reportTimeline("3")
                .build();
    }

    @TmsLinks({@TmsLink("ELEM-159009")})
    @Test(groups = {"ELEM-159009", "Smoke", "English", "V8"},
            description = "To verify the Layout for Germany Local packet")
    public void ELEM159009_CI() {
        add(new LoginAndSwitchApp_Impl(AppUser.CASE_PROCESSING_SUPERVISOR, SfAppName.SUBMISSIONS)).trigger();
        add(new ScheduleSubmissionsReportFeature(submissionsSearchParametersDto, submissionsReportFormDto)).trigger();
        add(new SwitchAppFeature(SfAppName.CASE_PROCESSING)).trigger();
        add(new NavigateToCaseFeature(caseId)).trigger();
        add(new ClickLocalManagementInNavigationMenuFeature()).trigger();
        add(new ClickCaseInGridThatContainsCellOnLocalManagementPage(UIStrings.REST_OF_WORLD, CountrySnowflake.US.getLabelLocalized())).trigger();
        add(new AssignToSelfThroughMultifunctionalMenu_Impl()).trigger();
        add(new VerifyLocalProductDeviceFieldsEnabledFeature(productNameAsReportedDevice, productNameDevice, localProductDeviceBooleanDto)).trigger();
        add(new VerifyLocalProductDeviceFieldsPresentFeature(productNameAsReportedDevice, productNameDevice, shouldDeviceFieldsBePresent)).trigger();
        add(new VerifyLocalHeaderTitleFeature(localPacketPageTitle)).trigger();
        add(new VerifyLocalPackageFieldsEnabledFeature(localPackageFieldsBooleanDto)).trigger();
        add(new VerifyLocalPackageFieldsFeature(localPackageModel)).trigger();
        add(new VerifyLocalEventFieldsFeature(localEventComponentModel)).trigger();
        add(new VerifyLocalEventProductAssessmentFieldsEnabledFeature(epaEventName, localEventProductAssessmentsFieldsBooleanDto)).trigger();
        add(new VerifyLocalCaseNarrativeFieldsEnabledFeature(localNarrativeAndCaseCommentsFieldsBooleanDto)).trigger();
        add(new VerifyLocalCaseNarrativeFieldsFeature(localNarrativeAndCaseCommentsComponentModel)).trigger();
        add(new VerifyLocalProductFieldsEnabledFeature(productNameAsReportedVaccine, localProductFieldsEnabledBooleanDto)).trigger();
        add(new VerifyLocalProductFieldsFeature(productNameAsReportedVaccine, localProductModel)).trigger();
        add(new VerifyLocalProductVaccineFieldsPresentFeature(productNameAsReportedVaccine, productNameVaccine, shouldVaccineFieldsBePresent)).trigger();
        add(new VerifyLocalProductVaccineFieldsEnabledFeature(productNameAsReportedVaccine, productNameVaccine, localProductVaccineBooleanDto)).trigger();

    }

}