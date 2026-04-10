package domain.web.page_objects_unified.pages;

import com.codeborne.selenide.*;
import lombok.extern.java.Log;
import org.openqa.selenium.Keys;
import utils.TimeUtils;

import java.time.Duration;
import java.util.Set;

import static com.codeborne.selenide.Condition.*;
import static com.codeborne.selenide.Selenide.*;
import static utils.JavaScriptFunction.jsClick;
import static utils.JavaScriptFunction.waitForHTML;
import static utils.SeleniumUtils.INLINE_CENTER;
import static utils.TimeUtils.*;

@Log
public class AuditTrail implements IAuditTrail{
    SelenideElement parent = $x(".//section/div[@role='main']");
    SelenideElement refreshTime = $x("//div/time");
    SelenideElement objectIdFilter = parent.$x(".//span[text()='Object Id']").parent().parent().$x(".//span[@role='button']");
    SelenideElement objectTypeFilter = parent.$x(".//span[text()='Object Type']/../following-sibling::span[@role='button']");
    SelenideElement objectIdNameEnterInput = $x(".//input[@data-testid='hidden-input']//following-sibling::input");
    SelenideElement threeDotsDropdown = $x(".//div[text()='Dashboard actions']/parent::button");
    SelenideElement clearCacheAndRefresh = $x(".//span[text()='Clear cache and refresh']/parent::div/parent::button");
    SelenideElement download = $x(".//span[text()='Download']/parent::div/parent::button");
    ElementsCollection changedValueColumnText= parent.$$x(".//div[@class='react-grid-layout']//div//span[@role='presentation'][contains(@id, 'changed_value')]");
    ElementsCollection originalValueColumnText= parent.$$x(".//div[@class='react-grid-layout']//div//span[@role='presentation'][contains(@id, 'original_value')]");
    SelenideElement resetFilters = $x(".//span[text()='Reset filters']/parent::div/parent::button");
    SelenideElement actionTakenByFilter = parent.$x(".//span[text()='Action Taken By']").parent().parent().$x(".//span[@role='button']");
    SelenideElement actionPerformed = parent.$x(".//span[text()='Action Performed']").parent().parent().$x(".//span[@role='button']");
    SelenideElement actionTakenByUserNameEnter = $x(".//input[@placeholder='any value']");
    SelenideElement refresh = $x("//button[contains(@class,'RunButton')]");

    SelenideElement formatOptionDownloadOverlay =  $x("//input[@name='formatOption']");
    SelenideElement downloadButtonDownloadOverlay =  $x("//button[text()='Download']");
    @Override
    public IAuditTrail switchToFrame() {
        waitForHTML();
        Selenide.switchTo().frame(0);
        waitForHTML();
        return UnifiedPageFactory.getAuditTrailPage();
    }
    @Override
    public IAuditTrail clickOnObjectTypeLabel() {
        TimeUtils.tryWaitUntil(()->refreshTime.isDisplayed(), TIMEOUT_XL);
        TimeUtils.tryWaitUntil(()->objectTypeFilter.isEnabled(), TIMEOUT_M);
        objectTypeFilter.should(visible, TIMEOUT_XL).execute(jsClick());
        ElementsCollection inputCheckBoxes = $$x("//div[@data-overlay-surface='true']//div/input");
        TimeUtils.tryWaitUntil(()->inputCheckBoxes.size()>5,TIMEOUT_XL);
        return UnifiedPageFactory.getAuditTrailPage();
    }
    @Override
    public IAuditTrail selectingObjectTypeCheckBox(String checkBoxName) {
        $x(".//div[@data-testid='checkbox-list']//span[text()='" + checkBoxName + "']")
                    .shouldBe(visible, TIMEOUT_XXL)
                    .shouldBe(enabled, TIMEOUT_XL)
                    .shouldBe(exist, TIMEOUT_XL)
                    .execute(jsClick());
        return UnifiedPageFactory.getAuditTrailPage();
    }
    @Override
    public IAuditTrail selectingActionPerformedCheckBox(String checkBoxName) {
        $x(".//div[@data-testid='checkbox-list']//span[text()='" + checkBoxName + "']")
                    .shouldBe(visible, TIMEOUT_XXL)
                    .shouldBe(enabled, TIMEOUT_XL)
                    .shouldBe(exist, TIMEOUT_XL)
                    .execute(jsClick());
        return UnifiedPageFactory.getAuditTrailPage();
    }



