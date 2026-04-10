package domain.web.pageobjects.components.salesforce;

import com.codeborne.selenide.*;
import com.codeborne.selenide.ex.ElementNotFound;
import com.codeborne.selenide.ex.ElementShould;
import data.constans.UIStrings;
import data.enums.caseintake.Button;
import data.enums.salesforce.SfAppName;
import data.sobjectfields.CSRLocalFields;
import domain.web.page_objects_unified.overlays.ICPDBrowserOverlay;
import domain.web.page_objects_unified.overlays.IJustificationWarningOverlay;
import domain.web.page_objects_unified.overlays.IQueryLetterOverlay;
import domain.web.page_objects_unified.pages.ICaseDetails;
import domain.web.page_objects_unified.pages.IProductFullViewEdit;
import domain.web.page_objects_unified.pages.UnifiedPageFactory;
import domain.web.pageobjects.components.OverlaysComponent;
import domain.web.pageobjects.components.caseprocessing.ICaseProcessingComponents;
import domain.web.pageobjects.overlays.caseintake.IMarkAsInvalidOverlay;
import domain.web.pageobjects.overlays.caseintake.itemoverlay.ITaskOverlay;
import domain.web.pageobjects.overlays.caseprocessing.IRouteCaseBackwardsOverlay;
import domain.web.pageobjects.overlays.salesforce.AppLauncherOverlay;
import domain.web.pageobjects.pages.CaseIntakePageFactory;
import domain.web.pageobjects.pages.CaseProcessingPageFactory;
import domain.web.pageobjects.pages.IntakeItem.IIntakeItemCreation;
import domain.web.pageobjects.pages.IntakeItem.IntakeItemCreation;
import domain.web.pageobjects.pages.caseintake.inboxitemrecordpage.IInboxItemRecordPage;
import domain.web.pageobjects.pages.caseprocessing.localcaseitems.ILocalCaseItemsPage;
import org.openqa.selenium.Keys;
import org.testng.Assert;
import data.sobjectfields.CaseFields;
import data.sobjectfields.InboxFields;
import data.sobjectfields.IntakeFields;
import utils.*;

import java.time.Duration;
import java.util.Objects;

import static com.codeborne.selenide.CollectionCondition.size;
import static com.codeborne.selenide.Condition.*;
import static com.codeborne.selenide.Selenide.*;
import static com.codeborne.selenide.WebDriverRunner.getWebDriver;
import static utils.JavaScriptFunction.*;
import static utils.TimeUtils.*;

public class GlobalHeader implements IGlobalHeader {

    public static final SelenideElement ACTIVE_WINDOW_PARENT = $x("(//div[contains(@class, 'windowViewMode-maximized active') or contains(@class, 'slds-modal__container')])[last()]");
    private final SelenideElement parent = $x("//div[contains(@class, 'tabsetHeader')] | //div[contains(@class, 'main-content')]//*[@id='oneHeader']"),
            appLauncherBtn = $x(".//div[@class = 'slds-icon-waffle']"),
            appName = parent.$(".appName"),
            viewAll = $(".appLauncherMenu").$x(".//lightning-button"),
            caseIntake = $x("//div[contains(@class, 'appName')]/span[contains(text(), '" + LocalizationUtils.translate("Case Intake") + "')]"),
            caseProcessing = parent.$("[title='" + LocalizationUtils.translate("Case Processing") + "']"),
            caseSubmission = parent.$("[title='" + LocalizationUtils.translate("Submissions") + "']"),
            closeAllTabsBtn = $x("//*[text()='Close All' or text()='すべて閉じる']"),
            activeTab = $("a[role='tab'][aria-selected='true'][class*='slds-context-bar']"),
            multifunctionalMenuButton = ACTIVE_WINDOW_PARENT.$x(".//button[.//*[@data-key='rows']]"),
            noticePopupMessage = $x("//section[@role='alertdialog'][.//h2[text()='" + UIStrings.NOTICE + "']]//li"),
            confirmationPopupMessage = $x("//*[contains(@class, 'modal')][.//header//text()='" + LocalizationUtils.translate(UIStrings.CONFIRMATION) + "']//*[contains(@class, 'modal__content')]");

