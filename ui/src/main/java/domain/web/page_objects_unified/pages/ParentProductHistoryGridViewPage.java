package domain.web.page_objects_unified.pages;

import com.codeborne.selenide.SelenideElement;
import domain.web.pageobjects.components.RelatedList;
import utils.JavaScriptFunction;

import java.time.Duration;

import static com.codeborne.selenide.Condition.enabled;
import static com.codeborne.selenide.Condition.visible;
import static com.codeborne.selenide.Selenide.$x;
import static domain.web.page_objects_unified.pages.UnifiedPageFactory.getCaseProcessingComponents;
import static utils.WaitUtils.waitForSpinnerToDisappear;

public class ParentProductHistoryGridViewPage implements IParentProductHistoryGridViewPage {

    SelenideElement parent = $x(".//section[contains(@class,'tabContent active')]");
    SelenideElement productNewButton = parent.$x(".//button[@title='New']");
    SelenideElement productGridHeader = parent.$x(".//h2//span[text()='Products']");
    SelenideElement popUpMessage = $x(".//div[text()='Do you want to proceed to create a new IVP case?']");
    SelenideElement prodHistorySection = parent.$x(".//h2//span[contains(text(), 'Product History')]");


    @Override
    public IParentProductHistoryGridViewPage clickParentProductHistoryNewButton() {
        getCaseProcessingComponents(parent, this).clickGridNewButton(RelatedList.PARENTS_PRODUCT_HISTORY.getText());
        waitForSpinnerToDisappear();
        return UnifiedPageFactory.getParentProdHistoryGridViewPage();
    }

    @Override
    public IParentProductHistoryGridViewPage clickParentProductHistoryGridLink(String gridLink) {
        getCaseProcessingComponents(parent, this).clickGridLink("Start Date", gridLink);
        waitForSpinnerToDisappear();
        return UnifiedPageFactory.getParentProdHistoryGridViewPage();
    }

    @Override
    public IParentProductHistoryGridViewPage scrollToParentProdHistorySection() {
        JavaScriptFunction.scrollIntoView(prodHistorySection);
        JavaScriptFunction.waitForPageLoad();
        prodHistorySection.shouldBe(enabled, Duration.ofSeconds(10)).shouldBe(visible);
        return UnifiedPageFactory.getParentProdHistoryGridViewPage();
    }

}
