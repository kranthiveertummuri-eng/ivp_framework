package web.caseintake.intakeitems.ELEM_124070;

import data.enums.AppUser;
import data.enums.InterfaceLanguage;
import data.picklists.Justification;
import data.picklists.RelationshipStatus;
import data.picklists.Section;
import db.labels.UiSheetLabelsFromSnowflake_A_C;
import db.labels.UiSheetLabelsFromSnowflake_D_L;
import db.labels.UiSheetLabelsFromSnowflake_M_Z;
import domain.web.featuresimpl.caseintake.differencereport.VerifyFieldLabelsDisplayedOnDifferenceOrSummaryReportFeature;
import domain.web.featuresimpl.caseintake.intakeitems.OpenIntakeByIdFeature;
import domain.web.featuresimpl.chromium.*;
import domain.web.pageobjects.pages.CaseProcessingPageFactory;
import io.qameta.allure.Description;
import io.qameta.allure.TmsLink;
import io.qameta.allure.TmsLinks;
import data.models.caseintake.CaseComponentModel;
import data.models.caseintake.IntakeComponentModel;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;
import synapsert.models.TestArtifactsCollection;
import utils.LocalizationUtils;
import utils.TestContext;
import utils.TestData;
import web.caseintake.CIBaseWebTest;

import java.io.File;
import java.util.List;

import static data.constans.UIStrings.PRODUCT_INFORMATION;

public class ELEM_124070_verifyNFSetForProductDrugDeviceVaccineSectionOnCaseCompareScreenAndDifferenceReport extends CIBaseWebTest {

    private String product1Name;
    private String product2Name;
    private String product3Name;
    private String productInformationSectionName;
    List<String> product1CCExpectedFields;
    List<String> product2CCExpectedFields;
    List<String> product3CCExpectedFields;

    @BeforeClass(alwaysRun = true)
    public void beforeClass_ELEM_124070() {

        TestContext.setCurrentLocalization(InterfaceLanguage.JAPANESE);

        product1Name = LocalizationUtils.translate(Section.PRODUCT.getValue()) + " #1";
        product2Name = LocalizationUtils.translate(Section.PRODUCT.getValue()) + " #2";
        product3Name = LocalizationUtils.translate(Section.PRODUCT.getValue()) + " #3";
        productInformationSectionName = LocalizationUtils.translate(PRODUCT_INFORMATION);

        product1CCExpectedFields = List.of(UiSheetLabelsFromSnowflake_A_C.BATCH_LOT_NUMBER__DEVICE__DEVICE_DETAILS.getLocalizedLabel() + " (NF)");

        product2CCExpectedFields = List.of(UiSheetLabelsFromSnowflake_D_L.FORMULATION__DRUG_VACCINE_COSMETIC__PRODUCT_INFORMATION.getLocalizedLabel() + " (NF)",
                UiSheetLabelsFromSnowflake_M_Z.ROUTE_OF_ACQUIRING_OTC_DRUG__DRUG_COSMETIC__PRODUCT_INFORMATION.getLocalizedLabel() + " (NF)",
                UiSheetLabelsFromSnowflake_D_L.FIRST_DOSE__DRUG_COSMETIC__PRODUCT_ADMINISTRATION.getLocalizedLabel() + " (NF)",
                UiSheetLabelsFromSnowflake_D_L.LAST_DOSE__DRUG_COSMETIC__PRODUCT_ADMINISTRATION.getLocalizedLabel() + " (NF)",
                UiSheetLabelsFromSnowflake_D_L.INDICATION_AS_REPORTED__DRUG_VACCINE_COSMETIC__PRODUCT_INDICATION.getLocalizedLabel() + " (NF)",
                UiSheetLabelsFromSnowflake_M_Z.START_DATE__DRUG_VACCINE_COSMETIC__DOSAGE_INFORMATION.getLocalizedLabel() + " (NF)",
                UiSheetLabelsFromSnowflake_D_L.END_DATE__DRUG_COSMETIC__DOSAGE_INFORMATION.getLocalizedLabel() + " (NF)",
                UiSheetLabelsFromSnowflake_M_Z.ROUTE_OF_ADMINISTRATION__DRUG_VACCINE_COSMETIC__DOSAGE_INFORMATION.getLocalizedLabel() + " (NF)",
                UiSheetLabelsFromSnowflake_M_Z.PARENT_ROUTE_OF_ADMINISTRATION__DRUG_VACCINE_COSMETIC__DOSAGE_INFORMATION.getLocalizedLabel() + " (NF)",
                UiSheetLabelsFromSnowflake_A_C.BATCH_LOT_NUMBER__DEVICE__DEVICE_DETAILS.getLocalizedLabel() + " (NF)");

        product3CCExpectedFields = List.of(UiSheetLabelsFromSnowflake_D_L.FORMULATION__DRUG_VACCINE_COSMETIC__PRODUCT_INFORMATION.getLocalizedLabel() + " (NF)",
                UiSheetLabelsFromSnowflake_D_L.FIRST_DOSE__DRUG_COSMETIC__PRODUCT_ADMINISTRATION.getLocalizedLabel() + " (NF)",
                UiSheetLabelsFromSnowflake_M_Z.ROUTE_OF_ADMINISTRATION__DRUG_VACCINE_COSMETIC__DOSAGE_INFORMATION.getLocalizedLabel() + " (NF)",
                UiSheetLabelsFromSnowflake_A_C.BATCH_LOT_NUMBER__DEVICE__DEVICE_DETAILS.getLocalizedLabel() + " (NF)");
    }

