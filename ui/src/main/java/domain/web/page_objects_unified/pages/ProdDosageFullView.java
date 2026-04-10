package domain.web.page_objects_unified.pages;

import com.codeborne.selenide.SelenideElement;
import data.constans.UIStrings;
import db.labels.UiSheetLabelsFromSnowflake_A_C;
import db.labels.UiSheetLabelsFromSnowflake_D_L;
import db.labels.UiSheetLabelsFromSnowflake_M_Z;
import domain.web.pageobjects.components.FullViewComponent;
import domain.web.pageobjects.components.GridComponent;
import domain.web.pageobjects.components.RelatedList;
import domain.web.pageobjects.components.salesforce.GlobalHeader;
import domain.web.pageobjects.overlays.caseintake.itemoverlay.IDeleteRowOverlay;
import domain.web.pageobjects.pages.CaseIntakePageFactory;
import org.testng.Assert;
import utils.JavaScriptFunction;
import utils.LocalizationUtils;
import utils.TimeUtils;

import static com.codeborne.selenide.Selenide.$x;
import static data.constans.UIStrings.NULL_FLAVOR_PREFIX;
import static domain.web.page_objects_unified.pages.UnifiedPageFactory.getCaseProcessingComponents;
import static utils.LocalizationUtils.translate;

public class ProdDosageFullView implements IProdDosageFullView {

    private final SelenideElement parent = $x(".//section[contains(@class,'tabContent active')]");
    private final FullViewComponent fullViewComponent = new FullViewComponent(GlobalHeader.ACTIVE_WINDOW_PARENT);
    private final GridComponent gridComponent = new GridComponent(GlobalHeader.ACTIVE_WINDOW_PARENT);

    @Override
    public IProdDosageFullViewEdit clickOnEditButtonFullView() {
        getCaseProcessingComponents(parent, this).clickOnEditButtonFullView();
        JavaScriptFunction.waitForHTML();
        TimeUtils.waitABit();
        return UnifiedPageFactory.getProdDosageFullViewEditPage();
    }

    @Override
    public IProdDosageFullView clickOnSaveButtonFullView() {
        getCaseProcessingComponents(parent, this).clickOnSaveButtonFullView();
        return UnifiedPageFactory.getProdDosageFullViewPage();
    }

    @Override
    public IProdDosageFullView verifyStartDate(String startDate) {
        Assert.assertEquals(fullViewComponent.getFieldText(UiSheetLabelsFromSnowflake_M_Z.START_DATE__DRUG_VACCINE_COSMETIC__DOSAGE_INFORMATION.getLocalizedLabel()), startDate, "Start date does not match");
        return UnifiedPageFactory.getProdDosageFullViewPage();
    }

    @Override
    public IProdDosageFullView verifyEndDate(String endDate) {
        Assert.assertEquals(fullViewComponent.getFieldText(UiSheetLabelsFromSnowflake_D_L.END_DATE__DRUG_COSMETIC__DOSAGE_INFORMATION.getLocalizedLabel()), endDate, "End date does not match");
        return UnifiedPageFactory.getProdDosageFullViewPage();
    }
    @Override
    public IProdDosageFullView verifyStartDateNFValue(String nfValue) {
        Assert.assertEquals(fullViewComponent.getFieldText(UiSheetLabelsFromSnowflake_M_Z.START_DATE__DRUG_VACCINE_COSMETIC__DOSAGE_INFORMATION.getLocalizedLabel().concat(NULL_FLAVOR_PREFIX)), nfValue, "Start date does not match");
        return UnifiedPageFactory.getProdDosageFullViewPage();
    }

    @Override
    public IProdDosageFullView verifyEndDateNFValue(String nfValue) {
        Assert.assertEquals(fullViewComponent.getFieldText(UiSheetLabelsFromSnowflake_D_L.END_DATE__DRUG_COSMETIC__DOSAGE_INFORMATION.getLocalizedLabel().concat(NULL_FLAVOR_PREFIX)), nfValue, "End date does not match");
        return UnifiedPageFactory.getProdDosageFullViewPage();
    }

