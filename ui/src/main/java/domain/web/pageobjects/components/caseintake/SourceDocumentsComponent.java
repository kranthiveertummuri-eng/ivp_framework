package domain.web.pageobjects.components.caseintake;

import com.codeborne.selenide.Selenide;
import com.codeborne.selenide.SelenideElement;
import com.codeborne.selenide.WebDriverRunner;
import data.SystemProperties;
import data.constans.UIStrings;
import data.enums.caseintake.ItemStatus;
import domain.web.page_objects_unified.overlays.ISelectSourceDocumentOverlay;
import domain.web.page_objects_unified.pages.IDocumentViewerPage;
import domain.web.page_objects_unified.pages.UnifiedPageFactory;
import domain.web.pageobjects.components.grid.Grid;
import domain.web.pageobjects.components.grid.GridLocator;
import domain.web.pageobjects.components.grid.Row;
import domain.web.pageobjects.overlays.caseintake.*;
import domain.web.pageobjects.overlays.caseintake.itemoverlay.ITranslationOverlay;
import domain.web.pageobjects.pages.CaseIntakePageFactory;
import domain.web.pageobjects.pages.caseintake.inboxitemrecordpage.IInboxItemRecordPage;
import domain.web.pageobjects.pages.caseintake.inboxitems.IInboxItemsPage;
import domain.web.pageobjects.pages.caseintake.intakeitemrecordpage.IIntakeItemRecordPage;
import domain.web.pageobjects.pages.caseintake.redactformpage.recognizeformpage.IRedactFormPage;
import org.openqa.selenium.By;
import org.openqa.selenium.Dimension;
import org.openqa.selenium.Point;
import org.testng.Assert;
import utils.JavaScriptFunction;
import utils.LocalizationUtils;
import utils.SeleniumUtils;
import utils.TimeUtils;

import java.time.Duration;
import java.util.List;

import static com.codeborne.selenide.Condition.*;
import static com.codeborne.selenide.Selenide.$$x;
import static com.codeborne.selenide.Selenide.$x;
import static data.enums.caseintake.Button.*;
import static data.enums.caseintake.SDTableColumns.*;
import static org.testng.Assert.assertEquals;
import static utils.JavaScriptFunction.*;
import static utils.SeleniumUtils.*;
import static utils.WaitUtils.waitForSpinnerToDisappear;

public class SourceDocumentsComponent<T> implements ISourceDocumentsComponent<T> {
    private final T page;
    private final SelenideElement parent, sourceDocumentsParent, documentProcessingButton, markAsInvalidButton,
            reprocessButton, redactBtnTooltip, markAsValidButton, protectedAllCheckbox, tablePlaceholder,
            triageAccept, triageReject, dvrReport, sourceDocumentGrid, sourceDocumentsActionsParent;
    private final String lightningLocator = ".//lightning-input//*[@class='slds-checkbox_on']",
            inputLocator = ".//input",
            radioBtnLocator = ".//input[@type='radio']",
            checkboxLocator = ".//input[@type='checkbox']",
            imageLocator = ".//lightning-formatted-rich-text[@title]",
            eyeButton = ".//button[@title='Preview']",
            pencilButton = ".//span/button[@title='Edit']",
            e2BViewerIcon = ".//span[@title = 'E2B Viewer is available']";

    private final By gridParent = By.cssSelector("div[class=slds-card]");

    private final Grid grid = new Grid(GridLocatorProvider.getSDGrid(), gridParent);

