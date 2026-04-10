package domain.web.page_objects_unified.pages;

import com.codeborne.selenide.SelenideElement;

import static com.codeborne.selenide.Selenide.$x;
import static domain.web.page_objects_unified.pages.UnifiedPageFactory.getCaseProcessingComponents;

public class NeonateFullView implements INeonateFullView {
    private final SelenideElement parent = $x("//section[contains(@class,'tabContent active')]");


    @Override
    public INeonateFullView verifyNeonateNumber(String neonateNumberValue) {
        getCaseProcessingComponents(parent, this).verifyTextInFullView(parent, "Neonate Number", neonateNumberValue);
        return UnifiedPageFactory.getNeonateFullViewPage();
    }

    @Override
    public INeonateFullView verifyDeliveryDate(String deliveryDateValue) {
        getCaseProcessingComponents(parent, this).verifyTextInFullView(parent, "Delivery Date", deliveryDateValue);
        return UnifiedPageFactory.getNeonateFullViewPage();
    }

    @Override
    public INeonateFullView verifyBirthType(String birthTypeValue) {
        getCaseProcessingComponents(parent, this).verifyTextInFullView(parent, "Birth Type", birthTypeValue);
        return UnifiedPageFactory.getNeonateFullViewPage();
    }

    @Override
    public INeonateFullView verifyDeliveryType(String deliveryTypeValue) {
        getCaseProcessingComponents(parent, this).verifyTextInFullView(parent, "Delivery Type", deliveryTypeValue);
        return UnifiedPageFactory.getNeonateFullViewPage();
    }

    @Override
    public INeonateFullView verifyFetalOutcome(String fetalOutcomeValue) {
        getCaseProcessingComponents(parent, this).verifyTextInFullView(parent, "Fetal Outcome", fetalOutcomeValue);
        return UnifiedPageFactory.getNeonateFullViewPage();
    }

    @Override
    public INeonateFullView verifyGender(String genderValue) {
        getCaseProcessingComponents(parent, this).verifyTextInFullView(parent, "Gender", genderValue);
        return UnifiedPageFactory.getNeonateFullViewPage();
    }

    @Override
    public INeonateFullView verifyWeight(String weight, String weightUnit) {
        getCaseProcessingComponents(parent, this).verifyComboUnitInFullView(parent, "Weight", weight, weightUnit);
        return UnifiedPageFactory.getNeonateFullViewPage();
    }

    @Override
    public INeonateFullView verifyAPGARScore1(String apgarScore1Value) {
        getCaseProcessingComponents(parent, this).verifyTextInFullView(parent, "APGAR Score 1 min", apgarScore1Value);
        return UnifiedPageFactory.getNeonateFullViewPage();
    }

    @Override
    public INeonateFullView verifyAPGARScore5(String apgarScore5Value) {
        getCaseProcessingComponents(parent, this).verifyTextInFullView(parent, "APGAR Score 5 min", apgarScore5Value);
        return UnifiedPageFactory.getNeonateFullViewPage();
    }

    @Override
    public INeonateFullView verifyAPGARScore10(String apgarScore10Value) {
        getCaseProcessingComponents(parent, this).verifyTextInFullView(parent, "APGAR Score 10 min", apgarScore10Value);
        return UnifiedPageFactory.getNeonateFullViewPage();
    }

    @Override
    public INeonateFullView verifyDeliveryNotes(String deliveryNotesValue) {
        getCaseProcessingComponents(parent, this).verifyTextInFullView(parent, "Delivery Notes", deliveryNotesValue);
        return UnifiedPageFactory.getNeonateFullViewPage();
    }
}