    @Override
    public IProdDosageFullView verifyContinuingCB(String value) {
        getCaseProcessingComponents(parent, this).verifySelectDeselectCheckbox(parent, "Continuing", value);
        return UnifiedPageFactory.getProdDosageFullViewPage();
    }

    @Override
    public IProdDosageFullView verifyDurationDrugAdministration(String value) {
        Assert.assertEquals(fullViewComponent.getFieldText(UiSheetLabelsFromSnowflake_D_L.DURATION_OF_DRUG_ADMINISTRATION__DRUG_VACCINE_COSMETIC__DOSAGE_INFORMATION.getLocalizedLabel()), value,
                "Duration of Drug Administration does not match");
        return UnifiedPageFactory.getProdDosageFullViewPage();
    }

    @Override
    public IProdDosageFullView verifyDurationDrugAdministrationUnit(String value) {
        Assert.assertEquals(fullViewComponent.getFieldText(UiSheetLabelsFromSnowflake_D_L.DURATION_OF_DRUG_ADMINISTRATION_UNIT__DRUG_VACCINE_COSMETIC__DOSAGE_INFORMATION.getLocalizedLabel()), value,
                "Duration of Drug Administration Unit does not match");
        return UnifiedPageFactory.getProdDosageFullViewPage();
    }

    @Override
    public IProdDosageFullView verifyDosage(String value) {
        Assert.assertEquals(fullViewComponent.getFieldText(UiSheetLabelsFromSnowflake_D_L.DOSAGE__DRUG_VACCINE_COSMETIC__DOSAGE_INFORMATION.getLocalizedLabel()), value,
                "Dosage Text does not match");
        return UnifiedPageFactory.getProdDosageFullViewPage();
    }

    @Override
    public IProdDosageFullViewEdit verifyLabel(String label) {
        fullViewComponent.checkIfFieldExists(label);
        return UnifiedPageFactory.getProdDosageFullViewEditPage();
    }


    @Override
    public IProdDosageFullView verifyRouteAdministrationEDQM(String value) {
        getCaseProcessingComponents(parent, this).verifyTextInFullView(parent,  UiSheetLabelsFromSnowflake_M_Z.ROUTE_OF_ADMINISTRATION_EDQM__DRUG_VACCINE_COSMETIC__DOSAGE_INFORMATION.getLocalizedLabel(), value);
        return UnifiedPageFactory.getProdDosageFullViewPage();
    }

    @Override
    public IProdDosageFullView verifyParentRouteAdministrationEDQM(String value) {
        getCaseProcessingComponents(parent, this).verifyTextInFullView(parent, UIStrings.PARENT_ROUTE_OF_ADMINISTRATION_EDQM, value);
        return UnifiedPageFactory.getProdDosageFullViewPage();
    }

    @Override
    public IProdDosageFullView verifyDose(String value) {
        Assert.assertEquals(fullViewComponent.getFieldText(UiSheetLabelsFromSnowflake_D_L.DOSE__DRUG_VACCINE_COSMETIC__DOSAGE_INFORMATION.getLocalizedLabel()), value,
                "Dose does not match");
        return UnifiedPageFactory.getProdDosageFullViewPage();
    }

    @Override
    public IProdDosageFullView verifyDoseSequence(String value) {
        Assert.assertEquals(fullViewComponent.getFieldText("Dose Sequence"), value,
                "Dose Sequence does not match");
        return UnifiedPageFactory.getProdDosageFullViewPage();
    }

    @Override
    public IProdDosageFullView verifyDoseUnit(String value) {
        Assert.assertEquals(fullViewComponent.getFieldText(UiSheetLabelsFromSnowflake_D_L.DOSE_UNIT__DRUG_VACCINE_COSMETIC__DOSAGE_INFORMATION.getLocalizedLabel()), value,
                "Dose [Unit] does not match");
        return UnifiedPageFactory.getProdDosageFullViewPage();
    }