    @Override
    public IAuditTrail clickOnObjectIdLabel() {
        objectIdFilter.shouldBe(visible, TIMEOUT_XXL).execute(jsClick());
        return UnifiedPageFactory.getAuditTrailPage();
    }
    @Override
    public IAuditTrail selectingAndInsertingObjectIDName(String option, String value) {
        for (int i = 0; i < 3; i++) {
            $x(".//input[@data-testid='hidden-input']").should(exist, TIMEOUT_XXL);
            objectIdNameEnterInput.execute(jsClick());
            objectIdNameEnterInput.setValue(value);
            waitForHTML();
            objectIdNameEnterInput.pressEnter();
            if (objectIdFilter.text().equals(option + " " + value)) break;
        }
        return UnifiedPageFactory.getAuditTrailPage();
    }
    @Override
    public IAuditTrail verifyDataLoadingForAuditTrail(String itemNumber) {
        SelenideElement intakeIdentifier = $x(".//span[@class='drillable-item']/span[text()='" + itemNumber + "']");
                threeDotsDropdown.shouldBe(Condition.visible, TIMEOUT_XXL).execute(jsClick());
                clearCacheAndRefresh.shouldBe(Condition.visible, TIMEOUT_XL).execute(jsClick());
                waitForHTML();
                intakeIdentifier.shouldBe(visible, TIMEOUT_XXXL);
        return UnifiedPageFactory.getAuditTrailPage();
    }
    @Override
    public IAuditTrail verifyChangeValueColumnText(String columnValue) {
        TimeUtils.tryWaitUntil(() -> {
            threeDotsDropdown.shouldBe(Condition.visible, TIMEOUT_XL).execute(jsClick());
            clearCacheAndRefresh.shouldBe(Condition.visible, TIMEOUT_XL).execute(jsClick());
            waitForHTML();
            return changedValueColumnText.get(0).$$x(".//span").last().scrollIntoView(INLINE_CENTER).getText().equals(columnValue)||changedValueColumnText.get(1).scrollIntoView(INLINE_CENTER).$$x(".//span").last().scrollIntoView(INLINE_CENTER).getText().equals(columnValue);
        }, TimeUtils.TIMEOUT_4XL);
        return UnifiedPageFactory.getAuditTrailPage();
    }
    @Override
    public IAuditTrail verifyOriginalValueColumnText(String columnValue) {
        TimeUtils.tryWaitUntil(() -> {
            threeDotsDropdown.shouldBe(Condition.visible, TIMEOUT_XL).execute(jsClick());
            clearCacheAndRefresh.shouldBe(Condition.visible, TIMEOUT_XL).execute(jsClick());
            waitForHTML();
            return originalValueColumnText.get(0).$$x(".//span").last().scrollIntoView(INLINE_CENTER).getText().equals(columnValue)||originalValueColumnText.get(1).$$x(".//span").last().scrollIntoView(INLINE_CENTER).getText().equals(columnValue);
        }, TimeUtils.TIMEOUT_4XL);
        return UnifiedPageFactory.getAuditTrailPage();
    }

    @Override
    public IAuditTrail openInExpandedView() {
        waitForHTML();
        threeDotsDropdown.shouldBe(Condition.visible, TIMEOUT_XXL).execute(jsClick());
        clearCacheAndRefresh.shouldBe(Condition.visible, TIMEOUT_XL).execute(jsClick());
        waitForHTML();
        Selenide.sleep(5000);
        SelenideElement threeDots = $x("//div[@id='dashboard-layout-wrapper']//div[text()='Tile actions']/parent::button");

            SelenideElement OriginalValue =  $x("//section/div[@role='main'] //div[@class='react-grid-layout'] //*[text()='Original Value']")
                    .shouldBe(exist, Duration.ofSeconds(20));
            actions().moveToElement(OriginalValue).perform();
        Selenide.executeJavaScript("arguments[0].click();",threeDots);

        SelenideElement view = $x("//div[@role='dialog'] //span[text()='View']");
        actions().moveToElement(view).perform();
        view.shouldBe(exist,Duration.ofSeconds(30)).execute(jsClick());
        SelenideElement expand = $x("//div[@role='dialog'] //span[text()='Expanded']");
        expand.shouldBe(exist,Duration.ofSeconds(30)).execute(jsClick());



        return UnifiedPageFactory.getAuditTrailPage();
    }