    public SourceDocumentsComponent(SelenideElement parent, T page) {
        this.parent = parent;
        this.page = page;
        this.sourceDocumentGrid = parent.$("div.slds-scrollable.slds-grow." + SystemProperties.NAMESPACE_CI + "DynamicTable");
        this.sourceDocumentsParent = parent.$x(".//lst-dynamic-related-list");
        this.sourceDocumentsActionsParent = parent.$x(".//flexipage-component2[@data-component-id ='SourceGroupList']/..//flexipage-component2[@data-component-id ='SourceDocumentActions']");
        this.documentProcessingButton = sourceDocumentsActionsParent.$$x(".//button").findBy(text(LocalizationUtils.translate(UIStrings.SEND_FOR_PROCESSING)));
        this.markAsInvalidButton = sourceDocumentsParent.$x(".//button[@aria-expanded='true']").closest("th").$x(".//span[text()='Mark as Invalid']").closest("a");
        this.reprocessButton = sourceDocumentsParent.$x(".//button[@aria-expanded='true']").closest("th").$x(".//span[text()='Reprocess']").closest("a");
        this.redactBtnTooltip = sourceDocumentsParent.$x(".//div[contains(@class,'c-popover-content')]");
        this.markAsValidButton = sourceDocumentsParent.$x(".//button[@aria-expanded='true']").closest("th").$x(".//span[text()='Mark as Valid']").closest("a");
        this.protectedAllCheckbox = sourceDocumentsParent.$x(".//input[@name = 'Protectall']");
        this.tablePlaceholder = sourceDocumentsParent.$("divpcint-table-placeholder");
        this.triageAccept = sourceDocumentsParent.$x(".//button[@aria-expanded='true']").closest("th").$x(".//span[text()='Triage Accept']").closest("a");
        this.triageReject = sourceDocumentsParent.$x(".//button[@aria-expanded='true']").closest("th").$x(".//span[text()='Triage Reject']").closest("a");
        this.dvrReport = sourceDocumentsParent.$x(".//img[@title='" + LocalizationUtils.translate("DVR Generated") + "']");
    }

    @Override
    public IAffiliateCompleteOverlay openAffiliateComplete() {
        getButtonByName(sourceDocumentsParent, AFFILIATE_COMPLETE).shouldBe(enabled).execute(jsClick());
        return CaseIntakePageFactory.getWrappedAffiliateCompletenOverlay();
    }

    @Override
    public IAddToAllGroupsOverlay openAddToAllGroups() {
        return CaseIntakePageFactory.getWrappedAddToAllGroupsOverlay();
    }

    @Override
    public ISelectSourceDocumentOverlay sendDocumentsOnProcessing() {
        documentProcessingButton.shouldBe(enabled).execute(jsClick());
        waitForSpinnerToDisappear();
        return UnifiedPageFactory.getSelectSourceDocumentOverlay();
    }

    @Override
    public ITranslationOverlay sendDocumentsOnTranslation() {
        documentProcessingButton.shouldBe(enabled).execute(jsClick());
        waitForSpinnerToDisappear();
        return CaseIntakePageFactory.getTranslationOverlay();
    }

    @Override
    public IInboxItemRecordPage verifyDocumentProcessingButtonDisabled() {
        documentProcessingButton.shouldBe(disabled);
        return CaseIntakePageFactory.getWrappedInboxItemRecord();
    }

    @Override
    public ISourceDocumentsComponent<T> verifyUploadButtonEnabled(boolean isEnabled) {
        verifyElementEnabled(getButtonByName(sourceDocumentsActionsParent, UPLOAD), isEnabled);
        return this;
    }

    @Override
    public ISourceDocumentsComponent<T> verifySendForProcessingEnabled(boolean isEnabled) {
        verifyElementEnabled(getButtonByName(sourceDocumentsActionsParent, SEND_FOR_PROCESS), isEnabled);
        return this;
    }

    @Override
    public ISourceDocumentsComponent<T> verifyIsUploadButtonExist(boolean state) {
        verifyElementExist(getButtonByName(sourceDocumentsActionsParent, UPLOAD), state);
        return CaseIntakePageFactory.getWrappedSourceDocumentsComponent(parent, page);
    }

    @Override
    public ISourceDocumentsComponent<T> verifyDocumentProcessingButtonExist(boolean state) {
        verifyElementExist(documentProcessingButton, state);
        return CaseIntakePageFactory.getWrappedSourceDocumentsComponent(parent, page);
    }

    @Override
    public ISourceDocumentsComponent<T> verifyAffiliateCompleteButtonExist(boolean state) {
        getButtonByName(sourceDocumentsParent, AFFILIATE_COMPLETE).shouldNotBe(exist);
        return CaseIntakePageFactory.getWrappedSourceDocumentsComponent(parent, page);
    }

