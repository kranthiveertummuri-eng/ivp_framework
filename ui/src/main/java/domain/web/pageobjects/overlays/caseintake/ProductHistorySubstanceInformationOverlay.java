package domain.web.pageobjects.overlays.caseintake;

import com.codeborne.selenide.SelenideElement;
import data.constans.UIStrings;
import domain.web.page_objects_unified.pages.UnifiedPageFactory;
import utils.LocalizationUtils;
import utils.TimeUtils;

import java.time.Duration;

import static com.codeborne.selenide.Condition.*;
import static com.codeborne.selenide.Selenide.$$x;
import static com.codeborne.selenide.Selenide.$x;
import static utils.JavaScriptFunction.jsClick;
import static utils.JavaScriptFunction.waitForHTML;

public class ProductHistorySubstanceInformationOverlay implements IProductHistorySubstanceInformationOverlay {
    SelenideElement parent = $$x(".//h1").find(ownText("Substance Information")).closest(".slds-modal__container"),
            strength = parent.$x(".//label[text()='"+ UIStrings.STRENGTH +"']").parent().$x(".//input"),
            strengthUnit = parent.$x(".//button[contains(@name, 'Strength_Unit')]"),
            substance_TermID_Version = parent.$x(".//label[text()='"+ UIStrings.SUBSTANCE_TERMID_VERSION +"']").parent().$x(".//input"),
            substance_TermID = parent.$x(".//label[text()='"+ UIStrings.SUBSTANCE_TERMID +"']").parent().$x(".//input"),
            saveButton = $x("//div[contains(@class,'modal-body')] //*[text()='"+LocalizationUtils.translate(UIStrings.SAVE)+"']"),
            substance_Name = parent.$x(".//label[text()='"+ UIStrings.SUBSTANCE_NAME +"']").parent().$x(".//input");
    @Override
    public IProductHistorySubstanceInformationOverlay fillSubstanceName(String value) {
        substance_Name.clear();
        substance_Name.sendKeys(value);
        return UnifiedPageFactory.getProductHistorySubstanceInformationOverlay();
    }
    @Override
    public IProductHistorySubstanceInformationOverlay fillStrength(String value) {
        strength.clear();
        strength.sendKeys(value);
        return UnifiedPageFactory.getProductHistorySubstanceInformationOverlay();
    }
    @Override
    public IProductHistorySubstanceInformationOverlay fillSubstanceTermIDVersion(String value) {
        substance_TermID_Version.clear();
        substance_TermID_Version.sendKeys(value);
        return UnifiedPageFactory.getProductHistorySubstanceInformationOverlay();
    }
    @Override
    public IProductHistorySubstanceInformationOverlay fillSubstanceTermID(String value) {
        substance_TermID.clear();
        substance_TermID.sendKeys(value);
        return UnifiedPageFactory.getProductHistorySubstanceInformationOverlay();
    }
    @Override
    public IProductHistorySubstanceInformationOverlay fillStrengthUnit(String value) {
        strengthUnit.shouldBe(enabled).execute(jsClick());
        $x(String.format("//span[text()= '%s']", value)).shouldBe(visible, TimeUtils.TIMEOUT_L).execute(jsClick());
        return UnifiedPageFactory.getProductHistorySubstanceInformationOverlay();
    }
    @Override
    public IProductHistorySubstanceInformationOverlay verifyPopupOpen() {
        waitForHTML();
        parent.shouldBe(visible);
        return UnifiedPageFactory.getProductHistorySubstanceInformationOverlay();
    }
    @Override
    public IProductHistorySubstanceInformationOverlay save() {
        saveButton.shouldBe(enabled,Duration.ofSeconds(20)).execute(jsClick());
        return UnifiedPageFactory.getProductHistorySubstanceInformationOverlay();
    }
}