    private final ElementsCollection tabs = parent.$$x(".//a[@role='tab']"),
            tabsTitle = parent.$$("li.hasActions.active span.title"),
            closeTabButtons = parent.$$x(".//button[contains(@title,'Close')]");

    SelenideElement popUpElement = $x(".//div[contains(@class,'slds-modal__container')][last()]");
    SelenideElement appLauncherBtn1 = $x("//button[contains(@data-aura-class,'salesforceIdentityAppLauncherHeader')]");

    OverlaysComponent overlaysComponent = new OverlaysComponent(ACTIVE_WINDOW_PARENT);

    private SelenideElement getMultifunctionalMenuItem(String option) {
        return ACTIVE_WINDOW_PARENT.$x(".//a[@role='menuitem'][.//text()='" + option + "']");
    }

    @Override
    public AppLauncherOverlay openAppLauncher() {
        appLauncherBtn.click();
        TimeUtils.waitABit();
        viewAll.shouldHave(visible).click();
        return new AppLauncherOverlay();
    }

    @Override
    public boolean isCIOpen() {
        return caseIntake.exists();
    }

    @Override
    public boolean isCPOpen() {
        return caseProcessing.exists();
    }

    @Override
    public boolean isCSOpen() {
        return caseSubmission.exists();
    }

    private boolean isTabSelected(String tab) {
        return getTab(tab).parent().has(cssClass("slds-is-active"));
    }

    private <T> T openTab(String tabName, T tabType) {
        if (!isTabSelected(tabName)) {
            getTab(tabName).parent().click();
        }
        return tabType;
    }

    @Override
    public boolean isTabOpen(String inboxName) {
        waitForHTML();
        return tabsTitle.find(text(inboxName)).is(exist);
    }

    @Override
    public void clickTab(String inboxName) {
        tabsTitle.find(text(inboxName)).execute(jsClick());
    }

    private SelenideElement getTab(String tab) {
        return tabs.find(text(tab)).should(visible);
    }

    public IGlobalHeader waitForTabsLoad() {
        tabs.shouldHave(CollectionCondition.sizeGreaterThan(0));
        return UnifiedPageFactory.getWrappedGlobalHeader();
    }

    @Override
    public IGlobalHeader verifyAppName(String name) {
        appName.shouldBe(visible).shouldHave(exactText(name));
        return this;
    }

    @Override
    public IGlobalHeader verifyTabClosed(String name) {
        tabs.findBy(attribute("title", name)).shouldNotBe(exist);
        return UnifiedPageFactory.getWrappedGlobalHeader();
    }

    @Override
    public IGlobalHeader closeAllTabs(String name) {
        waitForHTML();
        Selenide.sleep(3000);
        if (closeTabButtons.size() > 0) {
            Selenide.actions().keyDown(Keys.SHIFT).sendKeys("w").keyUp(Keys.SHIFT).perform();
            try {
                closeAllTabsBtn.shouldBe(appear, Duration.ofSeconds(10));
                closeAllTabsBtn.execute(jsClick());
//                closeTabButtons.shouldHave(CollectionCondition.size(0));
            } catch (ElementNotFound e) {
                closeTabButtons.forEach(button -> button.execute(jsClick()));
            }
        }
        return this;
    }

    @Override
    public IGlobalHeader closeAllTabs() {
        Selenide.actions().sendKeys(Keys.TAB).perform();
        Selenide.actions().keyDown(Keys.SHIFT).sendKeys("w").keyUp(Keys.SHIFT).perform();
        try {
            closeAllTabsBtn.shouldBe(appear, TIMEOUT_XL);
            closeAllTabsBtn.execute(jsClick());
        } catch (ElementNotFound e) {
            //
        }
        return UnifiedPageFactory.getWrappedGlobalHeader();
    }

    @Override
    public void refreshActiveTab() {
        SelenideElement dropdownOfActiveTab = activeTab.$x(".//ancestor::li//div[contains(@class, 'slds-dropdown-trigger')]");
        dropdownOfActiveTab.click();
        dropdownOfActiveTab.$("li[title='" + LocalizationUtils.translate("Refresh Tab") + "'] a").click();
        waitForHTML();
        WaitUtils.waitForSpinnerToDisappear();
    }

