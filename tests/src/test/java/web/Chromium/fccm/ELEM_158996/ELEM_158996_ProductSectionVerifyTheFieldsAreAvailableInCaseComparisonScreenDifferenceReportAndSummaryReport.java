package web.Chromium.fccm.ELEM_158996;

import data.constans.UIStrings;
import data.enums.AppUser;
import data.enums.caseintake.EventsAsReported;
import data.enums.salesforce.SfAppName;
import data.models.caseintake.*;
import data.picklists.Justification;
import data.picklists.RelationshipStatus;
import data.picklists.Section;
import data.picklists.Status;
import db.labels.UiSheetLabelsFromSnowflake_A_C;
import db.labels.UiSheetLabelsFromSnowflake_D_L;
import db.labels.UiSheetLabelsFromSnowflake_M_Z;
import domain.web.featuresimpl.caseintake.CloseActiveSubtabInCPFeature;
import domain.web.featuresimpl.caseintake.duplicatesearch.ClickHotkeyToExpandCollapseSearchResults;
import domain.web.featuresimpl.caseintake.intakeitems.*;
import domain.web.featuresimpl.caseintake.product.dosageinformation.VerifyDosageInformationOnDosageInformationDetailsPageFeature;
import domain.web.featuresimpl.caseintake.product.dosageinformation.batchinformation.VerifyBatchInformationOnBatchInformationDetailsPageFeature;
import domain.web.featuresimpl.caseprocessing.NavigateToCase;
import domain.web.featuresimpl.chromium.*;
import domain.web.featuresimpl.salesforce.login.LoginAndSwitchApp_Impl;
import domain.web.featuresimpl.salesforce.login.LoginAnotherUserFeature;
import domain.web.pageobjects.components.RelatedList;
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
import utils.TestData;
import utils.wsc.api_query.CaseQuery;
import web.salesforce.NoLoginWebTest;

import java.io.File;
import java.util.List;

import static data.constans.UIStrings.C;
import static data.constans.UIStrings.I;

public class ELEM_158996_ProductSectionVerifyTheFieldsAreAvailableInCaseComparisonScreenDifferenceReportAndSummaryReport extends NoLoginWebTest {

