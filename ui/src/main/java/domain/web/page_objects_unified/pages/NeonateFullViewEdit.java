package domain.web.page_objects_unified.pages;

import com.codeborne.selenide.Condition;
import com.codeborne.selenide.SelenideElement;

import java.time.Duration;

import static com.codeborne.selenide.Condition.text;
import static com.codeborne.selenide.Selenide.$x;
import static domain.web.page_objects_unified.pages.UnifiedPageFactory.getCaseProcessingComponents;

public class NeonateFullViewEdit implements INeonateFullViewEdit {


    private final SelenideElement parent = $x("//section[contains(@class,'tabContent active')]");

    private final SelenideElement neoNumber = parent.$$("label").findBy(text("Neonate Number")).parent().$x(".//input");
    private final SelenideElement deliveryDt = parent.$$("label").findBy(text("Delivery Date")).parent().$x(".//input");
    private final SelenideElement apgar1Ele = parent.$$("label").findBy(text("APGAR Score 1 min")).parent().$x(".//input");
    private final SelenideElement apgar5Ele = parent.$$("label").findBy(text("APGAR Score 5 min")).parent().$x(".//input");
    private final SelenideElement apgar10Ele = parent.$$("label").findBy(text("APGAR Score 10 min")).parent().$x(".//input");

    private final SelenideElement deliveryNote = parent.$$("label").findBy(text("Comments")).parent().$x(".//textarea[contains(@name, 'Delivery_Note_EN')]");


    @Override
    public INeonateFullViewEdit setNeonateNumber(String neonateNumberValue) {
        neoNumber.shouldBe(Condition.visible, Duration.ofSeconds(3)).setValue(neonateNumberValue);
        return UnifiedPageFactory.getNeonateFullViewEditPage();
    }

    @Override
    public INeonateFullViewEdit setDeliveryDate(String deliveryDateValue) {
        deliveryDt.shouldBe(Condition.visible, Duration.ofSeconds(3)).setValue(deliveryDateValue);
        return UnifiedPageFactory.getNeonateFullViewEditPage();
    }

    @Override
    public INeonateFullViewEdit selectBirthType(String birthTypeValue) {
        getCaseProcessingComponents(parent, this).selectItem(parent, "Birth Type", birthTypeValue);
        return UnifiedPageFactory.getNeonateFullViewEditPage();
    }

    @Override
    public INeonateFullViewEdit selectDeliveryType(String deliveryTypeValue) {
        getCaseProcessingComponents(parent, this).selectItem(parent, "Delivery Type", deliveryTypeValue);
        return UnifiedPageFactory.getNeonateFullViewEditPage();
    }

    @Override
    public INeonateFullViewEdit selectFetalOutcome(String fetalOutcomeValue) {
        getCaseProcessingComponents(parent, this).selectItem(parent, "Fetal Outcome", fetalOutcomeValue);
        return UnifiedPageFactory.getNeonateFullViewEditPage();
    }

    @Override
    public INeonateFullViewEdit selectGender(String genderValue) {
        getCaseProcessingComponents(parent, this).selectItem(parent, "Gender", genderValue);
        return UnifiedPageFactory.getNeonateFullViewEditPage();
    }

    @Override
    public INeonateFullViewEdit setWeight(String weight, String weightUnit) {
        getCaseProcessingComponents(parent, this).selectItem(parent, "Weight", weight, weightUnit);
        return UnifiedPageFactory.getNeonateFullViewEditPage();
    }

    @Override
    public INeonateFullViewEdit setAPGARScore1(String apgarScore1Value) {
        apgar1Ele.shouldBe(Condition.visible, Duration.ofSeconds(3)).setValue(apgarScore1Value);
        return UnifiedPageFactory.getNeonateFullViewEditPage();
    }

    @Override
    public INeonateFullViewEdit setAPGARScore5(String apgarScore5Value) {
        apgar5Ele.shouldBe(Condition.visible, Duration.ofSeconds(3)).setValue(apgarScore5Value);
        return UnifiedPageFactory.getNeonateFullViewEditPage();
    }

    @Override
    public INeonateFullViewEdit setAPGARScore10(String apgarScore10Value) {
        apgar10Ele.shouldBe(Condition.visible, Duration.ofSeconds(3)).setValue(apgarScore10Value);
        return UnifiedPageFactory.getNeonateFullViewEditPage();
    }

    @Override
    public INeonateFullViewEdit setDeliveryNotes(String deliveryNotesValue) {
        deliveryNote.shouldBe(Condition.visible, Duration.ofSeconds(3)).setValue(deliveryNotesValue);
        return UnifiedPageFactory.getNeonateFullViewEditPage();
    }


}