    public IIntakeItemCreation openIntakeItemPage() {
        openCaseIntakeApp();
        new GlobalHeader().closeAllTabs();
        open(IntakeItemCreation.NEWINTAKE_URL);
        return CaseIntakePageFactory.getIntakeCreationPage();
    }

    public IIntakeItemCreation openCaseIntakeApp() {
        closePopUpIfPresent();
        GlobalHeader globalHeader = new GlobalHeader();
        SelenideElement appName = $x("//*[contains(@class,'appName')]");
        String expectedAppName = LocalizationUtils.translate(SfAppName.CASE_INTAKE.getValue());
        if (!Objects.equals(appName.getText(), expectedAppName)) {
            globalHeader.openAppLauncher().openApplication(expectedAppName);
            globalHeader.verifyAppName(expectedAppName);
        }
        globalHeader.closeAllTabs();
        return CaseIntakePageFactory.getIntakeCreationPage();
    }

    @Override
    public IGlobalHeader closePopUpIfPresent() {
        TimeUtils.tryWaitUntil(() -> popUpElement.isDisplayed(), TIMEOUT_L);
        TimeUtils.tryWaitUntil(() -> !popUpElement.isDisplayed(), TIMEOUT_M);
        if (popUpElement.isDisplayed()) {
            popUpElement.$x(".//button[@title='Close' or text() = '" + LocalizationUtils.translate(Button.CLOSE.getName()) + "' or @title='OK' or @name='OK']").shouldBe(enabled).execute(jsClick());
        }
        return UnifiedPageFactory.getWrappedGlobalHeader();
    }

    @Override
    public IInboxItemRecordPage navigateToInboxById(String inboxId) {
        String inboxUrl = WebDriverRunner.getWebDriver().getCurrentUrl().replaceAll("(force.com/lightning).*", "$1/r/" + InboxFields.INBOX_SOBJECT_NAME + "/" + inboxId + "/view");
        WebDriverRunner.getWebDriver().navigate().to(inboxUrl);
        UnifiedPageFactory.getWrappedInboxItemRecord().waitUntilLoaded();
        return CaseIntakePageFactory.getWrappedInboxItemRecord();
    }

    @Override
    public ICaseDetails navigateToIntakeById(String intakeId) {
        String intakeUrl = WebDriverRunner.getWebDriver().getCurrentUrl().replaceAll("(force.com/lightning/).*", "$1r/" + IntakeFields.INTAKE_SOBJECT_NAME + "/" + intakeId + "/view");
        WebDriverRunner.getWebDriver().navigate().to(intakeUrl);
        TimeUtils.waitABit(TIMEOUT_L);
        return UnifiedPageFactory.getCaseDetailsPage();
    }

    @Override
    public ICaseDetails navigateToCaseById(String caseId) {
        String caseUrl = WebDriverRunner.getWebDriver().getCurrentUrl().replaceAll("(force.com/lightning/).*", "$1r/" + CaseFields.CASE_SOBJECT_NAME + "/" + caseId + "/view");
        WebDriverRunner.getWebDriver().navigate().to(caseUrl);
        TimeUtils.waitABit(TIMEOUT_L);
        CaseProcessingPageFactory.getCaseDetailsPage().waitUntilLoaded();
        return UnifiedPageFactory.getCaseDetailsPage();
    }

    @Override
    public ILocalCaseItemsPage navigateToLocalCaseItemsPage() {
        String localCaseListUrl = WebDriverRunner.getWebDriver().getCurrentUrl().replaceAll("(force.com/lightning/).*", "$1o/" + CSRLocalFields.CSR_LOCAL_SOBJECT_NAME + "/list");
        WebDriverRunner.getWebDriver().navigate().to(localCaseListUrl);
        TimeUtils.waitABit(TIMEOUT_L);
        UnifiedPageFactory.getLocalCaseItemsPage().waitUntilLoaded();
        return UnifiedPageFactory.getLocalCaseItemsPage();
    }

    @Override
    public AppLauncherOverlay openAppLauncherOnly() {
        appLauncherBtn1.shouldBe(visible, Duration.ofSeconds(45)).click();
        Selenide.sleep(5000);
        SelenideElement appLauncherPopup = $x("//div/one-app-launcher-menu");
        while (!appLauncherPopup.isDisplayed()) {
            appLauncherBtn1.shouldBe(visible, Duration.ofSeconds(15)).click();
        }
        appLauncherPopup.shouldBe(visible, Duration.ofSeconds(15));
        return new AppLauncherOverlay();
    }

