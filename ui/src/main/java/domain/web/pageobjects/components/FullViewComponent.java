package domain.web.pageobjects.components;

import com.codeborne.selenide.*;
import org.openqa.selenium.By;
import data.sobjectfields.SObjectFields;
import utils.JavaScriptFunction;
import utils.LocalizationUtils;
import utils.TimeUtils;

import java.util.List;
import java.util.stream.Collectors;

import static com.codeborne.selenide.Condition.exist;
import static com.codeborne.selenide.Condition.visible;
import static com.codeborne.selenide.Selenide.$$x;
import static com.codeborne.selenide.Selenide.$x;

public class FullViewComponent {
    private final SelenideElement parent;
    private final By fieldText = By.xpath(".//*[starts-with(name(), 'lightning-formatted-')][not(ancestor::div[contains(@class,'Hide')])]");
    private final By fieldCheckbox = By.xpath(".//input[not(ancestor::div[contains(@class,'Hide')])]");
    private final By fieldWarningOrErrorMessage = By.xpath(".//ul[li][not(ancestor::div[contains(@class,'Hide')])]");
    private final By formEditButton = By.xpath(".//div[contains(@class, 'slds-align_absolute-center')]/button[@title='" + LocalizationUtils.translate("Edit") + "']");
    private final By numberFieldText = By.xpath(".//lightning-formatted-number[not(ancestor::div[contains(@class,'Hide')])]");
    private final By phoneFieldText = By.xpath(".//lightning-formatted-phone[not(ancestor::div[contains(@class,'Hide')])]");
    private final By emailFieldText = By.xpath(".//lightning-formatted-email[not(ancestor::div[contains(@class,'Hide')])]");
    private final By translationButton = By.xpath(".//button[.//span[text()='翻訳オン']]");
    private final By multilingualFields = By.xpath(".//div[contains(@class, 'multilingualField')]//label[@class='slds-form-element__label' or @class='slds-form-element__label']");
    private final String INLINE_CENTER = "{block: 'center', inline: 'nearest'}";
    private final By sectionBody = By.xpath(".//div[contains(@class, 'slds-card__body')]");

    private final By fieldParent(String fieldLabel) {
        return By.xpath(".//div[./*[normalize-space(text())=\"" + fieldLabel + "\"]] | //*[contains(@class, 'slds-form-element_stacked') or contains(@class,'Field')][normalize-space(.//*)=\"" + fieldLabel + "\"]");
    }

    private final By fieldParentNew(String fieldLabel) {
        return By.xpath(".//*[text()='" + fieldLabel + "']/ancestor::div[1]//*[starts-with(name(), 'lightning-formatted-')][not(ancestor::div[contains(@class,'Hide')])]");
    }

    private final By fieldParentForFieldWithWarning(String fieldLabel) {
        return By.xpath(".//div[contains(@class, 'custom-validity-business_warnings')][.//*[text() = '" + fieldLabel + "']]");
    }
    private final By sectionLabels(String sectionName) {
        return By.xpath(".//span[text()='"+sectionName+"']/ancestor::h3/parent::div //label[contains(@class,'label')]");
    }
    private final By fieldParentForFieldWithError(String fieldLabel) {
        return By.xpath(".//div[contains(@class, 'custom-validity-business_errors')][.//*[text() = '" + fieldLabel + "']]");
    }
    private By fieldParent(SObjectFields field) {
        return By.xpath(".//*[contains(@id, '" + field.getName() + "')]");
    }
    private final By fieldParentByPartialName(String fieldLabel) {
        return By.xpath(".//*[contains(@class, 'slds-form-element_stacked') or contains(@class, 'IVPBASECSRField') or contains(@class, 'IVPBASENullFlavor')][.//*[contains(text(), '" + fieldLabel + "')]]");

    }
    private By sectionParent(String sectionName) {
        return By.xpath(".//div[contains(@class,'slds-section')][.//*[contains(text(),'" + sectionName + "')]]");
    }
    public FullViewComponent(SelenideElement parent) {
        this.parent = parent;
    }
    public FullViewComponent(String sObjectName) {
        this.parent = Selenide.$x("(//div[./article/div/p[contains(@id, '" + sObjectName + "')]])[last()]");
    }

    public boolean checkIfFieldExists(String fieldLabel) {
        TimeUtils.tryWaitUntil(() -> parent.$(fieldParent(fieldLabel)).exists(), TimeUtils.TIMEOUT_L);
        if (parent.$(fieldParent(fieldLabel)).exists()) {
            parent.$(fieldParent(fieldLabel)).scrollIntoView(INLINE_CENTER);
        }
        return parent.$(fieldParent(fieldLabel))
                .exists();
    }

    public boolean checkIfSectionIsPresent(String sectionName) {
        return parent.$(sectionBody).$(sectionParent(sectionName))
                .shouldBe(visible, TimeUtils.TIMEOUT_XL)
                .scrollIntoView(INLINE_CENTER)
                .exists();
    }
    public List<String> getLabelsFromSection(String section) {
        return parent.$$(sectionLabels(section)).stream().map(se->se.getText()).collect(Collectors.toList());
    }
    public boolean checkIfFieldIsVisible(String fieldLabel) {
        return parent.$(fieldParent(fieldLabel))
                .shouldBe(Condition.visible, TimeUtils.TIMEOUT_XL)
                .scrollIntoView(INLINE_CENTER)
                .exists();
    }