    @Override
    public ISourceDocumentsComponent<T> verifyRedactButtonExist(boolean state) {
        verifyElementExist(getButtonByName(sourceDocumentsParent, REDACT), state);
        return CaseIntakePageFactory.getWrappedSourceDocumentsComponent(parent, page);
    }

    @Override
    public ISourceDocumentsComponent<T> verifyRedactButtonEnabled(boolean isEnabled) {
        verifyElementEnabled(getButtonByName(sourceDocumentsParent, REDACT), isEnabled);
        return this;
    }

    @Override
    public IRedactFormPage openRedactForm() {
        getButtonByName(sourceDocumentsParent, REDACT).execute(jsClick());
        return CaseIntakePageFactory.getWrappedRedactFormPage();
    }

    @Override
    public ISourceDocumentsComponent<T> verifyDocumentProcessingButtonEnabled(boolean isEnabled) {
        verifyElementEnabled(documentProcessingButton, isEnabled);
        return this;
    }

    @Override
    public IInboxItemsPage clickOnCheckForProcessingCheckbox(Row row) {
        grid.jsClickOnCell(row, SEND_FOR_PROCESSING.getColumn(), inputLocator);
        return CaseIntakePageFactory.getWrappedInboxItems();
    }

    @Override
    public IInboxItemsPage clickOnCheckForProcessingCheckbox(String documentName) {
        getCellElementOfDocumentForColumn(documentName, SEND_FOR_PROCESSING.getColumn())
                .$("input").execute(jsClick());
        return CaseIntakePageFactory.getWrappedInboxItems();
    }

    @Override
    public IInboxItemsPage clickOnTranslateCheckbox(Row row) {
        grid.jsClickOnCell(row, IS_TRANSLATION_REQUIRED.getColumn(), inputLocator);
        return CaseIntakePageFactory.getWrappedInboxItems();
    }

    @Override
    public IInboxItemsPage clickOnTranslateCheckbox(String documentName) {
        getCellElementOfDocumentForColumn(documentName, IS_TRANSLATION_REQUIRED.getColumn())
                .$("input").execute(jsClick());
        return CaseIntakePageFactory.getWrappedInboxItems();
    }

    @Override
    public ISourceDocumentsComponent<T> clickOnProtectedToggle(Row row) {
        waitForHTML();
        grid.jsClickOnCell(row, PROTECTED.getColumn(), inputLocator);
        waitForHTML();
        return this;
    }

    @Override
    public ISourceDocumentsComponent<T> clickOnProtectedToggle(String documentName) {
        waitForHTML();
        getCellElementOfDocumentForColumn(documentName, PROTECTED.getColumn())
                .$("input")
                .execute(jsClick());
        waitForHTML();
        return this;
    }

    @Override
    public ISourceDocumentsComponent<T> clickOnDVRReport() {
        waitForHTML();
        dvrReport.shouldBe(visible, Duration.ofSeconds(30)).execute(jsClick());
        Selenide.sleep(5000);
        Selenide.switchTo().window(1);
        waitForHTML();
        return this;
    }


    @Override
    public ISourceDocumentsComponent<T> clickOnProtectedAllToggle() {
        waitForHTML();
        protectedAllCheckbox.execute(jsClick());
        waitForHTML();
        return this;
    }

    @Override
    public ISourceDocumentsComponent<T> isOnProtectedAllToggleDisabled(boolean isDisabled) {
        waitForHTML();
        assertEquals(protectedAllCheckbox.is(disabled), isDisabled);
        waitForHTML();
        return this;
    }

    @Override
    public ISourceDocumentsComponent<T> isOnProtectedAllToggleChecked(boolean isChecked) {
        waitForHTML();
        assertEquals(protectedAllCheckbox.is(checked), isChecked);
        waitForHTML();
        return this;
    }

    @Override
    public IInboxItemsPage addToAllGroups(Row row) {
        grid.jsClickOnCell(row, ADD_TO_ALL_GROUPS.getColumn(), inputLocator);
        return CaseIntakePageFactory.getWrappedInboxItems();
    }

