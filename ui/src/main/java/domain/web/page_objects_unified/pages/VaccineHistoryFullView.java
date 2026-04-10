package domain.web.page_objects_unified.pages;

import com.codeborne.selenide.SelenideElement;

import static com.codeborne.selenide.Selenide.$x;
import static domain.web.page_objects_unified.pages.UnifiedPageFactory.getCaseProcessingComponents;

public class VaccineHistoryFullView implements IVaccineHistoryFullView {

    private final SelenideElement parent = $x("//section[contains(@class,'tabContent active')]");


    @Override
    public IVaccineHistoryFullView verifyVaccinationDate(String vacDateValue) {
        getCaseProcessingComponents(parent, this).verifyTextInFullView(parent, "Vaccination Date", vacDateValue);
        return UnifiedPageFactory.getVaccineHistoryFullViewPage();
    }

    @Override
    public IVaccineHistoryFullView verifyRouteOfAdministration(String routeAdminValue) {
        getCaseProcessingComponents(parent, this).verifyTextInFullView(parent, "Route of Administration", routeAdminValue);
        return UnifiedPageFactory.getVaccineHistoryFullViewPage();
    }

    @Override
    public IVaccineHistoryFullView verifyProductNameAsReported(String prodNameRepoValue) {
        getCaseProcessingComponents(parent, this).verifyTextInFullView(parent, "Product Name as Reported", prodNameRepoValue);
        return UnifiedPageFactory.getVaccineHistoryFullViewPage();
    }

    @Override
    public IVaccineHistoryFullView verifyProductName(String prodNameValue) {
        getCaseProcessingComponents(parent, this).verifyTextInFullView(parent, "Product Name", prodNameValue);
        return UnifiedPageFactory.getVaccineHistoryFullViewPage();
    }

    @Override
    public IVaccineHistoryFullView verifyGenericName(String genericNameValue) {
        getCaseProcessingComponents(parent, this).verifyTextInFullView(parent, "Generic Name", genericNameValue);
        return UnifiedPageFactory.getVaccineHistoryFullViewPage();
    }

    @Override
    public IVaccineHistoryFullView verifyVaccinationSite(String vacSiteValue) {
        getCaseProcessingComponents(parent, this).verifyTextInFullView(parent, "Vaccination Site", vacSiteValue);
        return UnifiedPageFactory.getVaccineHistoryFullViewPage();
    }

    @Override
    public IVaccineHistoryFullView verifyNumberOfDoses(String numDoseValue) {
        getCaseProcessingComponents(parent, this).verifyTextInFullView(parent, "Number of Doses", numDoseValue);
        return UnifiedPageFactory.getVaccineHistoryFullViewPage();
    }

    @Override
    public IVaccineHistoryFullView verifyManufacturer(String manufactValue) {
        getCaseProcessingComponents(parent, this).verifyTextInFullView(parent, "Manufacturer", manufactValue);
        return UnifiedPageFactory.getVaccineHistoryFullViewPage();
    }

    @Override
    public IVaccineHistoryFullView verifyBatchLotId(String batchLotValue) {
        getCaseProcessingComponents(parent, this).verifyTextInFullView(parent, "Batch Lot Id", batchLotValue);
        return UnifiedPageFactory.getVaccineHistoryFullViewPage();
    }

    @Override
    public IVaccineHistoryFullView verifyIncludeInBlock14CB(String inclBlock14CB) {
        getCaseProcessingComponents(parent, this).verifySelectDeselectCheckbox(parent, "Include In Block 14", inclBlock14CB);
        return UnifiedPageFactory.getVaccineHistoryFullViewPage();
    }


}