    public String getAppName() {
        return appName.shouldBe(visible, Duration.ofSeconds(30)).getText();
    }

    @Override
    public IGlobalHeader openApp(String appName) {
        if (!getAppName().equals(LocalizationUtils.translate(appName))) {
            openAppLauncher().openApplication(appName);
        }
        verifyAppName(LocalizationUtils.translate(appName));
        WebDriverRunner.getWebDriver().manage().window().maximize();
        return UnifiedPageFactory.getWrappedGlobalHeader();
    }

    @Override
    public ICaseDetails navigateToCaseByIdAndAssignToSelf(String caseId) {
        navigateToCaseById(caseId)
                .assignToSelfIfAddProductButtonIsAbsent();
        return UnifiedPageFactory.getCaseDetailsPage();
    }

    @Override
    public IGlobalHeader closeActiveSubtabForCI() {
        ElementsCollection closeSubtabButtons = Selenide.$$x("//div[@aria-label][contains(@class, 'sub-tab')]//button[contains(@title,'" + LocalizationUtils.translate(UIStrings.CLOSE) + "') or .//*[@data-key='close']]").filter(Condition.visible);
        int closeSubTabButtonsInitialSize = closeSubtabButtons.size();
        for (int i = 0; i < 5; i++) {
            closeSubtabButtons.get(closeSubtabButtons.size() - 1).click(ClickOptions.usingJavaScript());
            TimeUtils.waitABit(TIMEOUT_L);
            if (closeSubtabButtons.size() < closeSubTabButtonsInitialSize) {
                break;
            }
        }
        waitForHTML();
        return UnifiedPageFactory.getWrappedGlobalHeader();
    }

    @Override
    public IGlobalHeader openMultifunctionalMenuAndClickMenuItem(String menuItem) {
        waitForHTML();
        multifunctionalMenuButton.shouldBe(exist, TIMEOUT_XXL).scrollIntoView(SeleniumUtils.INLINE_CENTER).shouldBe(interactable).execute(JavaScriptFunction.jsClick());
        for (int i = 0; i < 5; i++) {
            if (getMultifunctionalMenuItem(LocalizationUtils.translate(menuItem)).isDisplayed()) {
                getMultifunctionalMenuItem(LocalizationUtils.translate(menuItem))
                        .shouldBe(visible)
                        .shouldBe(enabled,Duration.ofSeconds(30))
                        .execute(jsClick());
                break;
            }
            if (multifunctionalMenuButton.exists() && multifunctionalMenuButton.isDisplayed()) {
                multifunctionalMenuButton.click(ClickOptions.usingJavaScript());
            }
        }
        waitForHTML();
        return UnifiedPageFactory.getWrappedGlobalHeader();
    }

    @Override
    public IGlobalHeader waitUntilCreateNewCaseMultifunctionalMenuItemExists() {
        for (int i = 0; i < 25; i++) {
            if (getMultifunctionalMenuItem(LocalizationUtils.translate(Button.CREATE_NEW_CASE.getName())).exists()) {
                return UnifiedPageFactory.getWrappedGlobalHeader();
            }
            TimeUtils.waitABit(TIMEOUT_L);
        }
        return UnifiedPageFactory.getWrappedGlobalHeader();
    }

    @Override
    public IGlobalHeader openMultifunctionalMenuAndVerifyMenuItems(String menuItem, boolean isDisplayed) {
        multifunctionalMenuButton.shouldBe(exist, TIMEOUT_XXL).scrollIntoView(SeleniumUtils.INLINE_CENTER).shouldBe(interactable).click(ClickOptions.usingJavaScript());
        Assert.assertEquals(getMultifunctionalMenuItem(LocalizationUtils.translate(menuItem)).isDisplayed(), isDisplayed, "Element is not as expected");
        Assert.assertEquals(getMultifunctionalMenuItem(LocalizationUtils.translate(menuItem)).exists(), isDisplayed, "Element is not as expected");
        multifunctionalMenuButton.shouldBe(exist, TIMEOUT_XXL).scrollIntoView(SeleniumUtils.INLINE_CENTER).shouldBe(interactable).click(ClickOptions.usingJavaScript());
        return UnifiedPageFactory.getWrappedGlobalHeader();
    }