    @Override
    public IInboxItemsPage verifySendForProcessingEnabled(Row row, boolean isEnabled) {
        grid.getCellElement(row, SEND_FOR_PROCESSING.getColumn(), inputLocator).shouldBe(isEnabled ? enabled : disabled);
        return CaseIntakePageFactory.getWrappedInboxItems();
    }

    @Override
    public IInboxItemsPage verifySendForProcessingEnabled(String documentName, boolean isEnabled) {
        getCellElementOfDocumentForColumn(documentName, SEND_FOR_PROCESSING.getColumn())
                .$("input")
                .shouldBe(isEnabled ? enabled : disabled);
        return CaseIntakePageFactory.getWrappedInboxItems();
    }

    @Override
    public IInboxItemsPage verifyIsColumnExist(String column, boolean state) {
        grid.verifyIsColumnExist(column, state);
        return CaseIntakePageFactory.getWrappedInboxItems();
    }

    @Override
    public ISourceDocumentsComponent verifyProtectedToggleSwitchedOn(Row row, boolean isSwitchedOn) {
        SeleniumUtils.verifyCheckboxChecked(grid.getCellElement(row, PROTECTED.getColumn(), checkboxLocator), isSwitchedOn);
        return this;
    }

    @Override
    public ISourceDocumentsComponent verifyDocumentValidityStatus(Row row, boolean isValid) {
        String status = isValid ? "Valid" : "Invalid";
        String image = isValid ? "Icon_Check" : "invalid.png";
        SeleniumUtils.verifyElementContainsAttribute(grid.getCellElement(row, DOCUMENT_VALIDITY.getColumn(), imageLocator).$x(".//img[@alt]"), "src", image);
        SeleniumUtils.verifyElementAttribute(grid.getCellElement(row, DOCUMENT_VALIDITY.getColumn(), imageLocator), "title", status);
        return this;
    }

    @Override
    public IInboxItemsPage verifyAddToAllGroupsToggleSwitchedOn(Row row, boolean isSwitchedOn) {
        SeleniumUtils.verifyCheckboxChecked(grid.getCellElement(row, ADD_TO_ALL_GROUPS.getColumn(), lightningLocator), isSwitchedOn);
        return CaseIntakePageFactory.getWrappedInboxItems();
    }

    @Override
    public IInboxItemsPage verifyProtectedAllToggleSwitched(boolean isSwitchedOn) {
        verifyCheckboxChecked(protectedAllCheckbox, isSwitchedOn);
        return CaseIntakePageFactory.getWrappedInboxItems();
    }

    @Override
    public IInboxItemsPage verifyProtectedAllToggleDisabled(boolean isEnabled) {
        verifyElementEnabled(protectedAllCheckbox, isEnabled);
        return CaseIntakePageFactory.getWrappedInboxItems();
    }

    @Override
    public IInboxItemsPage verifyProtectedToggleEnabled(Row row, boolean isEnabled) {
        grid.getCellElement(row, PROTECTED.getColumn(), checkboxLocator).shouldBe(isEnabled ? enabled : disabled);
        return CaseIntakePageFactory.getWrappedInboxItems();
    }

    @Override
    public IInboxItemsPage verifyIsProtectedToggleReadOnly(Row row, boolean state) {
        grid.getCellElement(row, PROTECTED.getColumn(), lightningLocator).parent().$(".slds-checkbox_faux")
                .shouldHave(cssValue("pointer-events", state ? "auto" : "none"));
        return CaseIntakePageFactory.getWrappedInboxItems();
    }

    @Override
    public IInboxItemRecordPage verifySDDetails(Row row) {
        waitForHTML();
        grid.verifyRowPresent(row);
        return CaseIntakePageFactory.getWrappedInboxItemRecord();
    }

    @Override
    public IInboxItemRecordPage verifyMarkAsInvalidButtonEnabled(Row row, boolean isEnabled) {
        expandActions(row);
        markAsInvalidButton.shouldHave(attribute("aria-disabled", String.valueOf(!isEnabled)));
        return CaseIntakePageFactory.getWrappedInboxItemRecord();
    }

