package domain.web.page_objects_unified.pages;

import com.codeborne.selenide.SelenideElement;
import data.constans.UIStrings;
import domain.web.pageobjects.components.FullViewComponent;
import org.testng.Assert;
import utils.LocalizationUtils;

import static db.labels.UiSheetLabelsFromSnowflake_A_C.CITY__EVENT__HOSPITALIZATION;
import static db.labels.UiSheetLabelsFromSnowflake_D_L.*;
import static db.labels.UiSheetLabelsFromSnowflake_M_Z.STATE_OR_PROVINCE__EVENT__HOSPITALIZATION;
import static domain.web.page_objects_unified.pages.UnifiedPageFactory.getCaseProcessingComponents;
import static domain.web.pageobjects.components.salesforce.GlobalHeader.ACTIVE_WINDOW_PARENT;

public class HospitalizationFullview implements IHospitalizationFullView {

    private final SelenideElement parent = ACTIVE_WINDOW_PARENT;
    private FullViewComponent fullViewComponent = new FullViewComponent(parent);

    @Override
    public IHospitalizationFullView verifyCityNFValue(String value) {
        Assert.assertEquals(fullViewComponent.getFieldText(LocalizationUtils.translate(CITY__EVENT__HOSPITALIZATION.getLocalizedLabel().concat(UIStrings.NULL_FLAVOR_PREFIX))), value);
        return UnifiedPageFactory.getHospitalizationFullview();
    }

 @Override
    public IHospitalizationFullView verifyStateProvinceNFValue(String value) {
        Assert.assertEquals(fullViewComponent.getFieldText(LocalizationUtils.translate(STATE_OR_PROVINCE__EVENT__HOSPITALIZATION.getLocalizedLabel()).concat(UIStrings.NULL_FLAVOR_PREFIX)), value);
        return UnifiedPageFactory.getHospitalizationFullview();
    }

 @Override
    public IHospitalizationFullView verifyHospitalizationDurationNFValue(String value) {
        Assert.assertEquals(fullViewComponent.getFieldText(LocalizationUtils.translate(HOSPITALIZATION_DURATION__EVENT__HOSPITALIZATION.getLocalizedLabel()).concat(UIStrings.NULL_FLAVOR_PREFIX)), value);
        return UnifiedPageFactory.getHospitalizationFullview();
    }

 @Override
    public IHospitalizationFullView verifyHospitalNameNFValue(String value) {
        Assert.assertEquals(fullViewComponent.getFieldText(LocalizationUtils.translate(HOSPITAL_NAME__EVENT__HOSPITALIZATION.getLocalizedLabel()).concat(UIStrings.NULL_FLAVOR_PREFIX)), value);
        return UnifiedPageFactory.getHospitalizationFullview();
    }




    @Override
    public IHospitalizationFullView verifyHosName(String HosName) {
        getCaseProcessingComponents(parent, this).verifyTextInFullView(parent, "Hospital Name", HosName);
        return UnifiedPageFactory.getHospitalizationFullview();
    }

    @Override
    public IHospitalizationFullView verifyCity(String city) {
        getCaseProcessingComponents(parent, this).verifyTextInFullView(parent, "City", city);
        return UnifiedPageFactory.getHospitalizationFullview();
    }

    @Override
    public IHospitalizationFullView verifyCountry(String country) {
        getCaseProcessingComponents(parent, this).verifyTextInFullView(parent, "Country", country);
        return UnifiedPageFactory.getHospitalizationFullview();
    }

    @Override
    public IHospitalizationFullView verifyStateProvince(String State) {
        getCaseProcessingComponents(parent, this).verifyTextInFullView(parent, "State or Province", State);
        return UnifiedPageFactory.getHospitalizationFullview();
    }

    @Override
    public IHospitalizationFullView verifyHospitalizationStartDate(String StartDate) {
        getCaseProcessingComponents(parent, this).verifyTextInFullView(parent, "Hospitalization Start Date", StartDate);
        return UnifiedPageFactory.getHospitalizationFullview();
    }

    @Override
    public IHospitalizationFullView verifyHospitalizationEndDate(String EndDate) {
        getCaseProcessingComponents(parent, this).verifyTextInFullView(parent, "Hospitalization End Date", EndDate);
        return UnifiedPageFactory.getHospitalizationFullview();
    }

    @Override
    public IHospitalizationFullView verifyHospitalizationOngoing(String Ongoing) {
        getCaseProcessingComponents(parent, this).verifyTextInFullView(parent, "Hospitalization Ongoing", Ongoing);
        return UnifiedPageFactory.getHospitalizationFullview();
    }

    @Override
    public IHospitalizationFullView verifyHospitalizationDuration(String Duration) {
        getCaseProcessingComponents(parent, this).verifyTextInFullView(parent, "Hospitalization Duration", Duration);
        return UnifiedPageFactory.getHospitalizationFullview();
    }

    @Override
    public IHospitalizationFullView verifyHospitalizationunit(String unit) {
        getCaseProcessingComponents(parent, this).verifyTextInFullView(parent, "Unit", unit);
        return UnifiedPageFactory.getHospitalizationFullview();
    }

}
