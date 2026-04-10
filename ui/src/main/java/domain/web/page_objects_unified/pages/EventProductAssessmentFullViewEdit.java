package domain.web.page_objects_unified.pages;

import com.codeborne.selenide.Selenide;
import com.codeborne.selenide.SelenideElement;
import domain.web.pageobjects.components.FullViewEditComponent;
import domain.web.pageobjects.components.salesforce.GlobalHeader;
import data.constans.UIStrings;
import org.openqa.selenium.Keys;
import utils.JavaScriptFunction;

import java.time.Duration;

import static com.codeborne.selenide.Condition.enabled;
import static com.codeborne.selenide.Condition.exist;
import static com.codeborne.selenide.Selenide.$x;
import static com.codeborne.selenide.Selenide.actions;
import static utils.JavaScriptFunction.jsClick;


public class EventProductAssessmentFullViewEdit implements IEventProductAssessmentFullViewEdit {
    private final SelenideElement parent = GlobalHeader.ACTIVE_WINDOW_PARENT;
    private final FullViewEditComponent fullViewEditComponent = new FullViewEditComponent(parent);

    @Override
    public IEventProductAssessmentFullViewEdit selectDechallenge(String dechallenge) {
        fullViewEditComponent.setValueToComboBoxField(UIStrings.DECHALLENGE, dechallenge);
        return UnifiedPageFactory.getEventProductAssessmentFullViewEdit();
    }

    @Override
    public IEventProductAssessmentFullViewEdit selectRechallenge(String rechallenge) {
        fullViewEditComponent.setValueToComboBoxField(UIStrings.RECHALLENGE, rechallenge);
        return UnifiedPageFactory.getEventProductAssessmentFullViewEdit();
    }

    @Override
    public IEventProductAssessmentFullView clickSave() {
        fullViewEditComponent.clickOnSaveButton();
        return UnifiedPageFactory.getEventProductAssessmentFullView();
    }

    @Override
    public ICaseDetails clickClose() {
        fullViewEditComponent.clickOnCloseThisWindowButton();
        return UnifiedPageFactory.getCaseDetailsPage();
    }



    @Override
    public IEventProductAssessmentFullViewEdit selectListednessAssessmentListednessPicklist(String dataSheet, String listednessValue) {
        JavaScriptFunction.waitForHTML();
        SelenideElement listednessBox = $x("//lightning-formatted-text[text()='" + dataSheet + "']/ancestor::tr //button[contains(@name,'Listedness')]");
        Selenide.executeJavaScript("arguments[0].focus();", listednessBox);
        listednessBox.shouldBe(exist, Duration.ofSeconds(25)).execute(jsClick());
        listednessBox.parent().$x("./following-sibling::* //lightning-base-combobox-item //*[text()='" + listednessValue + "']")
                .shouldBe(exist, Duration.ofSeconds(20)).execute(jsClick());
        actions().sendKeys(Keys.TAB).perform();
        return UnifiedPageFactory.getEventProductAssessmentFullViewEdit();

    }

    @Override
    public IEventProductAssessmentFullViewEdit selectListednessAssessmentJustificationPicklist(String justificationValue) {

        SelenideElement justification = $x("//lightning-formatted-text/ancestor::tr //button[contains(@name,'Justification_v1__c') and not(contains(@class,'disabled'))]").
                shouldBe(exist, Duration.ofSeconds(30)).execute(jsClick());
        justification.parent().$x("./following::* //lightning-base-combobox-item //*[text()='" + justificationValue + "']")
                .shouldBe(exist, Duration.ofSeconds(15)).execute(jsClick());
        actions().sendKeys(Keys.TAB).perform();

        return UnifiedPageFactory.getEventProductAssessmentFullViewEdit();
    }

    @Override
    public IEventProductAssessmentFullViewEdit setjustificationText(String dataSheet, String text) {

        SelenideElement justificationText = $x("//lightning-formatted-text[text()='" + dataSheet + "']/ancestor::tr/th//textarea").shouldBe(enabled, Duration.ofSeconds(20));
        Selenide.executeJavaScript("arguments[0].focus();", justificationText);
        justificationText.setValue(text).sendKeys(Keys.TAB);
        return UnifiedPageFactory.getEventProductAssessmentFullViewEdit();
    }



}