    @Override
    public IInboxItemRecordPage verifyMarkAsValidButtonEnabled(Row row, boolean isEnabled) {
        expandActions(row);
        markAsValidButton.shouldHave(attribute("aria-disabled", String.valueOf(!isEnabled)));
        return CaseIntakePageFactory.getWrappedInboxItemRecord();
    }

    @Override
    public IInboxItemRecordPage verifySDTableColumns(List<String> columns) {
        List<String> attributes = sourceDocumentsParent.$$x(".//thead//th[@aria-label]").attributes("aria-label");
        Assert.assertTrue(attributes.containsAll(columns));
        return CaseIntakePageFactory.getWrappedInboxItemRecord();
    }

    @Override
    public String getCreatedDate(Row row) {
        return grid.getTextFromCellElement(row, "Created Date");
    }

    @Override
    public IInboxItemRecordPage verifySDTableColumnsMissing(List<String> columns) {
        grid.verifyColumnsMissing(columns);
        return CaseIntakePageFactory.getWrappedInboxItemRecord();
    }

    @Override
    public IInboxItemRecordPage verifyDocMissingInSDGrid(Row row) {
        grid.verifyRowMissing(row);
        return CaseIntakePageFactory.getWrappedInboxItemRecord();
    }

    @Override
    public IInboxItemRecordPage expandActions(Row row) {
        if (!isActionsExpanded(row)) {
            grid.jsClickOnElementInRow(row, new GridLocator(By.cssSelector("button[aria-expanded]")));
        }
        return CaseIntakePageFactory.getWrappedInboxItemRecord();
    }

    @Override
    public IMarkAsInvalidSDOverlay markAsInvalid(Row row) {
        markAsInvalidButton.execute(jsClick());
        return CaseIntakePageFactory.getWrappedMarkAsInvalidSDOverlay();
    }

    @Override
    public IMarkAsInvalidSDOverlay markAsValid(Row row) {
        markAsValidButton.execute(jsClick());
        return CaseIntakePageFactory.getWrappedMarkAsInvalidSDOverlay();
    }

    @Override
    public IInboxItemsPage triageAccept(Row row) {
        triageAccept.execute(jsClick());
        return CaseIntakePageFactory.getWrappedInboxItems();
    }

    @Override
    public IInboxItemsPage triageReject(Row row) {
        triageReject.execute(jsClick());
        return CaseIntakePageFactory.getWrappedInboxItems();
    }

    @Override
    public IMarkAsInvalidSDOverlay getMarkAsInvalidOverlay() {
        return CaseIntakePageFactory.getWrappedMarkAsInvalidSDOverlay();
    }

    @Override
    public ISourceDocumentsComponent<T> verifyAffiliateCompleteButtonEnabled(boolean isEnabled) {
        verifyElementEnabled(getButtonByName(sourceDocumentsParent, AFFILIATE_COMPLETE), isEnabled);
        return CaseIntakePageFactory.getWrappedSourceDocumentsComponent(parent, page);
    }

    @Override
    public ISourceDocumentsComponent<T> verifySelectForPreviewingCheckboxEnabled(Row row, boolean isEnabled) {
        grid.getCellElement(row, SELECT_FOR_PREVIEWING.getColumn(), radioBtnLocator).shouldBe(isEnabled ? enabled : disabled);
        return this;
    }

    @Override
    public ISourceDocumentsComponent<T> verifySelectForPreviewingCheckboxChecked(Row row, boolean isChecked) {
        grid.getCellElement(row, SELECT_FOR_PREVIEWING.getColumn(), radioBtnLocator).shouldBe(isChecked ? checked : not(checked));
        return this;
    }

    @Override
    public ISourceDocumentsComponent<T> verifyIsRedactedCheckboxEnabled(Row row, boolean isEnabled) {
        grid.getCellElement(row, IS_REDACTED.getColumn(), checkboxLocator).shouldBe(isEnabled ? enabled : disabled);
        return this;
    }