    @Override
    public ITaskOverlay openTaskOverlay() {
        multifunctionalMenuButton.shouldBe(exist, TIMEOUT_XXL).click(ClickOptions.usingJavaScript());
        for (int i = 0; i < 5; i++) {
            if (getMultifunctionalMenuItem(LocalizationUtils.translate(UIStrings.NEW_TASK)).isDisplayed()) {
                getMultifunctionalMenuItem(LocalizationUtils.translate(UIStrings.NEW_TASK)).shouldBe(visible).click(ClickOptions.usingJavaScript());
                break;
            }
            multifunctionalMenuButton.click(ClickOptions.usingJavaScript());
        }
        return CaseIntakePageFactory.getWrappedTaskOverlay();
    }

    @Override
    public IQueryLetterOverlay openMultifunctionalMenuAndClickSendQueryLetter() {
        openMultifunctionalMenuAndClickMenuItem(UIStrings.SEND_QUERY_LETTER);
        UnifiedPageFactory.getWrappedGlobalHeader()
                        .clickOkOnConfirmationPopUpIfPresent();
        return UnifiedPageFactory.getQueryLetterOverlay();
    }
    @Override
    public IJustificationWarningOverlay openMultifunctionalMenuAndClickOnHold() {
        openMultifunctionalMenuAndClickMenuItem(UIStrings.ON_HOLD);
        try {
            WaitUtils.waitForSpinnerToDisappear(10000);
        }
        catch (ElementShould e){
            UnifiedPageFactory.getJustificationWarningOverlay(LocalizationUtils.translate(UIStrings.HOLD_JUSTIFICATION)).closeDialog();
            multifunctionalMenuButton.shouldBe(exist, TIMEOUT_XXL).scrollIntoView(SeleniumUtils.INLINE_CENTER).shouldBe(interactable).execute(JavaScriptFunction.jsClick());
            getMultifunctionalMenuItem(LocalizationUtils.translate(UIStrings.ON_HOLD))
                    .shouldBe(visible)
                    .shouldBe(enabled,Duration.ofSeconds(30))
                    .execute(jsClick());
        }
        return UnifiedPageFactory.getJustificationWarningOverlay(LocalizationUtils.translate(UIStrings.HOLD_JUSTIFICATION));
    }

    @Override
    public IMarkAsInvalidOverlay openMultifunctionalMenuAndClickMarkAsInvalid() {
        openMultifunctionalMenuAndClickMenuItem(LocalizationUtils.translate(UIStrings.MARK_AS_INVALID));
        return CaseIntakePageFactory.getWrappedMarkAsInvalidOverlay();
    }

    @Override
    public IRouteCaseBackwardsOverlay openMultifunctionalMenuAndClickRouteCaseBackwards() {
        openMultifunctionalMenuAndClickMenuItem(LocalizationUtils.translate(UIStrings.ROUTE_CASE_BACKWARDS));
        UnifiedPageFactory.getWrappedGlobalHeader().clickOkOnConfirmationPopUpIfPresent();
        return UnifiedPageFactory.getRouteCaseBackwardsOverlay();
    }

    @Override
    public IGlobalHeader openMultifunctionalMenuAndVerifyIfMenuItemExists(String menuItem, boolean shouldExist) {
        multifunctionalMenuButton.shouldBe(exist, TIMEOUT_XXL).click(ClickOptions.usingJavaScript());
        for (int i = 0; i < 5; i++) {
            if (getMultifunctionalMenuItem(LocalizationUtils.translate(menuItem)).exists() == shouldExist) {
                break;
            }
            TimeUtils.waitABit(TIMEOUT_L);
            multifunctionalMenuButton.click(ClickOptions.usingJavaScript());
        }
        Assert.assertEquals(getMultifunctionalMenuItem(LocalizationUtils.translate(menuItem)).exists(), shouldExist, "Expected condition does not match for menu item " + menuItem);
        return UnifiedPageFactory.getWrappedGlobalHeader();
    }