        @Override
  public IAuditTrail verifyOriginalValueColumnTextWithAttributeName(String originalValue, String attributeValue) {

            threeDotsDropdown.shouldBe(Condition.visible, TIMEOUT_XL).execute(jsClick());
            clearCacheAndRefresh.shouldBe(Condition.visible, TIMEOUT_XL).execute(jsClick());
            waitForHTML();

            $x("//section/div[@role='main'] //div[@class='react-grid-layout'] //div//span[@role='presentation'][contains(@id, 'original_value')] //span/span[text()='"+originalValue+"']")
                    .scrollIntoView(INLINE_CENTER).
                    $x("./ancestor::div//span[@role='presentation'][contains(@id, 'attribute_name')] //span/span[text()='"+attributeValue+"']")
                    .scrollIntoView(INLINE_CENTER).shouldBe(exist,Duration.ofSeconds(45));

        return UnifiedPageFactory.getAuditTrailPage();
    }

        @Override
  public IAuditTrail downloadInCSVFormat() {
        /*
        Added hard wait because file is not getting downloaded and browser is getting closed
        Kept Hard waits intentionally because of key word actions and also kept hard wait so that file can get downloaded
         */
            threeDotsDropdown.shouldBe(Condition.visible, TIMEOUT_XL).execute(jsClick());
            download.shouldBe(Condition.visible, TIMEOUT_XL).execute(jsClick());
            Selenide.sleep(1500);
            formatOptionDownloadOverlay.
                    shouldBe(visible,Duration.ofSeconds(20)).
                    sendKeys(Keys.ARROW_DOWN);
            Selenide.sleep(1500);
            actions().sendKeys(Keys.ARROW_DOWN).sendKeys(Keys.ENTER).perform();
            Selenide.sleep(1500);

            downloadButtonDownloadOverlay.shouldBe(enabled).execute(jsClick());
            Selenide.sleep(5000);
            Set<String> ids = WebDriverRunner.getWebDriver().getWindowHandles();
            while(ids.size()==1)
            {
                ids=WebDriverRunner.getWebDriver().getWindowHandles();
            }
            Selenide.sleep(5000);
        return UnifiedPageFactory.getAuditTrailPage();
    }
    @Override
  public IAuditTrail verifyChangedValueColumnTextWithAttributeName(String changedValue, String attributeValue) {

            threeDotsDropdown.shouldBe(Condition.visible, TIMEOUT_XL).execute(jsClick());
            clearCacheAndRefresh.shouldBe(Condition.visible, TIMEOUT_XL).execute(jsClick());
            waitForHTML();


            $x("//section/div[@role='main'] //div[@class='react-grid-layout'] //div//span[@role='presentation'][contains(@id, 'changed_value')] //span/span[text()='"+changedValue+"']")
                    .scrollIntoView(INLINE_CENTER)
                    .$x("./ancestor::div//span[@role='presentation'][contains(@id, 'attribute_name')] //span/span[text()='"+attributeValue+"']")
                    .shouldBe(exist,Duration.ofSeconds(45));

        return UnifiedPageFactory.getAuditTrailPage();
    }




    @Override
    public IAuditTrail clickOnResetFilters() {
        threeDotsDropdown.execute(jsClick());
        resetFilters.shouldBe(visible, TIMEOUT_XXL).execute(jsClick());
        waitForHTML();
        return UnifiedPageFactory.getAuditTrailPage();
    }
    @Override
    public IAuditTrail clickOnRefreshIcon() {
        threeDotsDropdown.execute(jsClick());
        waitForHTML();
        return UnifiedPageFactory.getAuditTrailPage();
    }
    @Override
    public IAuditTrail clickOnActionTakenByLabel() {
        actionTakenByFilter.shouldBe(visible, TIMEOUT_XL).execute(jsClick());
        return UnifiedPageFactory.getAuditTrailPage();
    } @Override
    public IAuditTrail clickOnActionPerformedLabel() {
        actionPerformed.shouldBe(visible, TIMEOUT_XL).execute(jsClick());
        return UnifiedPageFactory.getAuditTrailPage();
    }
    @Override
    public IAuditTrail selectingActionTakenBy(String Value) {
        actionTakenByUserNameEnter.should(visible).execute(jsClick());
        waitForHTML();
        actionTakenByUserNameEnter.sendKeys(Value);
        actions().sendKeys(Keys.ENTER).build().perform();
        return UnifiedPageFactory.getAuditTrailPage();
    }
}