    @Override
    public ISourceDocumentsComponent<T> openE2BViewer(Row row) {
        grid.getElementInRow(row, eyeButton).shouldBe(visible).execute(jsClick());
        return this;
    }

    @Override
    public ISourceDocumentsComponent<T> isE2BViewerIconDisplayed(Row row, boolean isDisplayed) {
        grid.getElementInRow(row, e2BViewerIcon).should(isDisplayed ? visible : not(visible));
        return CaseIntakePageFactory.getWrappedSourceDocumentsComponent(parent, page);
    }

    @Override
    public ISourceDocumentsComponent<T> verifyIsTranslationRequiredCheckboxEnabled(Row row, boolean isEnabled) {
        grid.getCellElement(row, IS_TRANSLATION_REQUIRED.getColumn(), checkboxLocator).shouldBe(isEnabled ? enabled : disabled);
        return this;
    }

    @Override
    public ISourceDocumentsComponent<T> verifyIsTranslationRequiredCheckboxEnabled(String documentName, boolean isEnabled) {
        getCellElementOfDocumentForColumn(documentName, IS_TRANSLATION_REQUIRED.getColumn())
                .$("input")
                .shouldBe(isEnabled ? enabled : disabled);
        return this;
    }

    @Override
    public IInboxItemRecordPage verifyReprocessButtonEnabled(Row row, boolean isEnabled) {
        expandActions(row);
        reprocessButton.shouldHave(attribute("aria-disabled", String.valueOf(!isEnabled)));
        return CaseIntakePageFactory.getWrappedInboxItemRecord();
    }

    @Override
    public ISourceDocumentsComponent<T> verifyAddToAllGroupsToggleEnabled(Row row, boolean isEnabled) {
        grid.getCellElement(row, ADD_TO_ALL_GROUPS.getColumn(), checkboxLocator).shouldBe(isEnabled ? enabled : disabled);
        return this;
    }

    @Override
    public IRedactOverlay checkIsRedactedCheckbox(Row row) {
        grid.jsClickOnCell(row, IS_REDACTED.getColumn(), checkboxLocator);
        return CaseIntakePageFactory.getRedactOverlay();
    }

    @Override
    public ISourceDocumentsComponent<T> verifyIsRedactedChecked(Row row, boolean isChecked) {
        grid.getCellElement(row, IS_REDACTED.getColumn(), checkboxLocator).shouldBe(isChecked ? checked : not(checked));
        return CaseIntakePageFactory.getWrappedSourceDocumentsComponent(parent, page);
    }

    @Override
    public IUploadOverlay clickUploadFile() {
        waitForHTML();
        getButtonByName(sourceDocumentsActionsParent, UPLOAD).shouldBe(enabled, Duration.ofSeconds(30)).execute(jsClick());
        return CaseIntakePageFactory.getUploadOverlay();
    }

    @Override
    public IIntakeItemRecordPage intakeItemRecordPage() {
        return CaseIntakePageFactory.getWrappedIntakeItemRecord();
    }

    @Override
    public ISourceDocumentsComponent<T> selectSDForPreviewing(Row row) {
        grid.jsClickOnCell(row, SELECT_FOR_PREVIEWING.getColumn(), radioBtnLocator);
        waitForSpinnerToDisappear();
        return CaseIntakePageFactory.getWrappedSourceDocumentsComponent(parent, page);
    }

    @Override
    public ISourceDocumentsComponent<T> verifySendForProcessingChecked(Row row, boolean isChecked) {
        grid.getCellElement(row, SEND_FOR_PROCESSING.getColumn(), checkboxLocator).shouldBe(isChecked ? checked : not(checked));
        return CaseIntakePageFactory.getWrappedSourceDocumentsComponent(parent, page);
    }

    @Override
    public ISourceDocumentsComponent<T> verifyTranslateChecked(Row row, boolean isChecked) {
        grid.getCellElement(row, IS_TRANSLATION_REQUIRED.getColumn(), checkboxLocator).shouldBe(isChecked ? checked : not(checked));
        return CaseIntakePageFactory.getWrappedSourceDocumentsComponent(parent, page);
    }