    private final String substanceInformationSubsectionName = RelatedList.SUBSTANCE_INFORMATION.getText() + " #1";
    private final String productIndicationSubsectionName = RelatedList.PRODUCT_INDICATION.getText() + " #1";
    private final String dosageInformationSubsectionName = RelatedList.DOSAGE_INFORMATION.getText() + " #1";
    private final String batchInformationSubsectionName = RelatedList.BATCH_INFORMATION.getText() + " #1";
    private final String productSubsectionName = "Product Information #1";
    private final String productSubsectionName2 = "Product Information #2";
    private final int rowNumber1 = 1;
    private final int rowNumber2 = 2;
    private final int rowNumber3 = 3;
    private final int rowNumber4 = 4;
    private final String substanceName = "Paracetamol1";
    private final String substanceName2 = "Paracetamol2";
    private final String strength = "1";
    private final String strength2 = "2";
    private final String strengthUnit = "%";
    private final String strengthUnit2 = "Bq";
    private final String indicationLLT = "Rash - 10037844";
    private final String indicationLLT2 = "Fever - 10016558";
    private final String productName = "Product #1";
    private final String productName2 = "Product #2";
    private final String compoundedProduct = "csr_product[0].compounded_product";
    private final String otcProduct = "csr_product[0].otc_product";
    private final String genericProduct = "csr_product[0].generic_product";
    private final String biosimilarProduct = "csr_product[0].biosimilar_product";
    private final String interaction = "csr_product[0].interaction_pick.name.text_en";
    private final String contraindicated = "csr_product[0].contra_indicated_pick.name.text_en";
    private final String drugNotAdministered = "csr_product[0].drug_not_administered";
    private final String actionTaken = "csr_product[0].action_taken.name.text_en";
    private final String medicationError = "csr_product[0].medication_error";
    private final String offLabelUse = "csr_product[0].off_label_use";
    private final String misuse = "csr_product[0].misuse";
    private final String abuse = "csr_product[0].abuse";
    private final String overdose = "csr_product[0].overdose";
    private final String occupationalExposure = "csr_product[0].occupational_exposure";
    private final String counterfeit = "csr_product[0].counterfeit_product";
    private final String exposureViaSemenDrugTakenByFather = "csr_product[0].exposure_via_semen";
    private final String drugTakenBeyondExpiryDate = "csr_product[0].beyond_expiry_date";
    private final String cumulativeDoseToFirstEvent = "csr_product[0].cumulative_dose_to_first_event";
    private final String cumulativeDoseToFirstEventUnit = "csr_product[0].cumulative_dose_to_first_event_unit.name.text_en";
    private final String timeBetweenFirstDosePrimaryEvent = "csr_product[0].onset_from_first_dose";
    private final String timeBetweenFirstDosePrimaryEventUnit = "csr_product[0].onset_from_first_dose_unit.name.text_en";
    private final String timeBetweenLastDosePrimaryEvent = "csr_product[0].onset_from_last_dose";
    private final String timeBetweenLastDosePrimaryEventUnit = "csr_product[0].onset_from_last_dose_unit.name.text_en";
    private final String gestationPeriodAtExposure = "csr_product[0].gestation_period_at_exposure";
    private final String gestationPeriodAtExposureUnit = "csr_product[0].gestation_period_at_exposure_unit.name.text_en";
    private final String startDate = "csr_product[0].csr_prod_drug_dosage[0].start_date.actual";
    private final String durationOfDrugAdministration = "csr_product[0].csr_prod_drug_dosage[0].duration";
    private final String durationOfDrugAdministrationUnit = "csr_product[0].csr_prod_drug_dosage[0].duration_unit.name.text_en";
    private final String dosage = "csr_product[0].csr_prod_drug_dosage[0].dosage_text.text_en";
    private final String dose = "csr_product[0].csr_prod_drug_dosage[0].dose";
    private final String doseUnit = "csr_product[0].csr_prod_drug_dosage[0].dose_unit.name.text_en";
    private final String frequenccy = "csr_product[0].csr_prod_drug_dosage[0].frequency.name.text_en";
    private final String routeOfAdministration = "csr_product[0].csr_prod_drug_dosage[0].route.name.text_en";
    private final String routeOfAdministrationEDQM = "csr_product[0].csr_prod_drug_dosage[0].route_text";
    private final String doseNumber = "csr_product[0].csr_prod_drug_dosage[0].dose_number";
    private final String vaccinationSite = "csr_product[0].csr_prod_drug_dosage[0].vaccination_site.name.text_en";
    private final String batchLotNumber = "csr_product[0].csr_prod_drug_dosage[0].csr_prod_drug_dosage_lot[0].batch_lot_id";
    private final String expirationDate = "csr_product[0].csr_prod_drug_dosage[0].csr_prod_drug_dosage_lot[0].expiry_date.actual";
    private final String substanceNamePath = "csr_product[0].csr_prod_substance[0].substance_name.text_en";
    private final String strengthPath = "csr_product[0].csr_prod_substance[0].strength";
    private final String strengthUnitPath = "csr_product[0].csr_prod_substance[0].strength_unit.name.text_en";
    private final String indicationAsReported = "csr_product[0].csr_prod_indication[0].indication_reported.text_en";
    private final String indicationMedDRALLT = "csr_product[0].csr_prod_indication[0].meddra_ref_id.ivp_meddra_id.llt_name.text_en";
    private final int columIndex1 = 1;
    private final ProductComponentModel product1ModelForCase = ProductComponentModel.builder()
            .productNameAsReported("Wonder Vaccine 1")
            .compoundedProduct(true)
            .otcProduct(true)
            .genericProduct(true)
            .biosimilarProduct(true)
            .interaction("Yes")
            .contraindicated("Yes")
            .drugNotAdministered(true)
            .actionTaken("Not Changed")
            .medicationError(true)
            .offLabelUse(true)
            .misuse(true)
            .abuse(true)
            .overdose(true)
            .occupationalExposure(true)
            .counterfeit(true)
            .exposureViaSemenDrugTakenByFather(true)
            .drugTakenBeyondExpiryDate(true)
            .cumulativeDose("1.0000")
            .cumulativeDoseUnit("kg")
            .timeBetweenFirstDose("1.0")
            .timeBetweenFirstDoseUnit("Year")
            .timeBetweenLastDose("1.0")
            .timeBetweenLastDoseUnit("Year")
            .gestationPeriod("1")
            .gestationPeriodUnit("Days")
            .build();
    private final ProductComponentModel product1ModelForCaseReport = ProductComponentModel.builder()
            .productNameAsReported("Wonder Vaccine 1")
            .compoundedProduct(true)
            .otcProduct(true)
            .genericProduct(true)
            .biosimilarProduct(true)
            .interaction("Yes")
            .contraindicated("Yes")
            .drugNotAdministered(true)
            .actionTaken("Not Changed")
            .medicationError(true)
            .offLabelUse(true)
            .misuse(true)
            .abuse(true)
            .overdose(true)
            .occupationalExposure(true)
            .counterfeit(true)
            .exposureViaSemenDrugTakenByFather(true)
            .drugTakenBeyondExpiryDate(true)
            .cumulativeDose("1")
            .cumulativeDoseUnit("kg")
            .timeBetweenFirstDose("1")
            .timeBetweenFirstDoseUnit("Year")
            .timeBetweenLastDose("1")
            .timeBetweenLastDoseUnit("Year")
            .gestationPeriod("1")
            .gestationPeriodUnit("Days")
            .build();
    private final SubstanceComponentModel substanceComponentModelReport = SubstanceComponentModel.builder()
            .substanceName("Paracetamol1")
            .strength("1")
            .strengthUnit("%")
            .build();
    private final SubstanceComponentModel substanceComponentModel2Report = SubstanceComponentModel.builder()
            .substanceName("Paracetamol2")
            .strength("2")
            .strengthUnit("Bq")
            .build();
    private final ProductComponentModel product2ModelForCase = ProductComponentModel.builder()
            .productNameAsReported("Wonder Vaccine 2")
            .compoundedProduct(false)
            .otcProduct(false)
            .genericProduct(false)
            .biosimilarProduct(false)
            .interaction("No")
            .contraindicated("No")
            .drugNotAdministered(false)
            .actionTaken("Reduced")
            .medicationError(false)
            .offLabelUse(false)
            .misuse(false)
            .abuse(false)
            .overdose(false)
            .occupationalExposure(false)
            .counterfeit(false)
            .exposureViaSemenDrugTakenByFather(false)
            .drugTakenBeyondExpiryDate(false)
            .cumulativeDose("2.0000")
            .cumulativeDoseUnit("g")
            .timeBetweenFirstDose("2.0")
            .timeBetweenFirstDoseUnit("Month")
            .timeBetweenLastDose("2.0")
            .timeBetweenLastDoseUnit("Month")
            .gestationPeriod("2")
            .gestationPeriodUnit("Weeks")
            .build();
    private final ProductComponentModel product2ModelForCaseReport = ProductComponentModel.builder()
            .productNameAsReported("Wonder Vaccine 2")
            .compoundedProduct(false)
            .otcProduct(false)
            .genericProduct(false)
            .biosimilarProduct(false)
            .interaction("No")
            .contraindicated("No")
            .drugNotAdministered(false)
            .actionTaken("Reduced")
            .medicationError(false)
            .offLabelUse(false)
            .misuse(false)
            .abuse(false)
            .overdose(false)
            .occupationalExposure(false)
            .counterfeit(false)
            .exposureViaSemenDrugTakenByFather(false)
            .drugTakenBeyondExpiryDate(false)
            .cumulativeDose("2")
            .cumulativeDoseUnit("g")
            .timeBetweenFirstDose("2")
            .timeBetweenFirstDoseUnit("Month")
            .timeBetweenLastDose("2")
            .timeBetweenLastDoseUnit("Month")
            .gestationPeriod("2")
            .gestationPeriodUnit("Weeks")
            .build();
    private final DosageComponentModel dosageComponentModel = DosageComponentModel.builder()
            .startDate("01-JAN-2019")
            .durationOfAdministration("1.000")
            .durationOfAdministrationUnit("Year")
            .dosageText("1")
            .dose("1.000")
            .doseUnit("kg")
            .frequency("QD")
            .routeOfAdministration("Auricular")
            .routeOfAdministrationEDQM("20001000")
            .doseNumber("1")
            .vaccinationSite("Left Arm")
            .build();
    private final DosageComponentModel dosageComponentModelReport = DosageComponentModel.builder()
            .startDate("01-JAN-2019")
            .durationOfAdministration("1")
            .durationOfAdministrationUnit("Year")
            .dosageText("1")
            .dose("1")
            .doseUnit("kg")
            .frequency("QD")
            .routeOfAdministration("Auricular")
            .routeOfAdministrationEDQM("20001000")
            .doseNumber("1")
            .vaccinationSite("Left Arm")
            .build();
    private final DosageComponentModel dosageComponentModel2 = DosageComponentModel.builder()
            .startDate("02-JAN-2019")
            .durationOfAdministration("2.000")
            .durationOfAdministrationUnit("Month")
            .dosageText("2")
            .dose("2.000")
            .doseUnit("g")
            .frequency("single")
            .routeOfAdministration("Buccal")
            .routeOfAdministrationEDQM("20002500")
            .doseNumber("2")
            .vaccinationSite("Left Deltoid")
            .build();
    private final DosageComponentModel dosageComponentModel2JSON = DosageComponentModel.builder()
            .startDate("2019-01-02")
            .durationOfAdministration("2")
            .durationOfAdministrationUnit("Month")
            .dosageText("2")
            .dose("2")
            .doseUnit("g")
            .frequency("single")
            .routeOfAdministration("Buccal")
            .routeOfAdministrationEDQM("20002500")
            .doseNumber("2")
            .vaccinationSite("Left Deltoid")
            .build();
    private final DosageComponentModel dosageComponentModel2Report = DosageComponentModel.builder()
            .startDate("02-JAN-2019")
            .durationOfAdministration("2")
            .durationOfAdministrationUnit("Month")
            .dosageText("2")
            .dose("2")
            .doseUnit("g")
            .frequency("single")
            .routeOfAdministration("Buccal")
            .routeOfAdministrationEDQM("20002500")
            .doseNumber("2")
            .vaccinationSite("Left Deltoid")
            .build();
    private final BatchInformationComponentModel batchInformationComponentModel = BatchInformationComponentModel.builder()
            .batchLotNumber("1")
            .expirationDate("01-DEC-2022")
            .build();
    private final BatchInformationComponentModel batchInformationComponentModel2 = BatchInformationComponentModel.builder()
            .batchLotNumber("2")
            .expirationDate("02-DEC-2022")
            .build();
    private final BatchInformationComponentModel batchInformationComponentModel2JSON = BatchInformationComponentModel.builder()
            .batchLotNumber("2")
            .expirationDate("2022-12-02")
            .build();
    List<String> productExpectedFields;
    List<String> productSubstanceInformationExpectedFields;
    List<String> productProductIndicationExpectedFields;
    List<String> productDosageInformationExpectedFields;
    List<String> productDosageInformationTogglesExpectedFields;
    List<String> productBatchInformationExpectedFields;
    private List<String> sectionsToScroll;

