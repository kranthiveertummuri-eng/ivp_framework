package domain.web.page_objects_unified.pages;

import com.codeborne.selenide.ClickOptions;
import com.codeborne.selenide.Condition;
import com.codeborne.selenide.SelenideElement;
import data.constans.UIStrings;
import data.sobjectfields.ProductFields;
import domain.web.page_objects_unified.overlays.ICPJDrugBrowserOverlay;
import domain.web.pageobjects.components.FullViewEditComponent;
import domain.web.pageobjects.overlays.IntakeForm.IProductSectionOverlay;
import org.testng.Assert;
import utils.LocalizationUtils;
import utils.TimeUtils;

import java.time.Duration;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

import static com.codeborne.selenide.Condition.*;
import static domain.web.page_objects_unified.pages.UnifiedPageFactory.getCaseProcessingComponents;
import static domain.web.pageobjects.components.salesforce.GlobalHeader.ACTIVE_WINDOW_PARENT;
import static utils.JavaScriptFunction.jsClick;


public class PatientVaccineHistoryFullViewEdit implements IPatientVaccineHistoryFullViewEdit {

    private SelenideElement pageParent = ACTIVE_WINDOW_PARENT;


    private final SelenideElement vaccdate = pageParent.$$("div").findBy(text("Vaccination Date")).$x(".//input");
    private final SelenideElement batchLotID = pageParent.$$("div").findBy(text("Batch Lot Id")).$x(".//input");
    private final SelenideElement manufacturer = pageParent.$$("div").findBy(text("Manufacturer")).$x(".//input");

    private FullViewEditComponent fullViewEditComponent = new FullViewEditComponent(pageParent);
    private SelenideElement jdrugBrowserIcon = pageParent.$x(".//button[@title='" + LocalizationUtils.translate("JDrug Browser") + "']");

    @Override
    public IPatientVaccineHistoryFullViewEdit setAge(String vaccDate) {
        vaccdate.shouldBe(Condition.visible, Duration.ofSeconds(3)).setValue(vaccDate);
        return UnifiedPageFactory.getPatientVaccineHistoryFullViewEdit();
    }

    @Override
    public IPatientVaccineHistoryFullViewEdit setbatchLotID(String batchlotid) {
        batchLotID.shouldBe(Condition.visible, Duration.ofSeconds(3)).setValue(batchlotid);
        return UnifiedPageFactory.getPatientVaccineHistoryFullViewEdit();
    }

    @Override
    public IPatientVaccineHistoryFullViewEdit setManufacturer(String manufact) {
        manufacturer.shouldBe(Condition.visible, Duration.ofSeconds(3)).setValue(manufact);
        return UnifiedPageFactory.getPatientVaccineHistoryFullViewEdit();
    }

    @Override
    public IPatientVaccineHistoryFullViewEdit selectRouteofAdministration(String routeofAdm) {
        getCaseProcessingComponents(pageParent, this).selectItem(pageParent, "Route of Administration", routeofAdm);
        return UnifiedPageFactory.getPatientVaccineHistoryFullViewEdit();
    }

    @Override
    public IPatientVaccineHistoryFullViewEdit selectVaccinationSite(String VaccinatioSite) {
        getCaseProcessingComponents(pageParent, this).selectItem(pageParent, "Vaccination Site", VaccinatioSite);
        return UnifiedPageFactory.getPatientVaccineHistoryFullViewEdit();
    }



    @Override
    public IPatientVaccineHistoryFullViewEdit verifyAndSelectNFValues(String label, List<String> nfValues, String nfValue) {

        label = LocalizationUtils.translate(label);
        nfValues = nfValues.stream().map(value-> LocalizationUtils.translate(value)).collect(Collectors.toList());

        ACTIVE_WINDOW_PARENT.$x(".//div[contains(@class, 'IVPBASENullFlavor') or contains(@class, 'IVPBASEPartialDate') or @role = 'combobox'][.//text() = '"+label+"']//input[@type = 'checkbox']")
                .shouldBe(exist,TimeUtils.TIMEOUT_XL)
                .execute(jsClick());
        List<String> actual = new ArrayList<>();
            actual = fullViewEditComponent.getPickListValues(label.concat(UIStrings.NULL_FLAVOR_PREFIX));
            Assert.assertEquals(actual, nfValues);
            fullViewEditComponent.setValueToComboBoxField(label.concat(UIStrings.NULL_FLAVOR_PREFIX), nfValue);

        return UnifiedPageFactory.getPatientVaccineHistoryFullViewEdit();
    }


    @Override
    public IPatientVaccineHistoryFullViewEdit verifyMPIDLabel(String label) {
        fullViewEditComponent.checkIfFieldIsVisible(label);
        return UnifiedPageFactory.getPatientVaccineHistoryFullViewEdit();
    }

    @Override
    public IPatientVaccineHistoryFullViewEdit verifyLabelVaccineGivenWithinFourWeeks(String label) {
        fullViewEditComponent.checkIfFieldIsVisible(label);
        return UnifiedPageFactory.getPatientVaccineHistoryFullViewEdit();
    }

    @Override
    public IPatientVaccineHistoryFullViewEdit verifyMPIDVersionLabel(String label) {
        fullViewEditComponent.checkIfFieldIsVisible(label);
        return UnifiedPageFactory.getPatientVaccineHistoryFullViewEdit();
    }

    @Override
    public ICaseDetails clickSave() {
        fullViewEditComponent.clickOnSaveButton();
        return UnifiedPageFactory.getCaseDetailsPage();
    }

    @Override
    public IPatientVaccineHistoryFullViewEdit selectNumberofDoses(String NumberofDoses) {
        getCaseProcessingComponents(pageParent, this).selectItem(pageParent, "Number of Doses", NumberofDoses);
        return UnifiedPageFactory.getPatientVaccineHistoryFullViewEdit();
    }

    @Override
    public IPatientVaccineHistoryFullViewEdit setProductNameAsReported(String prodNameRepoValue) {
        fullViewEditComponent.setValueToInputField(ProductFields.PRODUCT_NAME_AS_REPORTED_EN.getLabel(), prodNameRepoValue);
        return UnifiedPageFactory.getPatientVaccineHistoryFullViewEdit();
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
}
