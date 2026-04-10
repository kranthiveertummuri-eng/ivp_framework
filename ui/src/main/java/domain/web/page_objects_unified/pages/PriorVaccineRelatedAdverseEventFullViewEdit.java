package domain.web.page_objects_unified.pages;

import com.codeborne.selenide.ClickOptions;
import com.codeborne.selenide.Condition;
import com.codeborne.selenide.SelenideElement;
import data.constans.UIStrings;
import data.sobjectfields.PatientPriorVaccineFields;
import data.sobjectfields.ProductFields;
import domain.web.page_objects_unified.overlays.ICPJDrugBrowserOverlay;
import domain.web.page_objects_unified.overlays.IMeddraBrowserSectionOverlay;
import domain.web.pageobjects.components.FullViewEditComponent;
import domain.web.pageobjects.overlays.IntakeForm.IProductSectionOverlay;
import org.testng.Assert;
import utils.LocalizationUtils;
import utils.TimeUtils;

import java.time.Duration;

import static com.codeborne.selenide.Condition.*;
import static com.codeborne.selenide.Selenide.$;
import static com.codeborne.selenide.Selenide.$x;
import static domain.web.page_objects_unified.pages.UnifiedPageFactory.getCaseProcessingComponents;

public class PriorVaccineRelatedAdverseEventFullViewEdit implements IPriorVaccineRelatedAdverseEventFullViewEdit {


    private final SelenideElement parent = $x("//section[contains(@class,'tabContent active')]");

    private final SelenideElement prodNameRepo = parent.$$("label").findBy(text(LocalizationUtils.translate("Product Name as Reported"))).parent().$x(".//input");
    private final SelenideElement aeAsRepo = parent.$$("label").findBy(text(LocalizationUtils.translate("AE as Reported"))).parent().$x(".//input");
    private SelenideElement priorVaccineNewEditParent = $("div.slds-modal__content.slds-p-around--medium");
    private SelenideElement medDRASearchButton = priorVaccineNewEditParent.$x(".//button[@title='" + LocalizationUtils.translate("MedDRA Launcher") + "']");
    private FullViewEditComponent fullViewEditComponent = new FullViewEditComponent(priorVaccineNewEditParent);
    private SelenideElement jdrugBrowserIcon = priorVaccineNewEditParent.$x(".//button[@title='" + LocalizationUtils.translate("JDrug Browser") + "']");

    @Override
    public IPriorVaccineRelatedAdverseEventFullViewEdit selectPatientRelation(String patientRelationValue) {
        getCaseProcessingComponents(parent, "Patient Relation", this).selectItem(patientRelationValue);
        return UnifiedPageFactory.getPriorVaccineRelatedAdverseEventFullViewEditPage();
    }


    @Override
    public IPriorVaccineRelatedAdverseEventFullViewEdit setProductNameAsReported(String prodNameRepoValue) {
        fullViewEditComponent.setValueToInputField(ProductFields.PRODUCT_NAME_AS_REPORTED_EN.getLabel(), prodNameRepoValue);
        return UnifiedPageFactory.getPriorVaccineRelatedAdverseEventFullViewEditPage();
    }

    @Override
    public IPriorVaccineRelatedAdverseEventFullViewEdit checkProductNameFieldDisabled() {
        getCaseProcessingComponents(parent, this).verifyFieldDisabled(parent, "Product Name");
        return UnifiedPageFactory.getPriorVaccineRelatedAdverseEventFullViewEditPage();
    }

    @Override
    public IPriorVaccineRelatedAdverseEventFullViewEdit checkGenericNameFieldDisabled() {
        getCaseProcessingComponents(parent, this).verifyFieldDisabled(parent, "Generic Name");
        return UnifiedPageFactory.getPriorVaccineRelatedAdverseEventFullViewEditPage();
    }

    @Override
    public IPriorVaccineRelatedAdverseEventFullViewEdit selectNumberOfDoses(String numDoseValue) {
        getCaseProcessingComponents(parent, this).selectItem(parent, "Number of Doses", numDoseValue);
        return UnifiedPageFactory.getPriorVaccineRelatedAdverseEventFullViewEditPage();
    }

    @Override
    public IPriorVaccineRelatedAdverseEventFullViewEdit selectAgeIntervalAtVaccination(String ageIntAtVacValue) {
        getCaseProcessingComponents(parent, this).selectItem(parent, "Age Interval at Vaccination", ageIntAtVacValue);
        return UnifiedPageFactory.getPriorVaccineRelatedAdverseEventFullViewEditPage();
    }


    @Override
    public IPriorVaccineRelatedAdverseEventFullViewEdit setAEAsReported(String aeAsRepoValue) {
        aeAsRepo.shouldBe(Condition.visible, Duration.ofSeconds(3)).setValue(aeAsRepoValue);
        return UnifiedPageFactory.getPriorVaccineRelatedAdverseEventFullViewEditPage();
    }