    @BeforeClass(alwaysRun = true)
    public void beforeClass_ELEM_158996_ProductSectionVerifyTheFieldsAreAvailableInCaseComparisonScreenDifferenceReportAndSummaryReport() {

        productExpectedFields = List.of(UiSheetLabelsFromSnowflake_A_C.COMPOUNDED_PRODUCT__DRUG_VACCINE_COSMETIC__PRODUCT_INFORMATION.getLocalizedLabel(),
                UiSheetLabelsFromSnowflake_M_Z.OTC_PRODUCT__DRUG_VACCINE_COSMETIC__PRODUCT_INFORMATION.getLocalizedLabel(),
                UiSheetLabelsFromSnowflake_D_L.GENERIC_PRODUCT__DRUG_VACCINE_COSMETIC__PRODUCT_INFORMATION.getLocalizedLabel(),
                UiSheetLabelsFromSnowflake_A_C.BIOSIMILAR_PRODUCT__DRUG_VACCINE_COSMETIC__PRODUCT_INFORMATION.getLocalizedLabel(),
                UiSheetLabelsFromSnowflake_D_L.INTERACTION__DRUG_VACCINE_COSMETIC__PRODUCT_INFORMATION.getLocalizedLabel(),
                UiSheetLabelsFromSnowflake_A_C.CONTRAINDICATED__DRUG_VACCINE_COSMETIC__PRODUCT_INFORMATION.getLocalizedLabel(),
                UiSheetLabelsFromSnowflake_D_L.DRUG_NOT_ADMINISTERED__DRUG_VACCINE_COSMETIC__PRODUCT_INFORMATION.getLocalizedLabel(),
                UiSheetLabelsFromSnowflake_A_C.ACTION_TAKEN__DRUG_VACCINE_COSMETIC__PRODUCT_INFORMATION.getLocalizedLabel(),
                UiSheetLabelsFromSnowflake_M_Z.MEDICATION_ERROR__DRUG_VACCINE_COSMETIC__PRODUCT_INFORMATION.getLocalizedLabel(),
                UiSheetLabelsFromSnowflake_M_Z.OFF_LABEL_USE__DRUG_VACCINE_COSMETIC__PRODUCT_INFORMATION.getLocalizedLabel(),
                UiSheetLabelsFromSnowflake_M_Z.MISUSE__DRUG_VACCINE_COSMETIC__PRODUCT_INFORMATION.getLocalizedLabel(),
                UiSheetLabelsFromSnowflake_A_C.ABUSE__DRUG_VACCINE_COSMETIC__PRODUCT_INFORMATION.getLocalizedLabel(),
                UiSheetLabelsFromSnowflake_M_Z.OVERDOSE__DRUG_VACCINE_COSMETIC__PRODUCT_INFORMATION.getLocalizedLabel(),
                UiSheetLabelsFromSnowflake_M_Z.OCCUPATIONAL_EXPOSURE__DRUG_VACCINE_COSMETIC__PRODUCT_INFORMATION.getLocalizedLabel(),
                UiSheetLabelsFromSnowflake_A_C.COUNTERFEIT__DRUG_VACCINE_COSMETIC__PRODUCT_INFORMATION.getLocalizedLabel(),
                UiSheetLabelsFromSnowflake_D_L.DRUG_TAKEN_BEYOND_EXPIRY_DATE__DRUG_VACCINE_COSMETIC__PRODUCT_INFORMATION.getLocalizedLabel(),
                UiSheetLabelsFromSnowflake_A_C.CUMULATIVE_DOSE_TO_FIRST_EVENT__DRUG_VACCINE_COSMETIC__PRODUCT_ADMINISTRATION.getLocalizedLabel(),
                UiSheetLabelsFromSnowflake_A_C.CUMULATIVE_DOSE_TO_FIRST_EVENT_UNIT__DRUG_VACCINE_COSMETIC__PRODUCT_ADMINISTRATION.getLocalizedLabel(),
                UiSheetLabelsFromSnowflake_D_L.GESTATION_PERIOD_AT_EXPOSURE__DRUG_DEVICE_VACCINE_COSMETIC__PRODUCT_ADMINISTRATION.getLocalizedLabel(),
                UiSheetLabelsFromSnowflake_D_L.GESTATION_PERIOD_AT_EXPOSURE_UNIT__DRUG_DEVICE_VACCINE_COSMETIC__PRODUCT_ADMINISTRATION.getLocalizedLabel());

        productSubstanceInformationExpectedFields = List.of(UiSheetLabelsFromSnowflake_M_Z.SUBSTANCE_NAME__DRUG_VACCINE_COSMETIC__SUBSTANCE_INFORMATION.getLocalizedLabel(),
                UiSheetLabelsFromSnowflake_M_Z.STRENGTH__DRUG_VACCINE_COSMETIC__SUBSTANCE_INFORMATION.getLocalizedLabel(),
                UiSheetLabelsFromSnowflake_M_Z.STRENGTH_UNIT__DRUG_VACCINE_COSMETIC__SUBSTANCE_INFORMATION.getLocalizedLabel());

        productProductIndicationExpectedFields = List.of(UiSheetLabelsFromSnowflake_D_L.INDICATION_AS_REPORTED__DRUG_VACCINE_COSMETIC__PRODUCT_INDICATION.getLocalizedLabel(),
                UiSheetLabelsFromSnowflake_D_L.INDICATION_MEDDRA_LLT__DRUG_VACCINE_COSMETIC__PRODUCT_INDICATION.getLocalizedLabel());

        productDosageInformationExpectedFields = List.of(UiSheetLabelsFromSnowflake_M_Z.START_DATE__DRUG_VACCINE_COSMETIC__DOSAGE_INFORMATION.getLocalizedLabel(),
                UiSheetLabelsFromSnowflake_D_L.DURATION_OF_DRUG_ADMINISTRATION__DRUG_VACCINE_COSMETIC__DOSAGE_INFORMATION.getLocalizedLabel(),
                UiSheetLabelsFromSnowflake_D_L.DURATION_OF_DRUG_ADMINISTRATION_UNIT__DRUG_VACCINE_COSMETIC__DOSAGE_INFORMATION.getLocalizedLabel(),
                UiSheetLabelsFromSnowflake_D_L.DOSAGE__DRUG_VACCINE_COSMETIC__DOSAGE_INFORMATION.getLocalizedLabel(),
                UiSheetLabelsFromSnowflake_D_L.DOSE__DRUG_VACCINE_COSMETIC__DOSAGE_INFORMATION.getLocalizedLabel(),
                UiSheetLabelsFromSnowflake_D_L.DOSE_UNIT__DRUG_VACCINE_COSMETIC__DOSAGE_INFORMATION.getLocalizedLabel(),
                UiSheetLabelsFromSnowflake_D_L.FREQUENCY__DRUG_VACCINE_COSMETIC__DOSAGE_INFORMATION.getLocalizedLabel(),
                UiSheetLabelsFromSnowflake_M_Z.ROUTE_OF_ADMINISTRATION__DRUG_VACCINE_COSMETIC__DOSAGE_INFORMATION.getLocalizedLabel(),
                UiSheetLabelsFromSnowflake_M_Z.ROUTE_OF_ADMINISTRATION_EDQM__DRUG_VACCINE_COSMETIC__DOSAGE_INFORMATION.getLocalizedLabel(),
                UiSheetLabelsFromSnowflake_D_L.DOSE_NUMBER__VACCINE__DOSAGE_INFORMATION.getLocalizedLabel(),
                UiSheetLabelsFromSnowflake_M_Z.VACCINATION_SITE__VACCINE__DOSAGE_INFORMATION.getLocalizedLabel());

        productBatchInformationExpectedFields = List.of(UiSheetLabelsFromSnowflake_A_C.BATCH_LOT_NUMBER__DRUG_VACCINE_COSMETIC__BATCH_INFORMATION.getLocalizedLabel(),
                UiSheetLabelsFromSnowflake_D_L.EXPIRATION_DATE__DRUG_VACCINE_COSMETIC__BATCH_INFORMATION.getLocalizedLabel());

        productDosageInformationTogglesExpectedFields = List.of(UiSheetLabelsFromSnowflake_M_Z.START_DATE__DRUG_VACCINE_COSMETIC__DOSAGE_INFORMATION.getLocalizedLabel(),
                UiSheetLabelsFromSnowflake_D_L.DURATION_OF_DRUG_ADMINISTRATION__DRUG_VACCINE_COSMETIC__DOSAGE_INFORMATION.getLocalizedLabel(),
                UiSheetLabelsFromSnowflake_D_L.DURATION_OF_DRUG_ADMINISTRATION_UNIT__DRUG_VACCINE_COSMETIC__DOSAGE_INFORMATION.getLocalizedLabel(),
                UiSheetLabelsFromSnowflake_D_L.DOSAGE__DRUG_VACCINE_COSMETIC__DOSAGE_INFORMATION.getLocalizedLabel(),
                UiSheetLabelsFromSnowflake_D_L.DOSE__DRUG_VACCINE_COSMETIC__DOSAGE_INFORMATION.getLocalizedLabel(),
                UiSheetLabelsFromSnowflake_D_L.DOSE_UNIT__DRUG_VACCINE_COSMETIC__DOSAGE_INFORMATION.getLocalizedLabel(),
                UiSheetLabelsFromSnowflake_D_L.FREQUENCY__DRUG_VACCINE_COSMETIC__DOSAGE_INFORMATION.getLocalizedLabel(),
                UiSheetLabelsFromSnowflake_M_Z.ROUTE_OF_ADMINISTRATION__DRUG_VACCINE_COSMETIC__DOSAGE_INFORMATION.getLocalizedLabel(),
                UiSheetLabelsFromSnowflake_D_L.DOSE_NUMBER__VACCINE__DOSAGE_INFORMATION.getLocalizedLabel(),
                UiSheetLabelsFromSnowflake_D_L.EXPOSURE_VIA_SEMEN_DRUG_TAKEN_BY_FATHER__DRUG_VACCINE_COSMETIC__PRODUCT_INFORMATION.getLocalizedLabel(),
                UiSheetLabelsFromSnowflake_M_Z.TIME_BETWEEN_FIRST_DOSE_PRIMARY_EVENT__DRUG_VACCINE_COSMETIC__PRODUCT_ADMINISTRATION.getLocalizedLabel(),
                UiSheetLabelsFromSnowflake_M_Z.TIME_BETWEEN_LAST_DOSE_PRIMARY_EVENT__DRUG_VACCINE_COSMETIC__PRODUCT_ADMINISTRATION.getLocalizedLabel(),
                UiSheetLabelsFromSnowflake_M_Z.VACCINATION_SITE__VACCINE__DOSAGE_INFORMATION.getLocalizedLabel());

        sectionsToScroll = List.of(Section.PATIENT.getValue(),
                Section.EVENTS.getValue(),
                Section.PRODUCT.getValue());
    }

