package domain.web.pageobjects.overlays.caseintake;

import com.codeborne.selenide.ClickOptions;
import com.codeborne.selenide.ElementsCollection;
import com.codeborne.selenide.SelenideElement;
import domain.web.page_objects_unified.pages.UnifiedPageFactory;
import domain.web.pageobjects.pages.CaseIntakePageFactory;
import org.testng.Assert;
import retrofit2.converter.jackson.JacksonConverterFactory;
import utils.JavaScriptFunction;
import utils.LocalizationUtils;
import utils.TimeUtils;

import java.time.Duration;
import java.util.List;

import static com.codeborne.selenide.Condition.*;
import static com.codeborne.selenide.Selenide.$$x;
import static com.codeborne.selenide.Selenide.$x;
import static data.enums.caseintake.Button.SAVE;
import static utils.JavaScriptFunction.jsClick;
import static utils.TimeUtils.waitABit;

public class RoutingCommentOverlay implements IRoutingCommentOverlay {

    private final SelenideElement parent = $$x("//h1").find(exactText(LocalizationUtils.translate("Routing Comment"))).ancestor(".slds-modal__container"),
            save = parent.$$x(".//button").find(exactText(SAVE.getName())),
            inputField = parent.$x(".//textarea");
    private final ElementsCollection stagesToSelectElements = parent.$$x(".//div[@role='listbox']//lightning-base-combobox-item");
    private final SelenideElement stagesToSelectButton = parent.$x(".//button[@name='stagesToSelect']");
    private final SelenideElement errorMessage = parent.$x(".//p[contains(@class, 'workflow-error')]");
    private final SelenideElement toasterParent = $x("//div[@class='forceVisualMessageQueue']");
    private final SelenideElement toasterMessage = toasterParent.$x(".//span[contains(@class,'toastMessage')]");
    private SelenideElement stageToSelectComboBox(String itemText) {
        return parent.$x(".//lightning-base-combobox-item[.//span[text()=\"" + itemText + "\"]]");
    }


    @Override
    public IRoutingCommentOverlay save() {
        save.execute(jsClick());
        return UnifiedPageFactory.getRoutingCommentOverlay();
    }

    @Override
    public IRoutingCommentOverlay typeComment(String comment) {
        parent.shouldBe(visible);
        inputField.setValue(comment);
        return CaseIntakePageFactory.getRoutingCommentOverlay();
    }
    @Override
    public IRoutingCommentOverlay verifyAvailableTargetOptions(List<String> options) {
        if (stagesToSelectButton.getAttribute("aria-expanded").equals("false")) {
            stagesToSelectButton.shouldBe(exist, TimeUtils.TIMEOUT_XL).click(ClickOptions.usingJavaScript());
        }
        TimeUtils.tryWaitUntil(() -> !stagesToSelectElements.texts().isEmpty());
        Assert.assertEqualsNoOrder(stagesToSelectElements.texts(), options);
        return UnifiedPageFactory.getRoutingCommentOverlay();
    }

    @Override
    public IRoutingCommentOverlay verifyTargetOptionsNotAvailable(List<String> options) {
        if (stagesToSelectButton.getAttribute("aria-expanded").equals("false")) {
            stagesToSelectButton.shouldBe(exist, TimeUtils.TIMEOUT_XL).click(ClickOptions.usingJavaScript());
        }
        TimeUtils.tryWaitUntil(() -> !stagesToSelectElements.texts().isEmpty());
        Assert.assertNotEquals(stagesToSelectElements.texts(), options);
        return UnifiedPageFactory.getRoutingCommentOverlay();
    }

    @Override
    public IRoutingCommentOverlay verifySelectedToStage(String toStage) {
        TimeUtils.tryWaitUntil(() -> !stagesToSelectButton.getText().isEmpty());
        Assert.assertEquals(stagesToSelectButton.getText(), toStage);
        return UnifiedPageFactory.getRoutingCommentOverlay();
    }
    @Override
    public IRoutingCommentOverlay selectToStage(String toStage) {
        if (stagesToSelectButton.getAttribute("aria-expanded").equals("false")) {
            stagesToSelectButton.shouldBe(exist, TimeUtils.TIMEOUT_XL).click(ClickOptions.usingJavaScript());
        }
        stageToSelectComboBox(toStage).shouldBe(exist,TimeUtils.TIMEOUT_XL).click(ClickOptions.usingJavaScript());
        return UnifiedPageFactory.getRoutingCommentOverlay();
    }
    @Override
    public IRoutingCommentOverlay verifyWarningMessage(String message) {
        TimeUtils.tryWaitUntil(() -> !errorMessage.getText().isEmpty());
        Assert.assertEquals(errorMessage.shouldBe(visible).getText(), message);
        return UnifiedPageFactory.getRoutingCommentOverlay();
    }
    @Override
    public IRoutingCommentOverlay verifyToastMessageAfterRouting(String toastMsg){
        toasterMessage.shouldBe(exist, Duration.ofSeconds(60)).shouldHave(text(toastMsg));
        return UnifiedPageFactory.getRoutingCommentOverlay();
    }
}