    @Override
    public IGlobalHeader switchToNewTab() {
        int newTabIndex = getWebDriver().getWindowHandles().size() - 1;
        Selenide.switchTo().window(newTabIndex);
        getWebDriver().getPageSource();
        return UnifiedPageFactory.getWrappedGlobalHeader();
    }

    @Override
    public ICaseProcessingComponents closeAllActiveSubtabsExceptFirst() {
        ElementsCollection tabCloseButton = ACTIVE_WINDOW_PARENT.$x(".//ancestor::section[contains(@class,\"tabContent\")]").$$x(".//div[contains(@aria-label,'Subtabs')]//button[contains(@title,'Close')]");
        while (tabCloseButton.size() > 0) {
            JavaScriptFunction.waitForPageLoadNew();
            ACTIVE_WINDOW_PARENT.$x(".//ancestor::section[contains(@class,\"tabContent\")]").$x(".//div[contains(@aria-label,'Subtabs')]//button[contains(@title,'Close')]").shouldBe(visible, TimeUtils.TIMEOUT_XL).click();
            Selenide.sleep(3000);
        }
        tabCloseButton.shouldHave(size(0), TimeUtils.TIMEOUT_XL);
        return CaseProcessingPageFactory.getCaseProcessingComponents();
    }

    @Override
    public IGlobalHeader verifyIfToastPopupIsPresent(String message, boolean shouldBePresent) {
        SelenideElement toastPopUp = $x(".//div[contains(@class, 'toastContent')]//span[contains(@class, 'toastMessage') and (contains(text(), '" + message + "'))]");
        TimeUtils.tryWaitUntil(() -> toastPopUp.exists(), TIMEOUT_XXL);
        Assert.assertEquals(toastPopUp.exists(), shouldBePresent, "Toast popup state is not as expected");
        return UnifiedPageFactory.getWrappedGlobalHeader();
    }

    @Override
    public IGlobalHeader verifyNoticePopupMessage(String value) {
        noticePopupMessage.shouldBe(Condition.exist, TimeUtils.TIMEOUT_XL).shouldHave(text(value));
        return UnifiedPageFactory.getWrappedGlobalHeader();
    }
    @Override
    public boolean verifyIfNoticeIsDisplayed(boolean shouldBeDisplayed) {
        TimeUtils.tryWaitUntil(()->noticePopupMessage.isDisplayed() == shouldBeDisplayed);
        return noticePopupMessage.isDisplayed();
    }
    @Override
    public IProductFullViewEdit clickCloseOnNoticePopUp() {
        overlaysComponent.clickButton(LocalizationUtils.translate(UIStrings.CLOSE));
        return UnifiedPageFactory.getProductFullViewEdit();
    }

    @Override
    public IGlobalHeader verifyConfirmationPopupMessage(String value) {
        confirmationPopupMessage.shouldBe(Condition.exist, TimeUtils.TIMEOUT_XL).shouldHave(text(value));
        return UnifiedPageFactory.getWrappedGlobalHeader();
    }

    @Override
    public IProductFullViewEdit clickYesOnConfirmationPopUp() {
        overlaysComponent.clickButton(LocalizationUtils.translate(UIStrings.YES));
        return UnifiedPageFactory.getProductFullViewEdit();
    }

    @Override
    public IProductFullViewEdit clickNoOnConfirmationPopUp() {
        overlaysComponent.clickButton(LocalizationUtils.translate(UIStrings.NO));
        return UnifiedPageFactory.getProductFullViewEdit();
    }

    @Override
    public IProductFullViewEdit clickOkOnConfirmationPopUpIfPresent() {
        TimeUtils.tryWaitUntil(() -> overlaysComponent.checkIfButtonExists(UIStrings.OK), TIMEOUT_L);
        if (overlaysComponent.checkIfButtonExists(UIStrings.OK)) {
            overlaysComponent.clickButton(UIStrings.OK);
        }
        return UnifiedPageFactory.getProductFullViewEdit();
    }

    @Override
    public ICPDBrowserOverlay clickCloseNoticePopUp() {
        overlaysComponent.clickButton(LocalizationUtils.translate(UIStrings.CLOSE));
        return UnifiedPageFactory.getCPDBrowserOverlay();
    }
}