    @Override
    public boolean isSDProtected(Row row) {
        return !"none".equals(grid.getCellElement(row, PROTECTED.getColumn(), lightningLocator).getCssValue("display"));
    }

    @Override
    public ISourceDocumentsComponent<T> verifyRedactBtnTooltipDisplayed(boolean isDisplayed) {
        verifyElementExist(redactBtnTooltip, isDisplayed);
        return CaseIntakePageFactory.getWrappedSourceDocumentsComponent(parent, page);
    }

    @Override
    public ISourceDocumentsComponent<T> verifyRedactBtnTooltipText() {
        assertEquals(redactBtnTooltip.innerText(), "This format is not supported for redaction", "Redact button has wrong tooltip!");
        return CaseIntakePageFactory.getWrappedSourceDocumentsComponent(parent, page);
    }

    @Override
    public IEditJustificationSDOverlay clickEditJustificationButton(Row row) {
        grid.getElementInRow(row, pencilButton).shouldBe(visible).execute(jsClick());
        return CaseIntakePageFactory.getWrappedEditJustificationSDOverlay();
    }

    @Override
    public ISourceDocumentsComponent<T> isPencilButtonDisplayed(Row row, boolean isDisplayed) {
        grid.getElementInRow(row, pencilButton).should(isDisplayed ? visible : not(visible));
        return this;
    }

    @Override
    public void waitUntilSourceDocumentsTableLoaded() {
        tablePlaceholder.should(disappear, Duration.ofSeconds(20));
    }

    private boolean isActionsExpanded(Row row) {
        return Boolean.parseBoolean(grid.getElementInRow(row, ".//button[@aria-expanded]").getAttribute("aria-expanded"));
    }

    private SelenideElement documentRow(String documentName) {
        return $x(String.format("//th//lightning-formatted-text[@title='%s']//ancestor::tr", documentName));
    }

    private SelenideElement documentRow(String documentNamePrefix, String documentNameSuffix) {
        return $$x("//th//lightning-formatted-text[@title]")
                .find(attributeMatching("title", "^" + documentNamePrefix + ".*" + documentNameSuffix + "$"))
                .$x(".//ancestor::tr");
    }

    private int getColumnIndex(String columnName) {
        return $$x(String.format("//div[@title='%s']//ancestor::th//preceding-sibling::th", columnName)).size() + 1;
    }

    private SelenideElement getCellElementOfDocumentForColumn(String documentName, String columnName) {
        return documentRow(documentName).$x(".//th[" + getColumnIndex(columnName) + "]");
    }

    private SelenideElement getCellElementOfDocumentForColumn(String documentNamePrefix, String documentNameSuffix, String columnName) {
        return documentRow(documentNamePrefix, documentNameSuffix)
                .$x(".//th[" + getColumnIndex(columnName) + "]");
    }

    @Override
    public IInboxItemRecordPage verifyRedactedSDDetails(Row row) {
        waitForHTML();
        grid.verifyRedatcedRowPresent(row);
        return CaseIntakePageFactory.getWrappedInboxItemRecord();
    }

    @Override
    public void verifyComponentHasBrowserWindowWidth() {
        Dimension dimension = sourceDocumentsParent.getSize();
        int width = dimension.width;
        Dimension windowSize = WebDriverRunner.getWebDriver().manage().window().getSize();
        int windowWidth = windowSize.width;

        int diff = windowWidth - width;
        int accuracy = 50;
        Assert.assertTrue(diff >= 0 && diff <= accuracy, "The windows width was " + windowWidth + ", but component width was " + width);
    }

    @Override
    public Point getComponentPosition() {
        return sourceDocumentsParent.getLocation();
    }

    @Override
    public IInboxItemRecordPage verifyTriageAcceptButtonEnabled(Row row, boolean isEnabled) {
        expandActions(row);
        triageAccept.shouldBe(visible, Duration.ofSeconds(30)).shouldHave(attribute("aria-disabled", String.valueOf(!isEnabled)));
        expandActions(row);
        return CaseIntakePageFactory.getWrappedInboxItemRecord();
    }