    @Override
    public IProdDosageFullView verifyFrequency(String value) {
        Assert.assertEquals(fullViewComponent.getFieldText(UiSheetLabelsFromSnowflake_D_L.FREQUENCY__DRUG_VACCINE_COSMETIC__DOSAGE_INFORMATION.getLocalizedLabel()), value,
                "Frequency does not match");
        return UnifiedPageFactory.getProdDosageFullViewPage();
    }

    @Override
    public IProdDosageFullView verifyNumberUnitsInterval(String value) {
        getCaseProcessingComponents(parent, this).verifyTextInFullView(parent, "Number of Units in the Interval", value);
        return UnifiedPageFactory.getProdDosageFullViewPage();
    }

    @Override
    public IProdDosageFullView verifyInterval(String value) {
        getCaseProcessingComponents(parent, this).verifyTextInFullView(parent, "Interval", value);
        return UnifiedPageFactory.getProdDosageFullViewPage();
    }

    @Override
    public IProdDosageFullView verifyDailyDose(String value) {
        getCaseProcessingComponents(parent, this).verifyTextInFullView(parent, "Daily Dose", value);
        return UnifiedPageFactory.getProdDosageFullViewPage();
    }

    @Override
    public IProdDosageFullView verifyRouteAdministration(String value) {
        Assert.assertEquals(fullViewComponent.getFieldText(UiSheetLabelsFromSnowflake_M_Z.ROUTE_OF_ADMINISTRATION__DRUG_VACCINE_COSMETIC__DOSAGE_INFORMATION.getLocalizedLabel()), value,
                "Route of Administration does not match");
        return UnifiedPageFactory.getProdDosageFullViewPage();
    }

    @Override
    public IProdDosageFullView verifyRouteAdministrationNF(String valueNF) {
        getCaseProcessingComponents(parent, this).verifyTextInFullView(parent, "Route of Administration (NullFlavor)", valueNF);
        return UnifiedPageFactory.getProdDosageFullViewPage();
    }


    @Override
    public IProdDosageFullView verifyParentRouteNF(String valueNF) {
        getCaseProcessingComponents(parent, this).verifyTextInFullView(parent, "Parent Route of Administration (NullFlavor)", valueNF);
        return UnifiedPageFactory.getProdDosageFullViewPage();
    }

    @Override
    public IProdDosageFullView verifyParentRoute(String value) {
        Assert.assertEquals(fullViewComponent.getFieldText("Parent Route of Administration"), value,
                "Parent Route of Administration does not match");
        return UnifiedPageFactory.getProdDosageFullViewPage();
    }

    @Override
    public IProdDosageFullView verifyActionTaken(String value) {
        getCaseProcessingComponents(parent, this).verifyTextInFullView(parent, "Action Taken", value);
        return UnifiedPageFactory.getProdDosageFullViewPage();
    }

    @Override
    public IBatchInformationFullViewEdit clickNewBatchInformation() {
        gridComponent.clickNewButtonOnGrid(LocalizationUtils.translate(RelatedList.BATCH_INFORMATION.getText()));
        return UnifiedPageFactory.getBatchInformationFullViewEditPage();
    }
    @Override
    public IBatchInformationFullViewEdit clickBatchInformationEditIcon(String cellText) {
        gridComponent.clickOnEditButtonInRowThatContainsText(LocalizationUtils.translate(RelatedList.BATCH_INFORMATION.getText()), cellText);
        return UnifiedPageFactory.getBatchInformationFullViewEditPage();
    }
    @Override
    public IBatchInformationFullView clickOnBatchInformationInGrid(String cellText) {
        gridComponent.clickOnCellButtonThatContainsText(LocalizationUtils.translate(RelatedList.BATCH_INFORMATION.getText()), cellText);
        return UnifiedPageFactory.getBatchInformationFullViewPage();
    }