    public String getToolTipTextMessage(String label) {
        SelenideElement element;
        try {
            element = $x("//*[text()='" + label.trim() + "']/parent::* //button").shouldBe(visible, TimeUtils.TIMEOUT_XL).scrollIntoView(INLINE_CENTER);
        } catch (Throwable t) {
            element = $x("//*[normalize-space(text())='" + label.trim() + "']/parent::* //button").shouldBe(visible, TimeUtils.TIMEOUT_XL).scrollIntoView(INLINE_CENTER);

        }
        Selenide.executeJavaScript("arguments[0].focus();", element);
        TimeUtils.waitABit();
        element.click(ClickOptions.usingJavaScript());
        return $$x("//div[contains(@class,'tooltip fix')]//div").texts().get(0);
    }

    public boolean checkIfFieldExists(SObjectFields field) {
        return parent.$(fieldParent(field))
                .shouldBe(Condition.exist, TimeUtils.TIMEOUT_XL)
                .scrollIntoView(true)
                .exists();
    }
    public boolean isCheckboxSelected(String fieldLabel) {
        return parent.$(fieldParent(fieldLabel)).$(fieldCheckbox)
                .shouldBe(Condition.exist, TimeUtils.TIMEOUT_XL)
                .scrollIntoView(INLINE_CENTER)
                .isSelected();
    }
    public String getFieldText(String fieldLabel) {
        return parent.$(fieldParent(fieldLabel)).$(fieldText)
                .shouldBe(visible, TimeUtils.TIMEOUT_XL)
                .scrollIntoView(INLINE_CENTER)
                .getText();
    }
    public String getFieldTextWithoutWaitingForVisibility(String fieldLabel) {
        return parent.$(fieldParentNew(fieldLabel))
                .shouldBe(exist, TimeUtils.TIMEOUT_XL)
                .scrollIntoView(INLINE_CENTER)
                .getText();
    }

    public String getPhoneNumberFieldText(String fieldLabel) {
        return parent.$(fieldParent(fieldLabel)).$(phoneFieldText)
                .shouldBe(Condition.visible, TimeUtils.TIMEOUT_XL)
                .scrollIntoView(INLINE_CENTER)
                .getAttribute("value");
    }

    public String getEmailFieldText(String fieldLabel) {
        return parent.$(fieldParentNew(fieldLabel))
                .shouldBe(exist, TimeUtils.TIMEOUT_XL)
                .scrollIntoView(INLINE_CENTER)
                .getAttribute("value");
    }

    public String getNumberFieldText(String fieldLabel) {
        return parent.$(fieldParent(fieldLabel)).$(numberFieldText)
                .shouldBe(Condition.exist, TimeUtils.TIMEOUT_XL)
                .scrollIntoView(INLINE_CENTER)
                .getText();
    }

    public String getFieldTextByPartialFieldName(String fieldLabel) {
        return parent.$(fieldParentByPartialName(fieldLabel)).$(fieldText)
                .lastChild()
                .shouldBe(Condition.exist, TimeUtils.TIMEOUT_XL)
                .scrollIntoView(true)
                .getText();
    }



    public String getFieldWarning(String fieldLabel) {
        return parent.$(fieldParentForFieldWithWarning(fieldLabel)).$(fieldWarningOrErrorMessage)
                .shouldBe(Condition.exist, TimeUtils.TIMEOUT_XL)
                .scrollIntoView(INLINE_CENTER)
                .getText();
    }

    public boolean getFieldWarningStatus(String fieldLabel) {
        return parent.$(fieldParentForFieldWithWarning(fieldLabel)).$(fieldWarningOrErrorMessage)
                .shouldNotBe(Condition.exist, TimeUtils.TIMEOUT_XL)
                .exists();
    }
    public String getFieldError(String fieldLabel) {
        return parent.$(fieldParentForFieldWithError(fieldLabel)).$(fieldWarningOrErrorMessage)
                .shouldBe(Condition.exist, TimeUtils.TIMEOUT_XL)
                .scrollIntoView(INLINE_CENTER)
                .getText();
    }

    public void clickComponentEdit() {
        parent.$$(formEditButton)
                .last()
                .shouldBe(Condition.enabled, TimeUtils.TIMEOUT_XL)
                .execute(JavaScriptFunction.jsClick());
    }

    public void clickOnTranslationButton() {
        parent.$$(translationButton)
                .last()
                .shouldBe(Condition.enabled, TimeUtils.TIMEOUT_L)
                .click(ClickOptions.usingJavaScript());
    }

    public boolean isTranslationButtonOn() {
        return parent.$$(translationButton).last().getWrappedElement().getAttribute("class").contains("slds-is-selected");
    }

    public List<String> getMultilingualFields() {
        return parent.$$(multilingualFields).texts();
    }
}
