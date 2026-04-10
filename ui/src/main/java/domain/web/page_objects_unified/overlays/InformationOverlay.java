package domain.web.page_objects_unified.overlays;

import com.codeborne.selenide.SelenideElement;
import data.constans.UIStrings;
import data.enums.caseintake.Button;
import domain.web.page_objects_unified.pages.ICaseDetails;
import domain.web.page_objects_unified.pages.UnifiedPageFactory;
import utils.JavaScriptFunction;
import utils.LocalizationUtils;
import utils.TimeUtils;

import static com.codeborne.selenide.Condition.*;
import static com.codeborne.selenide.Selenide.$$;
import static com.codeborne.selenide.Selenide.$x;
import static utils.JavaScriptFunction.waitForHTML;

public class InformationOverlay implements IInformationOverlay {
    private final SelenideElement parent = $x("//section[@role='alertdialog'][.//h1[contains(text(),'"+UIStrings.INFORMATION+"')]]");
    SelenideElement okButton = parent.$x(".//button[text() = '" + LocalizationUtils.translate(Button.OK.getName()) + "']");
    SelenideElement informationPopupMessage = parent.$x(".//lightning-alert");

    @Override
    public IInformationOverlay verifyInformationPopupMessage(String message) {
        informationPopupMessage.shouldBe(visible, TimeUtils.TIMEOUT_XL).shouldHave(text(message));
        return UnifiedPageFactory.getInformationOverlay();
    }
    @Override
    public ICaseDetails ok() {
        okButton.execute(JavaScriptFunction.jsClick());
        return UnifiedPageFactory.getCaseDetailsPage();
    }
    @Override
    public IInformationOverlay verifyInformationPopupIsNotVisible() {
        informationPopupMessage.shouldNotBe(visible);
        return UnifiedPageFactory.getInformationOverlay();
    }
}