    @Override
    public IPriorVaccineRelatedAdverseEventFullViewEdit checkAEMedDRALLTFieldDisabled() {
        getCaseProcessingComponents(parent, this).verifyFieldDisabled(parent, "AE - MedDRA LLT");
        return UnifiedPageFactory.getPriorVaccineRelatedAdverseEventFullViewEditPage();
    }

    @Override
    public IPriorVaccineRelatedAdverseEventFullViewEdit checkAEMedDRAPTFieldDisabled() {
        getCaseProcessingComponents(parent, this).verifyFieldDisabled(parent, "AE - MedDRA PT");
        return UnifiedPageFactory.getPriorVaccineRelatedAdverseEventFullViewEditPage();
    }

    @Override
    public IMeddraBrowserSectionOverlay clickOnMedDraLauncher() {
        medDRASearchButton.shouldBe(visible).click(ClickOptions.usingJavaScript());
        return UnifiedPageFactory.getMeddraBrowserSectionOverlay();
    }

    @Override
    public IPriorVaccineRelatedAdverseEventFullViewEdit setAEAsReportedNewEdit(String aeAsRepoValue) {
        fullViewEditComponent.setValueToInputField(LocalizationUtils.translate(PatientPriorVaccineFields.AE_AS_REPORTED_JA.getLabel()), aeAsRepoValue);
        return UnifiedPageFactory.getPriorVaccineRelatedAdverseEventFullViewEditPage();
    }

    @Override
    public ICPJDrugBrowserOverlay clickJDrugBrowserIcon() {
        jdrugBrowserIcon.shouldBe(enabled, TimeUtils.TIMEOUT_XXL).click(ClickOptions.usingJavaScript());
        return UnifiedPageFactory.getJDrugBrowserOverlay();
    }

    @Override
    public IProductSectionOverlay setValueAndPressEnterProductNameAsReported(String productNameAsReported) {
        fullViewEditComponent.setValueToInputFieldAndPressEnter(ProductFields.PRODUCT_NAME_AS_REPORTED_EN.getLabel(), productNameAsReported);
        return UnifiedPageFactory.getProductSectionOverlay();
    }

    @Override
    public IPriorVaccineRelatedAdverseEventFullViewEdit setAEAsReportedAndPressEnter(String aeAsRepoValue) {
        fullViewEditComponent.setValueToInputFieldAndPressEnter(LocalizationUtils.translate(PatientPriorVaccineFields.AE_AS_REPORTED_JA.getLabel()), aeAsRepoValue);
        return UnifiedPageFactory.getPriorVaccineRelatedAdverseEventFullViewEditPage();
    }

    @Override
    public IPriorVaccineRelatedAdverseEventFullViewEdit verifyEncodedSuccessfullyMessageAndClickClose() {
        Assert.assertTrue(fullViewEditComponent.checkIfEncodedSuccessfullyMessageExist());
        fullViewEditComponent.clickButton(UIStrings.CLOSE);
        return UnifiedPageFactory.getPriorVaccineRelatedAdverseEventFullViewEditPage();
    }

    @Override
    public IPriorVaccineRelatedAdverseEventFullViewEdit verifyAeAsReported(String aeAsReported) {
        TimeUtils.tryWaitUntil(() -> aeAsReported.equals(fullViewEditComponent.getFieldInputText(LocalizationUtils.translate(PatientPriorVaccineFields.AE_AS_REPORTED_JA.getLabel()))));
        Assert.assertEquals(fullViewEditComponent.getFieldInputText(LocalizationUtils.translate(PatientPriorVaccineFields.AE_AS_REPORTED_JA.getLabel())), aeAsReported);
        return UnifiedPageFactory.getPriorVaccineRelatedAdverseEventFullViewEditPage();
    }

    @Override
    public IPriorVaccineRelatedAdverseEventFullViewEdit verifyAEMedDraLLT(String medDraLLT) {
        TimeUtils.tryWaitUntil(() -> medDraLLT.equals(fullViewEditComponent.getFieldMedDraText(LocalizationUtils.translate(UIStrings.AE_MEDDRA_LLT))));
        Assert.assertEquals(fullViewEditComponent.getFieldMedDraText(LocalizationUtils.translate(UIStrings.AE_MEDDRA_LLT)), medDraLLT);
        return UnifiedPageFactory.getPriorVaccineRelatedAdverseEventFullViewEditPage();
    }

    @Override
    public IPriorVaccineRelatedAdverseEventFullViewEdit verifyAEMeDdraPT(String medDraPT) {
        TimeUtils.tryWaitUntil(() -> medDraPT.equals(fullViewEditComponent.getFieldMedDraText(LocalizationUtils.translate(UIStrings.AE_MEDDRA_PT))));
        Assert.assertEquals(fullViewEditComponent.getFieldMedDraText(LocalizationUtils.translate(UIStrings.AE_MEDDRA_PT)), medDraPT);
        return UnifiedPageFactory.getPriorVaccineRelatedAdverseEventFullViewEditPage();
    }
}
