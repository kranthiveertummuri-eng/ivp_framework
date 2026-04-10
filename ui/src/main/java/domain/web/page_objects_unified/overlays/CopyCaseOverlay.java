package domain.web.page_objects_unified.overlays;

import com.codeborne.selenide.ClickOptions;
import com.codeborne.selenide.Condition;
import com.codeborne.selenide.Selenide;
import com.codeborne.selenide.SelenideElement;
import data.constans.UIStrings;
import domain.web.page_objects_unified.pages.ICaseDetails;
import domain.web.page_objects_unified.pages.UnifiedPageFactory;
import domain.web.pageobjects.pages.CaseIntakePageFactory;
import helpers.Environment;
import helpers.EnvironmentHelper;
import org.openqa.selenium.By;
import utils.TimeUtils;

import java.time.Duration;

import static data.SystemProperties.ENV;
import static utils.JavaScriptFunction.jsClick;

public class CopyCaseOverlay implements ICopyCaseOverlay {
    String coreNamespace = EnvironmentHelper.ENV.getCoreNameSpace();
    private final SelenideElement parent = Selenide.$x(".//div[contains(@class,'slds-modal__container')]//"+coreNamespace.toLowerCase()+"-case-copy-modal");
    private final SelenideElement createButton = parent.$x(".//button[text()='" + UIStrings.CREATE + "']");
    private final SelenideElement PIIInformationToggleButton =parent.$x(".//label[contains(@class,'slds-checkbox_toggle slds-grid')]//span");


    @Override
    public ICopyCaseOverlay verifyRemovePIIInformationButtonState(Boolean expectedState) {
        if (expectedState)
            PIIInformationToggleButton.shouldBe(Condition.enabled);
        else
            PIIInformationToggleButton.shouldBe(Condition.disabled);
        return UnifiedPageFactory.getCopyCaseOverlay();
    }

    @Override
    public ICopyCaseOverlay verifyRemovePIIInformationButtonActiveInactive(Boolean expectedActiveState) {
        if(expectedActiveState)
            PIIInformationToggleButton.shouldBe(Condition.selected);
        else
            PIIInformationToggleButton.shouldNotBe(Condition.selected);
        return UnifiedPageFactory.getCopyCaseOverlay();
    }

    @Override
    public ICaseDetails clickCreateButton() {
        createButton.shouldBe(Condition.enabled, Duration.ofSeconds(20)).execute(jsClick());
        return UnifiedPageFactory.getCaseDetailsPage();
    }

    @Override
    public ICopyCaseOverlay switchOffPIIToggle() {
        if(PIIInformationToggleButton.isEnabled())
            PIIInformationToggleButton.execute(jsClick());
        return UnifiedPageFactory.getCopyCaseOverlay();
    }
}
