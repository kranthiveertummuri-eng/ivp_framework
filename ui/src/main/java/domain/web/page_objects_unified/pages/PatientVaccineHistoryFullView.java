package domain.web.page_objects_unified.pages;

import com.codeborne.selenide.SelenideElement;
import data.constans.UIStrings;
import domain.web.pageobjects.components.FullViewComponent;
import org.testng.Assert;
import utils.LocalizationUtils;

import static com.codeborne.selenide.Selenide.$x;
import static domain.web.page_objects_unified.pages.UnifiedPageFactory.getCaseProcessingComponents;
import static utils.LocalizationUtils.translate;

public class PatientVaccineHistoryFullView implements IPatientVaccineHistoryFullView {
    private final SelenideElement parent = $x("//p[contains(@id,'CSR_Patient_Vaccine_Hist__c')]");
    private FullViewComponent fullViewComponent = new FullViewComponent(parent);


    @Override
    public IPatientVaccineHistoryFullView verifyVaccinationDate(String VaccDate) {
        getCaseProcessingComponents(parent, this).verifyTextInFullView(parent, "Vaccination Date", VaccDate);
        return UnifiedPageFactory.getPatientVaccineHistoryFullView();
    }

    @Override
    public IPatientVaccineHistoryFullView verifyRouteofAdministration(String routeofAdm) {
        getCaseProcessingComponents(parent, this).verifyTextInFullView(parent, "Route of Administration", routeofAdm);
        return UnifiedPageFactory.getPatientVaccineHistoryFullView();
    }

    @Override
    public IPatientVaccineHistoryFullView verifyProductNameasRepo(String prodNameasRepo) {
        getCaseProcessingComponents(parent, this).verifyTextInFullView(parent, "Product Name as Reported", prodNameasRepo);
        return UnifiedPageFactory.getPatientVaccineHistoryFullView();
    }

    @Override
    public IPatientVaccineHistoryFullView verifyProductName(String prodName) {
        getCaseProcessingComponents(parent, this).verifyTextInFullView(parent, translate("Product Name"), prodName);
        return UnifiedPageFactory.getPatientVaccineHistoryFullView();
    }

    @Override
    public IPatientVaccineHistoryFullView verifyGenericName(String genName) {
        getCaseProcessingComponents(parent, this).verifyTextInFullView(parent, translate("Generic Name"), genName);
        return UnifiedPageFactory.getPatientVaccineHistoryFullView();
    }

    @Override
    public IPatientVaccineHistoryFullView verifyVaccinationSite(String vaccSite) {
        getCaseProcessingComponents(parent, this).verifyTextInFullView(parent, "Vaccination Site", vaccSite);
        return UnifiedPageFactory.getPatientVaccineHistoryFullView();
    }

    @Override
    public IPatientVaccineHistoryFullView verifyNumberofDose(String numDose) {
        getCaseProcessingComponents(parent, this).verifyTextInFullView(parent, "Number of Doses", numDose);
        return UnifiedPageFactory.getPatientVaccineHistoryFullView();
    }

    @Override
    public IPatientVaccineHistoryFullView verifyManufacturer(String Manufacturer) {
        getCaseProcessingComponents(parent, this).verifyTextInFullView(parent, "Manufacturer", Manufacturer);
        return UnifiedPageFactory.getPatientVaccineHistoryFullView();
    }

    @Override
    public IPatientVaccineHistoryFullView verifyBatchLotId(String BatchLotId) {
        getCaseProcessingComponents(parent, this).verifyTextInFullView(parent, "Batch Lot Id", BatchLotId);
        return UnifiedPageFactory.getPatientVaccineHistoryFullView();
    }

    @Override
    public IPatientVaccineHistoryFullView verifyValueForNFField(String label, String value) {
        Assert.assertEquals(fullViewComponent.getFieldText( LocalizationUtils.translate(label).concat(UIStrings.NULL_FLAVOR_PREFIX)),
                LocalizationUtils.translate(value));
                return UnifiedPageFactory.getPatientVaccineHistoryFullView();
    }
    @Override
    public IPatientVaccineHistoryFullView verifyIncludeInBlock14(String IncludeInBlock14) {
        getCaseProcessingComponents(parent, this).verifyCheckboxSelected(IncludeInBlock14);
        return UnifiedPageFactory.getPatientVaccineHistoryFullView();
    }

    @Override
    public IPatientVaccineHistoryFullView verifyMPIDLabel(String label) {
        fullViewComponent.checkIfFieldExists(label);
        return UnifiedPageFactory.getPatientVaccineHistoryFullView();
    }

    @Override
    public IPatientVaccineHistoryFullView verifyLabelVaccineGivenWithinFourWeeks(String label) {
        fullViewComponent.checkIfFieldExists(label);
        return UnifiedPageFactory.getPatientVaccineHistoryFullView();
    }

    @Override
    public IPatientVaccineHistoryFullView verifyMPIDVersionLabel(String label) {
        fullViewComponent.checkIfFieldExists(label);
        return UnifiedPageFactory.getPatientVaccineHistoryFullView();
    }


}