    @Override
    public IInboxItemRecordPage verifyTriageRejectButtonEnabled(Row row, boolean isEnabled) {
        expandActions(row);
        triageAccept.shouldBe(visible, Duration.ofSeconds(30)).shouldHave(attribute("aria-disabled", String.valueOf(!isEnabled)));
        expandActions(row);
        return CaseIntakePageFactory.getWrappedInboxItemRecord();
    }

    @Override
    public void verifyTriageAcceptButtonNotPresent(Row row) {
        expandActions(row);
        triageAccept.shouldNot(exist, Duration.ofSeconds(10));
        expandActions(row);
    }

    @Override
    public void verifyTriageRejectButtonNotPresent(Row row) {
        expandActions(row);
        triageReject.shouldNot(exist, Duration.ofSeconds(10));
        expandActions(row);
    }

    @Override
    public IInboxItemsPage switchOffProtectedToggleAllDoc() {
        sourceDocumentGrid.shouldBe(visible, Duration.ofSeconds(50));
        waitForPageLoadNew();
        sourceDocumentsParent.$x(".//div[@title='" + LocalizationUtils.translate("Protected") + "']//input").shouldBe(visible, Duration.ofSeconds(20)).execute(jsClick());
        Selenide.sleep(3000);
        waitForSpinnerToDisappear();
        Selenide.sleep(2000);
        return CaseIntakePageFactory.getWrappedInboxItems();
    }

    @Override
    public IInboxItemsPage clickSendForProcessingCheckbox(String documentName) {
        Selenide.$$x(".//tr[.//*[contains(text(), \"" + documentName + "\")]]//th[4]//label[contains(@class, 'slds-checkbox__label')]")
                .forEach(el -> el.execute(jsClick()));
        return CaseIntakePageFactory.getWrappedInboxItems();
    }

    @Override
    public IInboxItemRecordPage verifyDocumentStatus(String fileName, String status) {
        sourceDocumentsParent.shouldHave(visible, TimeUtils.TIMEOUT_XL)
                .$x(".//tr[.//a[contains(text(), '" + fileName + "')] and .//span[@title='" + status + "']]")
                .shouldHave(visible, TimeUtils.TIMEOUT_XL);
        return UnifiedPageFactory.getWrappedInboxItemRecord();
    }

    @Override
    public IDocumentViewerPage openDocument(String fileName) {
        SelenideElement document=sourceDocumentsParent.shouldHave(visible, TimeUtils.TIMEOUT_XL)
                .$x(".//tr[.//a[contains(text(), '" + fileName + "')]]//div[.//span/a]")
                .shouldHave(enabled, TimeUtils.TIMEOUT_XL)
                .scrollIntoView(false);
        JavaScriptFunction.scrollDown(50);
        document.click();
        waitForSpinnerToDisappear();
        waitForHTML();
        return UnifiedPageFactory.getDocumentViewerPage();
    }

    @Override
    public IDocumentViewerPage openDocumentForTriage(String fileName) {
        return openDocumentWithStatus(fileName, ItemStatus.TRIAGE_PENDING.getLabel());
    }

    @Override
    public IDocumentViewerPage openDocumentWithStatus(String fileName, String status) {
        sourceDocumentsParent.shouldHave(visible, TimeUtils.TIMEOUT_XL)
                .$x(".//tr[.//a[contains(text(), '" + fileName + "')] and .//span[@title= '" + status + "']]//span/a")
                .shouldHave(enabled, TimeUtils.TIMEOUT_XL)
                .execute(JavaScriptFunction.jsClick());
        waitForSpinnerToDisappear();
        waitForHTML();
        return UnifiedPageFactory.getDocumentViewerPage();
    }
    @Override
    public IInboxItemsPage VerifyIsDocumentPresent(String fileName, boolean isDisplayed) {
        SelenideElement document=sourceDocumentsParent.shouldHave(visible, TimeUtils.TIMEOUT_XL)
                .$x(".//tr[.//a[contains(text(), '" + fileName + "')]]//div[.//span/a]");
        verifyElementDisplayed(document, isDisplayed);
        return CaseIntakePageFactory.getWrappedInboxItems();
    }
}
