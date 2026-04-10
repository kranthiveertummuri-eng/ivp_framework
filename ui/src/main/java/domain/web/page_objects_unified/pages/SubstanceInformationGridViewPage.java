package domain.web.page_objects_unified.pages;

import com.codeborne.selenide.SelenideElement;
import utils.JavaScriptFunction;

import java.time.Duration;

import static com.codeborne.selenide.Condition.enabled;
import static com.codeborne.selenide.Condition.visible;
import static com.codeborne.selenide.Selenide.$x;
import static domain.web.page_objects_unified.pages.UnifiedPageFactory.getCaseProcessingComponents;
import static utils.WaitUtils.waitForSpinnerToDisappear;

public class SubstanceInformationGridViewPage implements ISubstanceInformationGridViewPage {

    SelenideElement parent = $x(".//section[contains(@class,'tabContent active')]");
    SelenideElement substanceSection = parent.$x(".//h2//span[text()='Substance Information']");


    @Override
    public ISubstanceInformationGridViewPage scrollToSubstanceInfoSection() {
        JavaScriptFunction.scrollIntoView(substanceSection);
        JavaScriptFunction.waitForPageLoad();
        substanceSection.shouldBe(enabled, Duration.ofSeconds(10)).shouldBe(visible);
        return UnifiedPageFactory.getSubstanceInformationGridView();
    }

    @Override
    public ISubstanceInformationGridViewPage clickSubstanceInfoGridLink(String gridLink) {
        getCaseProcessingComponents(parent, this).clickGridLink("Substance Name", gridLink);
        waitForSpinnerToDisappear();
        return UnifiedPageFactory.getSubstanceInformationGridView();
    }

}