    private CaseComponentModel getCaseModel() {
        return CaseComponentModel.builder()
                .caseId(String.valueOf(TestData.csvMap.get("ELEM-124070-CASE01").getCSR_ID().get(0)))
                .caseNumber(String.valueOf(TestData.csvMap.get("ELEM-124070-CASE01").getCSR_NUMBER().get(0)))
                .build();
    }

    private IntakeComponentModel getIntakeModel() {
        return IntakeComponentModel.builder()
                .intakeId(String.valueOf(TestData.csvMap.get("ELEM-124070-INTAKE01").getINTAKE_ID().get(0)))
                .intakeNumber(String.valueOf(TestData.csvMap.get("ELEM-124070-INTAKE01").getINTAKE_NUMBER().get(0)))
                .build();
    }

    @TmsLinks({@TmsLink("ELEM-124070")})
    @Description("Full IVP Mode - False| FCCM Japan| Verify NF SET other than 1 fields for Product-Drug, Device, Vaccine section on Case Compare screen, Difference Report and Merge Report")
    @Test(groups = {"ELEM-124070", "Smoke", "V7", "Japan", "CI"})
    public void ELEM_124070_verifyNFSetForProductDrugDeviceVaccineSectionOnCaseCompareScreenAndDifferenceReport() {

        add(new OpenIntakeByIdFeature(getIntakeModel().getIntakeId(), getIntakeModel())).trigger(AppUser.CASE_INTAKE_JAPAN_SUPERVISOR);
        add(new LaunchDuplicateSearchAndSearchCaseByNumberAndClickOnCompareButtonFeature(getCaseModel().getCaseNumber())).triggerWithoutLogin();
        add(new VerifyHeaderFieldsOnCaseCompareFeature()).triggerWithoutLogin();
        add(new VerifyIfFieldsLabelsAreDisplayedFeature(Section.PRODUCT, product1Name, product1CCExpectedFields)).triggerWithoutLogin();
        add(new VerifyIfFieldsLabelsAreDisplayedFeature(Section.PRODUCT, product2Name, product2CCExpectedFields)).triggerWithoutLogin();
        add(new VerifyIfFieldsLabelsAreDisplayedFeature(Section.PRODUCT, product3Name, product3CCExpectedFields)).triggerWithoutLogin();
        add(new SwitchToDifferenceReportAndVerifyItOpenedFeature()).triggerWithoutLogin();

        File differenceReport = CaseProcessingPageFactory.getCaseProcessingComponents().downloadSummaryReport();
        TestArtifactsCollection.addingArtifact("ELEM-124070", differenceReport.getName());

        add(new VerifyFieldLabelsDisplayedOnDifferenceOrSummaryReportFeature(productInformationSectionName, productInformationSectionName + " #1", product1CCExpectedFields)).triggerWithoutLogin();
        add(new VerifyFieldLabelsDisplayedOnDifferenceOrSummaryReportFeature(productInformationSectionName, productInformationSectionName + " #2", product2CCExpectedFields)).triggerWithoutLogin();
        add(new VerifyFieldLabelsDisplayedOnDifferenceOrSummaryReportFeature(productInformationSectionName, productInformationSectionName + " #3", product3CCExpectedFields)).triggerWithoutLogin();
        add(new SwitchToCaseComparisonTabFeature()).triggerWithoutLogin();

        add(new SelectRelationshipStatusAndProvideJustificationFeature(RelationshipStatus.PROCEED_TO_MERGE, Justification.INCOMING_FILE_CONTAINS_FOLLOWUP_INFORMATION_TO_EXISTING_CASE_SELECTED)).triggerWithoutLogin();
        add(new VerifyCaseMergeScreenDisplayedFeature()).triggerWithoutLogin();
        add(new ClickOnCreateFollowUpAndAcceptPopUpFeature()).triggerWithoutLogin();
        add(new WaitUntilFollowUpCreatedFeature(getIntakeModel().getIntakeId(), AppUser.CASE_INTAKE_JAPAN_SUPERVISOR)).triggerWithoutLogin();
    }
}