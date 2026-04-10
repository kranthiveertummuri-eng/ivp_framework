package domain.web.page_objects_unified.pages;

import com.codeborne.selenide.Condition;
import com.codeborne.selenide.SelenideElement;

import java.time.Duration;

import static com.codeborne.selenide.Condition.text;
import static com.codeborne.selenide.Selenide.$x;
import static domain.web.page_objects_unified.pages.UnifiedPageFactory.getCaseProcessingComponents;

public class VaccineHistoryFullViewEdit implements IVaccineHistoryFullViewEdit {


    private final SelenideElement parent = $x("//section[contains(@class,'tabContent active')]");

    private final SelenideElement prodNameRepo = parent.$$("label").findBy(text("Product Name as Reported")).parent().$x(".//input");
    private final SelenideElement vacDate = parent.$$("label").findBy(text("Vaccination Date")).parent().$x(".//input");
    private final SelenideElement manufact = parent.$$("label").findBy(text("Manufacturer")).parent().$x(".//textarea");
    private final SelenideElement batchLot = parent.$$("label").findBy(text("Batch Lot Id")).parent().$x(".//input");

    @Override
    public IVaccineHistoryFullViewEdit setVaccinationDate(String vacDateValue) {
        vacDate.shouldBe(Condition.visible, Duration.ofSeconds(3)).setValue(vacDateValue);
        return UnifiedPageFactory.getVaccineHistoryFullViewEditPage();
    }

    @Override
    public IVaccineHistoryFullViewEdit selectRouteOfAdministration(String routeAdminValue) {
        getCaseProcessingComponents(parent, this).selectItem(parent, "Route of Administration", routeAdminValue);
        return UnifiedPageFactory.getVaccineHistoryFullViewEditPage();
    }

    @Override
    public IVaccineHistoryFullViewEdit setProductNameAsReported(String prodNameRepoValue) {
        prodNameRepo.shouldBe(Condition.visible, Duration.ofSeconds(3)).setValue(prodNameRepoValue);
        return UnifiedPageFactory.getVaccineHistoryFullViewEditPage();
    }

    @Override
    public IVaccineHistoryFullViewEdit checkProductNameFieldDisabled() {
        getCaseProcessingComponents(parent, this).verifyFieldDisabled(parent, "Product Name");
        return UnifiedPageFactory.getVaccineHistoryFullViewEditPage();
    }

    @Override
    public IVaccineHistoryFullViewEdit checkGenericNameFieldDisabled() {
        getCaseProcessingComponents(parent, this).verifyFieldDisabled(parent, "Generic Name");
        return UnifiedPageFactory.getVaccineHistoryFullViewEditPage();
    }

    @Override
    public IVaccineHistoryFullViewEdit selectVaccinationSite(String vacSiteValue) {
        getCaseProcessingComponents(parent, this).selectItem(parent, "Vaccination Site", vacSiteValue);
        return UnifiedPageFactory.getVaccineHistoryFullViewEditPage();
    }

    @Override
    public IVaccineHistoryFullViewEdit selectNumberOfDoses(String numDoseValue) {
        getCaseProcessingComponents(parent, this).selectItem(parent, "Number of Doses", numDoseValue);
        return UnifiedPageFactory.getVaccineHistoryFullViewEditPage();
    }

    @Override
    public IVaccineHistoryFullViewEdit setManufacturer(String manufactValue) {
        manufact.shouldBe(Condition.visible, Duration.ofSeconds(3)).setValue(manufactValue);
        return UnifiedPageFactory.getVaccineHistoryFullViewEditPage();
    }

    @Override
    public IVaccineHistoryFullViewEdit setBatchLotId(String batchLotValue) {
        batchLot.shouldBe(Condition.visible, Duration.ofSeconds(3)).setValue(batchLotValue);
        return UnifiedPageFactory.getVaccineHistoryFullViewEditPage();
    }

    @Override
    public IVaccineHistoryFullViewEdit selectIncludeInBlock14CB(String inclBlock14CB) {
        getCaseProcessingComponents(parent, this).selectDeselectCheckbox(parent, "Include In Block 14", inclBlock14CB);
        return UnifiedPageFactory.getVaccineHistoryFullViewEditPage();
    }

}
