package domain.web.page_objects_unified.overlays;

import com.codeborne.selenide.Condition;
import com.codeborne.selenide.SelenideElement;
import data.constans.UIStrings;
import domain.web.page_objects_unified.pages.UnifiedPageFactory;
import domain.web.pageobjects.components.OverlaysComponent;
import domain.web.pageobjects.pages.CaseIntakePageFactory;
import domain.web.pageobjects.pages.caseintake.intakeitemrecordpage.IIntakeItemRecordPage;
import org.openqa.selenium.By;
import utils.LocalizationUtils;
import utils.TimeUtils;

import static com.codeborne.selenide.Selenide.$x;
import static helpers.EnvironmentHelper.ENV;

public class JustificationWarningOverlay implements IJustificationWarningOverlay {

    private final SelenideElement parent;
    private final String title;

    private final By warningMessage = By.xpath(".//" + ENV.getCINameSpace() + "-justification-selection//div[contains(@class, 'slds-text-heading_small')]");
    private final By yesButton = By.xpath(".//button[text()='Yes']");
    private final By noButton = By.xpath(".//button[text()='No']");
    private final By closeButton = By.xpath(".//button[@title='Close']");
    private final By justificationReason = By.xpath(".//span[text()='" + UIStrings.JUSTIFICATION + "']/..//div[@class='slds-form-element__static']");
    private final OverlaysComponent overlaysComponent;
    public JustificationWarningOverlay(String title) {
        this.title = title;
        this.parent = $x("//*[@class='slds-modal__container '][.//h2/text()='" + title + "']");
        this.overlaysComponent = new OverlaysComponent(parent);
    }

    @Override
    public IJustificationWarningOverlay verifyThatJustificationWarningOverlayIsDisplayed() {
        parent.shouldHave(Condition.visible, TimeUtils.TIMEOUT_L);
        return UnifiedPageFactory.getJustificationWarningOverlay(title);
    }
    @Override
    public IJustificationWarningOverlay verifyYesButtonDisplayed() {
        parent.$(yesButton).shouldHave(Condition.visible, TimeUtils.TIMEOUT_L);
        return UnifiedPageFactory.getJustificationWarningOverlay(title);
    }

    @Override
    public IJustificationWarningOverlay verifyNoButtonDisplayed() {
        parent.$(noButton).shouldHave(Condition.visible, TimeUtils.TIMEOUT_L);
        return UnifiedPageFactory.getJustificationWarningOverlay(title);
    }

    @Override
    public IJustificationWarningOverlay verifyWarningMessage(String value) {
        parent.$(warningMessage).shouldHave(Condition.exactText(value), TimeUtils.TIMEOUT_L);
        return UnifiedPageFactory.getJustificationWarningOverlay(title);
    }

    @Override
    public IJustificationWarningOverlay verifyJustificationValue(String value) {
        parent.$(justificationReason).shouldHave(Condition.exactText(value), TimeUtils.TIMEOUT_L);
        return UnifiedPageFactory.getJustificationWarningOverlay(title);
    }

    @Override
    public void clickYesButton() {
        overlaysComponent.clickButton(LocalizationUtils.translate(UIStrings.YES));
    }

    @Override
    public IIntakeItemRecordPage clickNoButton() {
        parent.$(noButton).shouldHave(Condition.enabled).click();
        return CaseIntakePageFactory.getWrappedIntakeItemRecord();
    }
    @Override
    public IIntakeItemRecordPage closeDialog() {
        parent.$(closeButton).shouldHave(Condition.enabled).click();
        return CaseIntakePageFactory.getWrappedIntakeItemRecord();
    }
}