    private CaseComponentModel getCaseModel() {
        return CaseComponentModel.builder()
                .caseId(String.valueOf(TestData.csvMap.get("ELEM-158996-CASE01").getCSR_ID().get(0)))
                .caseNumber(String.valueOf(TestData.csvMap.get("ELEM-158996-CASE01").getCSR_NUMBER().get(0)))
                .build();
    }

    private IntakeComponentModel getIntakeModel() {
        return IntakeComponentModel.builder()
                .intakeId(String.valueOf(TestData.csvMap.get("ELEM-158996-INTAKE01").getINTAKE_ID().get(0)))
                .intakeNumber(String.valueOf(TestData.csvMap.get("ELEM-158996-INTAKE01").getINTAKE_NUMBER().get(0)))
                .build();
    }

    @TmsLinks({@TmsLink("ELEM-158996")})
    @Description("FCCM | Full IVP | In-Active | Un-Matched | Product Section | Verify the fields are available in Case Compare screen, Difference Report and Summary report")
    @Test(groups = {"ELEM-158996", "Sanity", "Formal", "Regression", "English", "V8"})
    public void ELEM_158996_ProductSectionVerifyTheFieldsAreAvailableInCaseComparisonScreenDifferenceReportAndSummaryReport() {

        add(new LoginAndSwitchApp_Impl(AppUser.CASE_INTAKE_US_SUPERVISOR, SfAppName.CASE_INTAKE)).trigger();
        add(new NavigateToIntake_Impl(getIntakeModel().getIntakeId())).trigger();
        add(new LaunchDuplicateSearchAndSearchCaseByNumberAndClickOnCompareButtonFeature(getCaseModel().getCaseNumber())).trigger();

        add(new VerifyUnmatchedFieldsLabelsAreDisplayedFeature(Section.PRODUCT, productName, Section.PRODUCT.getValue(), productExpectedFields)).trigger();
        add(new VerifyUnmatchedFieldLabelTwoLinedAreDisplayedFeature(Section.PRODUCT, productName, Section.PRODUCT.getValue(), UiSheetLabelsFromSnowflake_M_Z.TIME_BETWEEN_FIRST_DOSE_PRIMARY_EVENT__DRUG_VACCINE_COSMETIC__PRODUCT_ADMINISTRATION.getLocalizedLabel(), UIStrings.UNIT_WITH_BRACKETS)).trigger();
        add(new VerifyUnmatchedFieldLabelTwoLinedAreDisplayedFeature(Section.PRODUCT, productName, Section.PRODUCT.getValue(), UiSheetLabelsFromSnowflake_M_Z.TIME_BETWEEN_LAST_DOSE_PRIMARY_EVENT__DRUG_VACCINE_COSMETIC__PRODUCT_ADMINISTRATION.getLocalizedLabel(), UIStrings.UNIT_WITH_BRACKETS)).trigger();
        add(new VerifyUnmatchedFieldLabelIsDisplayedFeature(Section.PRODUCT.getValue(), UiSheetLabelsFromSnowflake_D_L.EXPOSURE_VIA_SEMEN_DRUG_TAKEN_BY_FATHER__DRUG_VACCINE_COSMETIC__PRODUCT_INFORMATION.getLocalizedLabel())).trigger();
        add(new VerifyUnmatchedFieldLabelIsDisplayedFeature(Section.PRODUCT.getValue(), UiSheetLabelsFromSnowflake_M_Z.TIME_BETWEEN_FIRST_DOSE_PRIMARY_EVENT__DRUG_VACCINE_COSMETIC__PRODUCT_ADMINISTRATION.getLocalizedLabel())).trigger();
        add(new VerifyUnmatchedFieldLabelIsDisplayedFeature(Section.PRODUCT.getValue(), UiSheetLabelsFromSnowflake_M_Z.TIME_BETWEEN_LAST_DOSE_PRIMARY_EVENT__DRUG_VACCINE_COSMETIC__PRODUCT_ADMINISTRATION.getLocalizedLabel())).trigger();
        add(new VerifyUnmatchedFieldsLabelsAreDisplayedFeature(Section.PRODUCT, productName, substanceInformationSubsectionName, productSubstanceInformationExpectedFields)).trigger();
        add(new VerifyUnmatchedFieldsLabelsAreDisplayedFeature(Section.PRODUCT, productName, productIndicationSubsectionName, productProductIndicationExpectedFields)).trigger();
        add(new VerifyUnmatchedFieldsLabelsAreDisplayedFeature(Section.PRODUCT, productName, dosageInformationSubsectionName, productDosageInformationExpectedFields)).trigger();
        add(new VerifyUnmatchedFieldsLabelsAreDisplayedFeature(Section.PRODUCT, productName, batchInformationSubsectionName, productBatchInformationExpectedFields)).trigger();

        add(new VerifyNewFieldsLabelsAreDisplayedFeature(Section.PRODUCT, productName2, Section.PRODUCT.getValue(), productExpectedFields)).trigger();
        add(new VerifyNewFieldLabelTwoLinedAreDisplayedFeature(Section.PRODUCT, productName2, Section.PRODUCT.getValue(), UiSheetLabelsFromSnowflake_M_Z.TIME_BETWEEN_FIRST_DOSE_PRIMARY_EVENT__DRUG_VACCINE_COSMETIC__PRODUCT_ADMINISTRATION.getLocalizedLabel(), UIStrings.UNIT_WITH_BRACKETS)).trigger();
        add(new VerifyNewFieldLabelTwoLinedAreDisplayedFeature(Section.PRODUCT, productName2, Section.PRODUCT.getValue(), UiSheetLabelsFromSnowflake_M_Z.TIME_BETWEEN_LAST_DOSE_PRIMARY_EVENT__DRUG_VACCINE_COSMETIC__PRODUCT_ADMINISTRATION.getLocalizedLabel(), UIStrings.UNIT_WITH_BRACKETS)).trigger();
        add(new VerifyNewFieldLabelIsDisplayedFeature(Section.PRODUCT.getValue(), UiSheetLabelsFromSnowflake_D_L.EXPOSURE_VIA_SEMEN_DRUG_TAKEN_BY_FATHER__DRUG_VACCINE_COSMETIC__PRODUCT_INFORMATION.getLocalizedLabel())).trigger();
        add(new VerifyNewFieldLabelIsDisplayedFeature(Section.PRODUCT.getValue(), UiSheetLabelsFromSnowflake_M_Z.TIME_BETWEEN_FIRST_DOSE_PRIMARY_EVENT__DRUG_VACCINE_COSMETIC__PRODUCT_ADMINISTRATION.getLocalizedLabel())).trigger();
        add(new VerifyNewFieldLabelIsDisplayedFeature(Section.PRODUCT.getValue(), UiSheetLabelsFromSnowflake_M_Z.TIME_BETWEEN_LAST_DOSE_PRIMARY_EVENT__DRUG_VACCINE_COSMETIC__PRODUCT_ADMINISTRATION.getLocalizedLabel())).trigger();
        add(new VerifyNewFieldsLabelsAreDisplayedFeature(Section.PRODUCT, productName2, substanceInformationSubsectionName, productSubstanceInformationExpectedFields)).trigger();
        add(new VerifyNewFieldsLabelsAreDisplayedFeature(Section.PRODUCT, productName2, productIndicationSubsectionName, productProductIndicationExpectedFields)).trigger();
        add(new VerifyNewFieldsLabelsAreDisplayedFeature(Section.PRODUCT, productName2, dosageInformationSubsectionName, productDosageInformationExpectedFields)).trigger();
        add(new VerifyNewFieldsLabelsAreDisplayedFeature(Section.PRODUCT, productName2, batchInformationSubsectionName, productBatchInformationExpectedFields)).trigger();

        add(new SwitchToDifferenceReportAndVerifyItOpenedFeature()).trigger();

        File differenceReport = CaseProcessingPageFactory.getCaseProcessingComponents().downloadSummaryReport();
        TestArtifactsCollection.addingArtifact("ELEM-158996", differenceReport.getName());

        add(new ScrollToSectionOfReportFeature(sectionsToScroll)).trigger();

        add(new VerifyUnmatchedFieldsRedForCaseAndIntakeDifferenceReportFeature(differenceReport, productExpectedFields, rowNumber1)).trigger();
        add(new VerifyUnmatchedFieldsRedForCaseAndIntakeDifferenceReportFeature(differenceReport, productSubstanceInformationExpectedFields, rowNumber1)).trigger();
        add(new VerifyUnmatchedFieldsRedForCaseAndIntakeDifferenceReportFeature(differenceReport, productProductIndicationExpectedFields, rowNumber1)).trigger();
        add(new VerifyUnmatchedFieldsRedForCaseAndIntakeDifferenceReportFeature(differenceReport, productDosageInformationExpectedFields, rowNumber1)).trigger();
        add(new VerifyUnmatchedFieldsRedForCaseAndIntakeDifferenceReportFeature(differenceReport, productBatchInformationExpectedFields, rowNumber1)).trigger();
        add(new VerifyUnmatchedFieldsRedForCaseAndIntakeOnDifferenceReportFeature(differenceReport, UIStrings.FATHER, rowNumber1)).trigger();
        add(new VerifyUnmatchedFieldsRedForCaseAndIntakeOnDifferenceReportFeature(differenceReport, UIStrings.UNIT_WITH_BRACKETS, rowNumber1)).trigger();
        add(new VerifyUnmatchedFieldsRedForCaseAndIntakeOnDifferenceReportFeature(differenceReport, UIStrings.UNIT_WITH_BRACKETS, rowNumber2)).trigger();
        add(new VerifyUnmatchedFieldsRedForCaseAndIntakeOnDifferenceReportFeature(differenceReport, UiSheetLabelsFromSnowflake_M_Z.TIME_BETWEEN_FIRST_DOSE_PRIMARY_EVENT__DRUG_VACCINE_COSMETIC__PRODUCT_ADMINISTRATION.getLocalizedLabel(), rowNumber1)).trigger();
        add(new VerifyUnmatchedFieldsRedForCaseAndIntakeOnDifferenceReportFeature(differenceReport, UiSheetLabelsFromSnowflake_M_Z.TIME_BETWEEN_LAST_DOSE_PRIMARY_EVENT__DRUG_VACCINE_COSMETIC__PRODUCT_ADMINISTRATION.getLocalizedLabel(), rowNumber1)).trigger();

        add(new VerifyNewFieldsGreenForCaseAndIntakeDifferenceReportFeature(differenceReport, productExpectedFields, rowNumber2)).trigger();
        add(new VerifyNewFieldsGreenForCaseAndIntakeDifferenceReportFeature(differenceReport, productSubstanceInformationExpectedFields, rowNumber2)).trigger();
        add(new VerifyNewFieldsGreenForCaseAndIntakeDifferenceReportFeature(differenceReport, productProductIndicationExpectedFields, rowNumber2)).trigger();
        add(new VerifyNewFieldsGreenForCaseAndIntakeDifferenceReportFeature(differenceReport, productDosageInformationExpectedFields, rowNumber2)).trigger();
        add(new VerifyNewFieldsGreenForCaseAndIntakeDifferenceReportFeature(differenceReport, productBatchInformationExpectedFields, rowNumber2)).trigger();
        add(new VerifyNewFieldsGreenForCaseAndIntakeOnDifferenceReportFeature(differenceReport, UIStrings.FATHER, rowNumber2)).trigger();
        add(new VerifyNewFieldsGreenForCaseAndIntakeOnDifferenceReportFeature(differenceReport, UIStrings.UNIT_WITH_BRACKETS, rowNumber3)).trigger();
        add(new VerifyNewFieldsGreenForCaseAndIntakeOnDifferenceReportFeature(differenceReport, UIStrings.UNIT_WITH_BRACKETS, rowNumber4)).trigger();
        add(new VerifyNewFieldsGreenForCaseAndIntakeOnDifferenceReportFeature(differenceReport, UiSheetLabelsFromSnowflake_M_Z.TIME_BETWEEN_FIRST_DOSE_PRIMARY_EVENT__DRUG_VACCINE_COSMETIC__PRODUCT_ADMINISTRATION.getLocalizedLabel(), rowNumber2)).trigger();
        add(new VerifyNewFieldsGreenForCaseAndIntakeOnDifferenceReportFeature(differenceReport, UiSheetLabelsFromSnowflake_M_Z.TIME_BETWEEN_LAST_DOSE_PRIMARY_EVENT__DRUG_VACCINE_COSMETIC__PRODUCT_ADMINISTRATION.getLocalizedLabel(), rowNumber2)).trigger();

        add(new SwitchToCaseComparisonTabFeature()).trigger();
        add(new SelectRelationshipStatusAndProvideJustificationFeature(RelationshipStatus.PROCEED_TO_MERGE, Justification.INCOMING_FILE_CONTAINS_FOLLOWUP_INFORMATION_TO_EXISTING_CASE_SELECTED)).trigger();
        add(new VerifyCaseMergeScreenDisplayedFeature()).trigger();
        add(new VerifyToggleIsDisabledForFieldsFeature(Section.PRODUCT, productName, productExpectedFields)).trigger();
        add(new VerifyToggleIsDisabledForFieldsFeature(Section.PRODUCT, productName, productSubstanceInformationExpectedFields)).trigger();
        add(new VerifyToggleIsDisabledForFieldsFeature(Section.PRODUCT, productName, productProductIndicationExpectedFields)).trigger();
        add(new VerifyToggleIsDisabledForFieldsFeature(Section.PRODUCT, productName, productDosageInformationTogglesExpectedFields)).trigger();
        add(new VerifyToggleIsDisabledForFieldsFeature(Section.PRODUCT, productName, productBatchInformationExpectedFields)).trigger();
        add(new VerifyTwoLinedToggleIsDisabledForFieldFeature(Section.PRODUCT, productName, UiSheetLabelsFromSnowflake_M_Z.TIME_BETWEEN_FIRST_DOSE_PRIMARY_EVENT__DRUG_VACCINE_COSMETIC__PRODUCT_ADMINISTRATION.getLocalizedLabel(), UIStrings.UNIT_WITH_BRACKETS)).trigger();
        add(new VerifyTwoLinedToggleIsDisabledForFieldFeature(Section.PRODUCT, productName, UiSheetLabelsFromSnowflake_M_Z.TIME_BETWEEN_LAST_DOSE_PRIMARY_EVENT__DRUG_VACCINE_COSMETIC__PRODUCT_ADMINISTRATION.getLocalizedLabel(), UIStrings.UNIT_WITH_BRACKETS)).trigger();

        add(new VerifyToggleIsEnabledForFieldsFeature(Section.PRODUCT, productName2, productExpectedFields)).trigger();
        add(new VerifyToggleIsEnabledForFieldsFeature(Section.PRODUCT, productName2, productSubstanceInformationExpectedFields)).trigger();
        add(new VerifyToggleIsEnabledForFieldsFeature(Section.PRODUCT, productName2, productProductIndicationExpectedFields)).trigger();
        add(new VerifyToggleIsEnabledForFieldsFeature(Section.PRODUCT, productName2, productDosageInformationTogglesExpectedFields)).trigger();
        add(new VerifyToggleIsEnabledForFieldsFeature(Section.PRODUCT, productName2, productBatchInformationExpectedFields)).trigger();
        add(new VerifyTwoLinedToggleIsEnabledForFieldFeature(Section.PRODUCT, productName2, UiSheetLabelsFromSnowflake_M_Z.TIME_BETWEEN_FIRST_DOSE_PRIMARY_EVENT__DRUG_VACCINE_COSMETIC__PRODUCT_ADMINISTRATION.getLocalizedLabel(), UIStrings.UNIT_WITH_BRACKETS)).trigger();
        add(new VerifyTwoLinedToggleIsEnabledForFieldFeature(Section.PRODUCT, productName2, UiSheetLabelsFromSnowflake_M_Z.TIME_BETWEEN_LAST_DOSE_PRIMARY_EVENT__DRUG_VACCINE_COSMETIC__PRODUCT_ADMINISTRATION.getLocalizedLabel(), UIStrings.UNIT_WITH_BRACKETS)).trigger();

        add(new ClickOnCreateFollowUpAndAcceptPopUpFeature()).trigger();
        add(new WaitUntilFollowUpCreatedFeature(getIntakeModel().getIntakeId(), AppUser.CASE_INTAKE_US_SUPERVISOR)).trigger();

        String followUpCaseId = CaseQuery.getCaseIdByCaseNumberAndStatus(getCaseModel().getCaseNumber(), AppUser.CASE_PROCESSING_SUPERVISOR, Status.FU1.getName());

        add(new ChangeCaseOwnerFeature(followUpCaseId, AppUser.CASE_PROCESSING_SUPERVISOR)).trigger();
        add(new LoginAnotherUserFeature(AppUser.CASE_PROCESSING_SUPERVISOR)).trigger();
        add(new OpenCaseProcessingAppAndOpenCaseByIdFeature(followUpCaseId)).trigger();
        add(new VerifyFollowUpCreatedNotificationFeature()).trigger();

        add(new VerifyProductAllFieldsFeature(List.of(product1ModelForCase))).trigger();
        add(new OpenProductSectionFeature(product1ModelForCase)).trigger();
        add(new ClickHotkeyToExpandCollapseSearchResults()).trigger();
        add(new VerifyGridValueForSectionAndColumnFeature(RelatedList.SUBSTANCE_INFORMATION.getText(), substanceName, UiSheetLabelsFromSnowflake_M_Z.SUBSTANCE_NAME__DRUG_VACCINE_COSMETIC__SUBSTANCE_INFORMATION.getLocalizedLabel(), substanceName)).trigger();
        add(new VerifyGridValueForSectionAndColumnFeature(RelatedList.SUBSTANCE_INFORMATION.getText(), substanceName, UiSheetLabelsFromSnowflake_M_Z.STRENGTH__DRUG_VACCINE_COSMETIC__SUBSTANCE_INFORMATION.getLocalizedLabel(), strength)).trigger();
        add(new VerifyGridValueForSectionAndColumnFeature(RelatedList.SUBSTANCE_INFORMATION.getText(), substanceName, UiSheetLabelsFromSnowflake_M_Z.STRENGTH_UNIT__DRUG_VACCINE_COSMETIC__SUBSTANCE_INFORMATION.getLocalizedLabel(), strengthUnit)).trigger();
        add(new VerifyGridValueForSectionAndColumnFeature(RelatedList.PRODUCT_INDICATION.getText(), EventsAsReported.RASH.getEventValue(), UiSheetLabelsFromSnowflake_D_L.INDICATION_AS_REPORTED__DRUG_VACCINE_COSMETIC__PRODUCT_INDICATION.getLocalizedLabel(), EventsAsReported.RASH.getEventValue())).trigger();
        add(new VerifyGridValueForSectionAndColumnFeature(RelatedList.PRODUCT_INDICATION.getText(), EventsAsReported.RASH.getEventValue(), UiSheetLabelsFromSnowflake_D_L.INDICATION_MEDDRA_LLT__DRUG_VACCINE_COSMETIC__PRODUCT_INDICATION.getLocalizedLabel(), EventsAsReported.RASH.getEventValue())).trigger();
        add(new VerifyDosageInformationOnDosageInformationDetailsPageFeature(dosageComponentModel)).trigger();
        add(new OpenDosageInformationSectionFeature(dosageComponentModel)).trigger();
        add(new VerifyBatchInformationOnBatchInformationDetailsPageFeature(batchInformationComponentModel)).trigger();
        add(new CloseActiveSubtabInCPFeature()).trigger();
        add(new CloseActiveSubtabInCPFeature()).trigger();

        add(new VerifyProductAllFieldsFeature(List.of(product2ModelForCase))).trigger();
        add(new OpenProductSectionFeature(product2ModelForCase)).trigger();
        add(new ClickHotkeyToExpandCollapseSearchResults()).trigger();
        add(new VerifyGridValueForSectionAndColumnFeature(RelatedList.SUBSTANCE_INFORMATION.getText(), substanceName2, UiSheetLabelsFromSnowflake_M_Z.SUBSTANCE_NAME__DRUG_VACCINE_COSMETIC__SUBSTANCE_INFORMATION.getLocalizedLabel(), substanceName2)).trigger();
        add(new VerifyGridValueForSectionAndColumnFeature(RelatedList.SUBSTANCE_INFORMATION.getText(), substanceName2, UiSheetLabelsFromSnowflake_M_Z.STRENGTH__DRUG_VACCINE_COSMETIC__SUBSTANCE_INFORMATION.getLocalizedLabel(), strength2)).trigger();
        add(new VerifyGridValueForSectionAndColumnFeature(RelatedList.SUBSTANCE_INFORMATION.getText(), substanceName2, UiSheetLabelsFromSnowflake_M_Z.STRENGTH_UNIT__DRUG_VACCINE_COSMETIC__SUBSTANCE_INFORMATION.getLocalizedLabel(), strengthUnit2)).trigger();
        add(new VerifyGridValueForSectionAndColumnFeature(RelatedList.PRODUCT_INDICATION.getText(), EventsAsReported.FEVER_LOWERCASE.getEventValue(), UiSheetLabelsFromSnowflake_D_L.INDICATION_AS_REPORTED__DRUG_VACCINE_COSMETIC__PRODUCT_INDICATION.getLocalizedLabel(), EventsAsReported.FEVER_LOWERCASE.getEventValue())).trigger();
        add(new VerifyGridValueForSectionAndColumnFeature(RelatedList.PRODUCT_INDICATION.getText(), EventsAsReported.FEVER_LOWERCASE.getEventValue(), UiSheetLabelsFromSnowflake_D_L.INDICATION_MEDDRA_LLT__DRUG_VACCINE_COSMETIC__PRODUCT_INDICATION.getLocalizedLabel(), EventsAsReported.FEVER_LOWERCASE.getEventValue())).trigger();
        add(new VerifyDosageInformationOnDosageInformationDetailsPageFeature(dosageComponentModel2)).trigger();
        add(new OpenDosageInformationSectionFeature(dosageComponentModel2)).trigger();
        add(new VerifyBatchInformationOnBatchInformationDetailsPageFeature(batchInformationComponentModel2)).trigger();
        add(new NavigateToCase(followUpCaseId)).trigger();

        add(new ClickOnDocumentNameAndSwitchToSecondTabFeature()).trigger();

        add(new ScrollToSectionOfReportFeature(sectionsToScroll)).trigger();

        add(new VerifyProductFieldValuesForCaseOrIntakeOnDifferenceOrSummaryReportFeature(product1ModelForCaseReport, productSubsectionName)).trigger();

        add(new VerifySubstanceFieldValuesForCaseOrIntakeOnDifferenceOrSummaryReportFeature(substanceComponentModelReport, productSubsectionName)).trigger();

        add(new VerifyDosageFieldValuesForCaseOrIntakeOnDifferenceOrSummaryReportFeature(dosageComponentModelReport, productSubsectionName)).trigger();

        add(new VerifyFieldValuesForCaseOrIntakeOnDifferenceOrSummaryReportFeature(Section.PRODUCT.getValue(), productSubsectionName, UiSheetLabelsFromSnowflake_A_C.BATCH_LOT_NUMBER__DRUG_VACCINE_COSMETIC__BATCH_INFORMATION.getLocalizedLabel(), batchInformationComponentModel.getBatchLotNumber(), columIndex1)).trigger();
        add(new VerifyFieldValuesForCaseOrIntakeOnDifferenceOrSummaryReportFeature(Section.PRODUCT.getValue(), productSubsectionName, UiSheetLabelsFromSnowflake_D_L.EXPIRATION_DATE__DRUG_VACCINE_COSMETIC__BATCH_INFORMATION.getLocalizedLabel(), batchInformationComponentModel.getExpirationDate(), columIndex1)).trigger();

        add(new VerifyFieldValuesForCaseOrIntakeOnDifferenceOrSummaryReportFeature(Section.PRODUCT.getValue(), productSubsectionName, UiSheetLabelsFromSnowflake_D_L.INDICATION_AS_REPORTED__DRUG_VACCINE_COSMETIC__PRODUCT_INDICATION.getLocalizedLabel(), EventsAsReported.RASH.getEventValue(), columIndex1)).trigger();
        add(new VerifyFieldValuesForCaseOrIntakeOnDifferenceOrSummaryReportFeature(Section.PRODUCT.getValue(), productSubsectionName, UiSheetLabelsFromSnowflake_D_L.INDICATION_MEDDRA_LLT__DRUG_VACCINE_COSMETIC__PRODUCT_INDICATION.getLocalizedLabel(), indicationLLT, columIndex1)).trigger();

        add(new VerifyProductFieldValuesForCaseOrIntakeOnDifferenceOrSummaryReportFeature(product2ModelForCaseReport, productSubsectionName2)).trigger();

        add(new VerifySubstanceFieldValuesForCaseOrIntakeOnDifferenceOrSummaryReportFeature(substanceComponentModel2Report, productSubsectionName2)).trigger();

        add(new VerifyDosageFieldValuesForCaseOrIntakeOnDifferenceOrSummaryReportFeature(dosageComponentModel2Report, productSubsectionName2)).trigger();

        add(new VerifyFieldValuesForCaseOrIntakeOnDifferenceOrSummaryReportFeature(Section.PRODUCT.getValue(), productSubsectionName2, UiSheetLabelsFromSnowflake_A_C.BATCH_LOT_NUMBER__DRUG_VACCINE_COSMETIC__BATCH_INFORMATION.getLocalizedLabel(), batchInformationComponentModel2.getBatchLotNumber(), columIndex1)).trigger();
        add(new VerifyFieldValuesForCaseOrIntakeOnDifferenceOrSummaryReportFeature(Section.PRODUCT.getValue(), productSubsectionName2, UiSheetLabelsFromSnowflake_D_L.EXPIRATION_DATE__DRUG_VACCINE_COSMETIC__BATCH_INFORMATION.getLocalizedLabel(), batchInformationComponentModel2.getExpirationDate(), columIndex1)).trigger();

        add(new VerifyFieldValuesForCaseOrIntakeOnDifferenceOrSummaryReportFeature(Section.PRODUCT.getValue(), productSubsectionName2, UiSheetLabelsFromSnowflake_D_L.INDICATION_AS_REPORTED__DRUG_VACCINE_COSMETIC__PRODUCT_INDICATION.getLocalizedLabel(), EventsAsReported.FEVER_LOWERCASE.getEventValue(), columIndex1)).trigger();
        add(new VerifyFieldValuesForCaseOrIntakeOnDifferenceOrSummaryReportFeature(Section.PRODUCT.getValue(), productSubsectionName2, UiSheetLabelsFromSnowflake_D_L.INDICATION_MEDDRA_LLT__DRUG_VACCINE_COSMETIC__PRODUCT_INDICATION.getLocalizedLabel(), indicationLLT2, columIndex1)).trigger();

        File summaryReport = CaseProcessingPageFactory.getCaseProcessingComponents().downloadSummaryReport();
        TestArtifactsCollection.addingArtifact("ELEM-158996", summaryReport.getName());

        add(new VerifyUnmatchedFieldsRedForCaseAndIntakeSummaryReportFeature(summaryReport, productExpectedFields, rowNumber1)).trigger();
        add(new VerifyUnmatchedFieldsRedForCaseAndIntakeSummaryReportFeature(summaryReport, productSubstanceInformationExpectedFields, rowNumber1)).trigger();
        add(new VerifyUnmatchedFieldsRedForCaseAndIntakeSummaryReportFeature(summaryReport, productProductIndicationExpectedFields, rowNumber1)).trigger();
        add(new VerifyUnmatchedFieldsRedForCaseAndIntakeSummaryReportFeature(summaryReport, productDosageInformationExpectedFields, rowNumber1)).trigger();
        add(new VerifyUnmatchedFieldsRedForCaseAndIntakeSummaryReportFeature(summaryReport, productBatchInformationExpectedFields, rowNumber1)).trigger();
        add(new VerifyUnmatchedFieldsRedForCaseAndIntakeOnSummaryReportFeature(summaryReport, UIStrings.FATHER, C, rowNumber1)).trigger();
        add(new VerifyUnmatchedFieldsRedForCaseAndIntakeOnSummaryReportFeature(summaryReport, Section.EVENT.getValue(), C, rowNumber1)).trigger();
        add(new VerifyUnmatchedFieldsRedForCaseAndIntakeOnSummaryReportFeature(summaryReport, UIStrings.EVENT_UNIT, C, rowNumber1)).trigger();
        add(new VerifyUnmatchedFieldsRedForCaseAndIntakeOnSummaryReportFeature(summaryReport, Section.EVENT.getValue(), C, rowNumber2)).trigger();
        add(new VerifyUnmatchedFieldsRedForCaseAndIntakeOnSummaryReportFeature(summaryReport, UIStrings.EVENT_UNIT, C, rowNumber2)).trigger();

        add(new VerifyNewFieldsGreenForCaseAndIntakeSummaryReportFeature(summaryReport, productExpectedFields, rowNumber2)).trigger();
        add(new VerifyNewFieldsGreenForCaseAndIntakeSummaryReportFeature(summaryReport, productSubstanceInformationExpectedFields, rowNumber2)).trigger();
        add(new VerifyNewFieldsGreenForCaseAndIntakeSummaryReportFeature(summaryReport, productProductIndicationExpectedFields, rowNumber2)).trigger();
        add(new VerifyNewFieldsGreenForCaseAndIntakeSummaryReportFeature(summaryReport, productDosageInformationExpectedFields, rowNumber2)).trigger();
        add(new VerifyNewFieldsGreenForCaseAndIntakeSummaryReportFeature(summaryReport, productBatchInformationExpectedFields, rowNumber2)).trigger();
        add(new VerifyNewFieldsGreenForCaseAndIntakeOnSummaryReportFeature(summaryReport, UIStrings.FATHER, I, rowNumber2)).trigger();
        add(new VerifyNewFieldsGreenForCaseAndIntakeOnSummaryReportFeature(summaryReport, Section.EVENT.getValue(), I, rowNumber3)).trigger();
        add(new VerifyNewFieldsGreenForCaseAndIntakeOnSummaryReportFeature(summaryReport, UIStrings.EVENT_UNIT, I, rowNumber3)).trigger();
        add(new VerifyNewFieldsGreenForCaseAndIntakeOnSummaryReportFeature(summaryReport, Section.EVENT.getValue(), I, rowNumber4)).trigger();
        add(new VerifyNewFieldsGreenForCaseAndIntakeOnSummaryReportFeature(summaryReport, UIStrings.EVENT_UNIT, I, rowNumber4)).trigger();

        Response deltaJsonResponse = CaseIntakePageFactory.getCaseProcessingComponents().getDeltaJson(getIntakeModel().getIntakeNumber(), String.valueOf(AppUser.CASE_INTAKE_US_SUPERVISOR));
        DataInsert_ExtentReport.jsonDataInsert("Delta Json for: " + getIntakeModel().getIntakeNumber(), deltaJsonResponse.getBody().asString());

        add(new VerifyDeltaJSONContainsBooleanFieldValueFeature(deltaJsonResponse, product2ModelForCaseReport.getCompoundedProduct(), compoundedProduct)).trigger();
        add(new VerifyDeltaJSONContainsBooleanFieldValueFeature(deltaJsonResponse, product2ModelForCaseReport.getOtcProduct(), otcProduct)).trigger();
        add(new VerifyDeltaJSONContainsBooleanFieldValueFeature(deltaJsonResponse, product2ModelForCaseReport.getGenericProduct(), genericProduct)).trigger();
        add(new VerifyDeltaJSONContainsBooleanFieldValueFeature(deltaJsonResponse, product2ModelForCaseReport.getBiosimilarProduct(), biosimilarProduct)).trigger();
        add(new VerifyDeltaJSONContainsFieldValueFeature(deltaJsonResponse, product2ModelForCaseReport.getInteraction(), interaction)).trigger();
        add(new VerifyDeltaJSONContainsFieldValueFeature(deltaJsonResponse, product2ModelForCaseReport.getContraindicated(), contraindicated)).trigger();
        add(new VerifyDeltaJSONContainsBooleanFieldValueFeature(deltaJsonResponse, product2ModelForCaseReport.getDrugNotAdministered(), drugNotAdministered)).trigger();
        add(new VerifyDeltaJSONContainsFieldValueFeature(deltaJsonResponse, product2ModelForCaseReport.getActionTaken(), actionTaken)).trigger();
        add(new VerifyDeltaJSONContainsBooleanFieldValueFeature(deltaJsonResponse, product2ModelForCaseReport.getMedicationError(), medicationError)).trigger();
        add(new VerifyDeltaJSONContainsBooleanFieldValueFeature(deltaJsonResponse, product2ModelForCaseReport.getOffLabelUse(), offLabelUse)).trigger();
        add(new VerifyDeltaJSONContainsBooleanFieldValueFeature(deltaJsonResponse, product2ModelForCaseReport.getMisuse(), misuse)).trigger();
        add(new VerifyDeltaJSONContainsBooleanFieldValueFeature(deltaJsonResponse, product2ModelForCaseReport.getAbuse(), abuse)).trigger();
        add(new VerifyDeltaJSONContainsBooleanFieldValueFeature(deltaJsonResponse, product2ModelForCaseReport.getOverdose(), overdose)).trigger();
        add(new VerifyDeltaJSONContainsBooleanFieldValueFeature(deltaJsonResponse, product2ModelForCaseReport.getOccupationalExposure(), occupationalExposure)).trigger();
        add(new VerifyDeltaJSONContainsBooleanFieldValueFeature(deltaJsonResponse, product2ModelForCaseReport.getCounterfeit(), counterfeit)).trigger();
        add(new VerifyDeltaJSONContainsBooleanFieldValueFeature(deltaJsonResponse, product2ModelForCaseReport.getExposureViaSemenDrugTakenByFather(), exposureViaSemenDrugTakenByFather)).trigger();
        add(new VerifyDeltaJSONContainsBooleanFieldValueFeature(deltaJsonResponse, product2ModelForCaseReport.getDrugTakenBeyondExpiryDate(), drugTakenBeyondExpiryDate)).trigger();

        add(new VerifyDeltaJSONContainsIntegerFieldValueFeature(deltaJsonResponse, product2ModelForCaseReport.getCumulativeDose(), cumulativeDoseToFirstEvent)).trigger();
        add(new VerifyDeltaJSONContainsFieldValueFeature(deltaJsonResponse, product2ModelForCaseReport.getCumulativeDoseUnit(), cumulativeDoseToFirstEventUnit)).trigger();
        add(new VerifyDeltaJSONContainsIntegerFieldValueFeature(deltaJsonResponse, product2ModelForCaseReport.getTimeBetweenFirstDose(), timeBetweenFirstDosePrimaryEvent)).trigger();
        add(new VerifyDeltaJSONContainsFieldValueFeature(deltaJsonResponse, product2ModelForCaseReport.getTimeBetweenFirstDoseUnit(), timeBetweenFirstDosePrimaryEventUnit)).trigger();
        add(new VerifyDeltaJSONContainsIntegerFieldValueFeature(deltaJsonResponse, product2ModelForCaseReport.getTimeBetweenLastDose(), timeBetweenLastDosePrimaryEvent)).trigger();
        add(new VerifyDeltaJSONContainsFieldValueFeature(deltaJsonResponse, product2ModelForCaseReport.getTimeBetweenLastDoseUnit(), timeBetweenLastDosePrimaryEventUnit)).trigger();
        add(new VerifyDeltaJSONContainsIntegerFieldValueFeature(deltaJsonResponse, product2ModelForCaseReport.getGestationPeriod(), gestationPeriodAtExposure)).trigger();
        add(new VerifyDeltaJSONContainsFieldValueFeature(deltaJsonResponse, product2ModelForCaseReport.getGestationPeriodUnit(), gestationPeriodAtExposureUnit)).trigger();

        add(new VerifyDeltaJSONContainsFieldValueFeature(deltaJsonResponse, dosageComponentModel2JSON.getStartDate(), startDate)).trigger();
        add(new VerifyDeltaJSONContainsIntegerFieldValueFeature(deltaJsonResponse, dosageComponentModel2JSON.getDurationOfAdministration(), durationOfDrugAdministration)).trigger();
        add(new VerifyDeltaJSONContainsFieldValueFeature(deltaJsonResponse, dosageComponentModel2JSON.getDurationOfAdministrationUnit(), durationOfDrugAdministrationUnit)).trigger();
        add(new VerifyDeltaJSONContainsFieldValueFeature(deltaJsonResponse, dosageComponentModel2JSON.getDosageText(), dosage)).trigger();
        add(new VerifyDeltaJSONContainsIntegerFieldValueFeature(deltaJsonResponse, dosageComponentModel2JSON.getDose(), dose)).trigger();
        add(new VerifyDeltaJSONContainsFieldValueFeature(deltaJsonResponse, dosageComponentModel2JSON.getDoseUnit(), doseUnit)).trigger();
        add(new VerifyDeltaJSONContainsFieldValueFeature(deltaJsonResponse, dosageComponentModel2JSON.getFrequency(), frequenccy)).trigger();
        add(new VerifyDeltaJSONContainsFieldValueFeature(deltaJsonResponse, dosageComponentModel2JSON.getRouteOfAdministration(), routeOfAdministration)).trigger();
        add(new VerifyDeltaJSONContainsFieldValueFeature(deltaJsonResponse, dosageComponentModel2JSON.getRouteOfAdministrationEDQM(), routeOfAdministrationEDQM)).trigger();
        add(new VerifyDeltaJSONContainsIntegerFieldValueFeature(deltaJsonResponse, dosageComponentModel2JSON.getDoseNumber(), doseNumber)).trigger();
        add(new VerifyDeltaJSONContainsFieldValueFeature(deltaJsonResponse, dosageComponentModel2JSON.getVaccinationSite(), vaccinationSite)).trigger();

        add(new VerifyDeltaJSONContainsFieldValueFeature(deltaJsonResponse, batchInformationComponentModel2JSON.getBatchLotNumber(), batchLotNumber)).trigger();
        add(new VerifyDeltaJSONContainsFieldValueFeature(deltaJsonResponse, batchInformationComponentModel2JSON.getExpirationDate(), expirationDate)).trigger();

        add(new VerifyDeltaJSONContainsFieldValueFeature(deltaJsonResponse, substanceComponentModel2Report.getSubstanceName(), substanceNamePath)).trigger();
        add(new VerifyDeltaJSONContainsIntegerFieldValueFeature(deltaJsonResponse, substanceComponentModel2Report.getStrength(), strengthPath)).trigger();
        add(new VerifyDeltaJSONContainsFieldValueFeature(deltaJsonResponse, substanceComponentModel2Report.getStrengthUnit(), strengthUnitPath)).trigger();

        add(new VerifyDeltaJSONContainsFieldValueFeature(deltaJsonResponse, EventsAsReported.FEVER_LOWERCASE.getEventValue(), indicationAsReported)).trigger();
        add(new VerifyDeltaJSONContainsFieldValueFeature(deltaJsonResponse, EventsAsReported.FEVER_LOWERCASE.getEventValue(), indicationMedDRALLT)).trigger();
    }
}