    @Override
    public IProdDosageFullView verifyExpDateInBatchInformationGrid(String batchNumber, String expDate) {
        TimeUtils.tryWaitUntil(() -> expDate.equals(gridComponent
                .getCellText(LocalizationUtils.translate(RelatedList.BATCH_INFORMATION.getText()), batchNumber, UIStrings.EXPIRY_DATE)));
        Assert.assertEquals(expDate, gridComponent
                .getCellText(LocalizationUtils.translate(RelatedList.BATCH_INFORMATION.getText()),  batchNumber, UIStrings.EXPIRY_DATE));
        return UnifiedPageFactory.getProdDosageFullViewPage();
    }
    @Override
    public IDeleteRowOverlay clickBatchInformationDeleteButton(String batchInformation) {
        gridComponent.clickOnDeleteButtonInRowThatContainsCellWithExactText(LocalizationUtils.translate(RelatedList.BATCH_INFORMATION.getText()), batchInformation);
        return CaseIntakePageFactory.getDeleteRowOverlay();
    }
    @Override
    public IProdDosageFullView verifyBatchInfoRecordCount(int count) {
        TimeUtils.tryWaitUntil(() -> gridComponent.getListOfGridColumnValues(translate(RelatedList.BATCH_INFORMATION.getText()), UiSheetLabelsFromSnowflake_A_C.BATCH_LOT_NUMBER__DRUG_VACCINE_COSMETIC__BATCH_INFORMATION.getLocalizedLabel()).size() == count);
        Assert.assertEquals(gridComponent.getListOfGridColumnValues(translate(RelatedList.BATCH_INFORMATION.getText()), UiSheetLabelsFromSnowflake_A_C.BATCH_LOT_NUMBER__DRUG_VACCINE_COSMETIC__BATCH_INFORMATION.getLocalizedLabel()).size(), count, "Wrong Batch Info records count in grid");
        return UnifiedPageFactory.getProdDosageFullViewPage();
    }

    @Override
    public IProdDosageFullView verifyHomeInfusion(String value) {
        Assert.assertEquals(fullViewComponent.getFieldText("Home Infusion"), value,
                "Home Infusion does not match");
        return UnifiedPageFactory.getProdDosageFullViewPage();
    }

    @Override
    public IProdDosageFullView verifyDoseNumber(String value) {
        Assert.assertEquals(fullViewComponent.getFieldText(UiSheetLabelsFromSnowflake_D_L.DOSE_NUMBER__VACCINE__DOSAGE_INFORMATION.getLocalizedLabel()), value,
                "Dose Number does not match");
        return UnifiedPageFactory.getProdDosageFullViewPage();
    }

    @Override
    public IProdDosageFullView verifyVaccinationSite(String value) {
        Assert.assertEquals(fullViewComponent.getFieldText(UiSheetLabelsFromSnowflake_M_Z.VACCINATION_SITE__VACCINE__DOSAGE_INFORMATION.getLocalizedLabel()), value,
                "Vaccination Site does not match");
        return UnifiedPageFactory.getProdDosageFullViewPage();
    }

    @Override
    public IProdDosageFullView verifyVaccinationSiteNFValue(String value) {
        Assert.assertEquals(fullViewComponent.getFieldText( UIStrings.VACCINATION_SITE.concat(NULL_FLAVOR_PREFIX)), value,
                "Vaccination Site does not match");
        return UnifiedPageFactory.getProdDosageFullViewPage();
    }

    @Override
    public IProdDosageFullView verifyCycleSeries(String value) {
        Assert.assertEquals(fullViewComponent.getFieldText("Cycle/Series"), value,
                "Cycle/Series does not match");
        return UnifiedPageFactory.getProdDosageFullViewPage();
    }
}
