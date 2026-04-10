package domain.web.pageobjects.components.caseintake;

import com.codeborne.selenide.*;
import data.enums.caseintake.SourceGroup;
import domain.web.pageobjects.overlays.caseintake.IDeleteSourceGroupOverlay;
import domain.web.pageobjects.overlays.caseintake.IMarkAsInvalidSDOverlay;
import domain.web.pageobjects.overlays.caseintake.ISourceGroupCommentOverlay;
import domain.web.pageobjects.pages.CaseIntakePageFactory;
import domain.web.pageobjects.pages.caseintake.inboxitems.IInboxItemsPage;
import domain.web.pageobjects.pages.caseintake.intakeitemrecordpage.IIntakeItemRecordPage;
import domain.web.pageobjects.pages.caseintake.recognizeformpage.IRecognizeFormPage;
import lombok.extern.java.Log;
import org.openqa.selenium.Point;
import org.testng.Assert;
import utils.LocalizationUtils;
import utils.TimeUtils;
import utils.WaitUtils;

import java.time.Duration;

import static com.codeborne.selenide.Condition.*;
import static com.codeborne.selenide.Selenide.$x;
import static data.enums.caseintake.Button.ACCEPT;
import static data.enums.caseintake.Button.DELETE_GROUP;
import static data.enums.caseintake.SourceGroup.INVALID_DOCUMENTS;
import static data.enums.caseintake.SourceGroup.UNGROUPED_DOCUMENTS;
import static java.time.Duration.ofSeconds;
import static utils.JavaScriptFunction.jsClick;
import static utils.JavaScriptFunction.waitForHTML;
import static utils.LocalizationUtils.translate;
import static utils.SeleniumUtils.*;
import static utils.WaitUtils.waitForSpinnerToDisappear;

@Log
public class SourceGroupsComponent<T> implements ISourceGroupsComponent<T> {
    private final static String GREEN = "rgba(50, 175, 92, 1)";
    private final T page;
    private final SelenideElement parent, sourceGroupsParent, recognizeFormBtn, newGroup, addFileButton, saveButton,
            acceptAllButton, intakeItem, firstGroup, markAsInvalidButton, errorMessage, sourceDocumentOptionsDropdown,
            editNotifierParent;
    private final ElementsCollection groupList, sourceGroupsItems, intakeItems;
    private final SelenideElement acceptAllSourceGroupButton;

    public SourceGroupsComponent(SelenideElement parent, T page) {
        this.page = page;
        this.parent = parent;
        this.sourceGroupsParent = parent.$x(".//flexipage-component2[@data-component-id='SourceGroupList']");
        this.editNotifierParent = parent.$x(".//flexipage-component2[@data-component-id='EphesoftManualEditNotifier']");
        this.recognizeFormBtn = editNotifierParent.$x(".//a");
        this.newGroup = sourceGroupsParent.$x(".//button[text()='New']");
        this.groupList = sourceGroupsParent.$$x(".//c-source-group[.//span[contains(text(), 'Group')]]");
        this.firstGroup = $x("//span[contains(text(),'" + SourceGroup.GROUP1.getName() + "')]");
        this.addFileButton = sourceGroupsParent.$$("button").find(Condition.exactText("Add File"));
        this.saveButton = sourceGroupsParent.$x(".//button[text()='Save']");
        this.acceptAllButton = sourceGroupsParent.$x(".//button[text()='Accept All']");
        this.intakeItem = sourceGroupsParent.$x(".//c-intake-item//a");
        this.intakeItems = sourceGroupsParent.$$x(".//c-intake-item//a");
        this.markAsInvalidButton = $x("//span[text()='Ungrouped Documents']//ancestor::h3/following-sibling::slot//button");
        this.errorMessage = sourceGroupsParent.$x(".//c-alert//h2");
        this.sourceDocumentOptionsDropdown = sourceGroupsParent.$("div[divpcint-sourcegroup_sourcegroup] input");
        this.sourceGroupsItems = sourceGroupsParent.$$("c-multi-picklist-item");
        this.acceptAllSourceGroupButton = sourceGroupsParent.$x(".//button[text()='" + translate("Accept All") + "']");
    }

    @Override
    public IRecognizeFormPage openRecognizeForm() {
        recognizeFormBtn.shouldBe(visible, ofSeconds(30)).execute(jsClick());
        Selenide.sleep(3000);
        log.info("Recognize form is opened!");

        return CaseIntakePageFactory.getWrappedRecognizeFormPage();
    }

    @Override
    public ISourceGroupsComponent<T> addNewGroup() {
        waitUntil(newGroup, enabled);
        newGroup.execute(jsClick());
        waitForSpinnerToDisappear(180000);
        return CaseIntakePageFactory.getWrappedSourceGroupsComponent(parent, page);
    }

    @Override
    public ISourceGroupsComponent<T> verifyDeleteGroupBtnEnabled(SourceGroup sourceGroup, boolean isEnabled) {
        verifyElementEnabled(getDeleteGroupButton(sourceGroup), isEnabled);
        return CaseIntakePageFactory.getWrappedSourceGroupsComponent(parent, page);
    }

    @Override
    public ISourceGroupsComponent<T> verifyAcceptBtnEnabled(SourceGroup sourceGroup, boolean isEnabled) {
        verifyElementEnabled(getAcceptButton(sourceGroup), isEnabled);
        return CaseIntakePageFactory.getWrappedSourceGroupsComponent(parent, page);
    }

    @Override
    public ISourceGroupsComponent<T> verifyIsAddNewGroupExist(boolean state) {
        if (sourceGroupsParent.exists()) {
            newGroup.shouldBe(state ? exist : not(exist));
        }
        return CaseIntakePageFactory.getWrappedSourceGroupsComponent(parent, page);
    }

    @Override
    public ISourceGroupsComponent<T> expandSourceGroup(SourceGroup group) {
        waitUntil(getExpandButton(group), exist);
        if (!isGroupExpanded(group)) {
            getExpandButton(group).shouldBe(enabled).execute(jsClick());
        }
        return CaseIntakePageFactory.getWrappedSourceGroupsComponent(parent, page);
    }

    @Override
    public ISourceGroupsComponent<T> addFile() {
        waitUntil(addFileButton, enabled);
        addFileButton.execute(jsClick());
        sourceDocumentOptionsDropdown.click();
        sourceGroupsItems.shouldHave(CollectionCondition.sizeGreaterThan(0))
                .first()
                .click();
        sourceDocumentOptionsDropdown.click();
        return CaseIntakePageFactory.getWrappedSourceGroupsComponent(parent, page);
    }

    @Override
    public ISourceGroupsComponent<T> save() {
        saveButton.shouldHave(enabled, TimeUtils.TIMEOUT_M).scrollIntoView(false).execute(jsClick());
        waitForSpinnerToDisappear();
        if(saveButton.exists()){
            saveButton.shouldHave(enabled, TimeUtils.TIMEOUT_M).scrollIntoView(false).execute(jsClick());
            waitForSpinnerToDisappear();
        }
        return CaseIntakePageFactory.getWrappedSourceGroupsComponent(parent, page);
    }

    @Override
    public ISourceGroupsComponent<T> acceptAll() {
        waitUntil(acceptAllButton, visible);
        acceptAllButton.execute(jsClick());
        return CaseIntakePageFactory.getWrappedSourceGroupsComponent(parent, page);
    }

    @Override
    public IIntakeItemRecordPage openIntakeItem() {
        intakeItem.shouldHave(exist).execute(jsClick());
        return CaseIntakePageFactory.getWrappedIntakeItemRecord();
    }

    @Override
    public ISourceGroupsComponent<T> accept(SourceGroup group) {
        getSourceGroupParent(group)
                .$x(".//button[text()='" + LocalizationUtils.translate("Accept") + "']")
                .shouldBe(enabled, TimeUtils.TIMEOUT_4XL)
                .execute(jsClick());
        waitForSpinnerToDisappear(TimeUtils.TIMEOUT_XXXL.toMillis());

        return CaseIntakePageFactory.getWrappedSourceGroupsComponent(parent, page);
    }

    @Override
    public ISourceGroupsComponent<T> verifyIsGroupExpanded() {
        waitForHTML();
        return CaseIntakePageFactory.getWrappedSourceGroupsComponent(parent, page);
    }

    @Override
    public ISourceGroupsComponent<T> verifyDocumentPresentInSourceGroup(SourceGroup group, String document, boolean isPresent) {
        verifyElementDisplayed(getDocument(group, document), isPresent);
        return CaseIntakePageFactory.getWrappedSourceGroupsComponent(parent, page);
    }

    @Override
    public ISourceGroupsComponent<T> verifyGroupColorGreen(SourceGroup group) {
        waitForHTML();
        getSourceGroupParent(group).$x(".//button").shouldHave(cssValue("background-color", GREEN), Duration.ofSeconds(60));
        return CaseIntakePageFactory.getWrappedSourceGroupsComponent(parent, page);
    }

    @Override
    public boolean isSourceGroupAccepted(SourceGroup group) {
        waitForHTML();
        SelenideElement sourceGroup = getSourceGroupParent(group);
        sourceGroup.should(exist, Duration.ofSeconds(120));
        return sourceGroup.$x(".//button").getCssValue("background-color").equals(GREEN);
    }

    @Override
    public ISourceGroupsComponent<T> dragAndDropDocument(SourceGroup group, String documentName, SourceGroup targetGroup) {
        SelenideElement document = getDocument(group, documentName).closest("tr");
        SelenideElement groupToDrop = getSourceGroupParent(targetGroup).$x(".//div[@class='c-drag-zone']");
        document.dragAndDropTo(groupToDrop);
        waitForSpinnerToDisappear();
        return CaseIntakePageFactory.getWrappedSourceGroupsComponent(parent, page);
    }

    @Override
    public ISourceGroupsComponent<T> verifyDocumentNotPresentInDropdown(SourceGroup group, String document) {
        addFile(group);
        getDropdownOptions(group).findBy(Condition.exactText(document)).shouldNot(Condition.exist);
        return CaseIntakePageFactory.getWrappedSourceGroupsComponent(parent, page);
    }

    @Override
    public ISourceGroupsComponent<T> verifySourceGroupIsEmpty(SourceGroup group) {
        getSourceGroupParent(group).$x(".//h1").shouldHave(exactText("Records are not available!"));
        return CaseIntakePageFactory.getWrappedSourceGroupsComponent(parent, page);
    }

    @Override
    public ISourceGroupsComponent<T> addFile(SourceGroup group) {
        addFileButton(group).execute(jsClick());
        waitForSpinnerToDisappear();
        return CaseIntakePageFactory.getWrappedSourceGroupsComponent(parent, page);
    }

    @Override
    public ISourceGroupsComponent<T> openDropdown(SourceGroup group) {
        getDropdown(group).shouldBe(enabled).execute(jsClick());
        return CaseIntakePageFactory.getWrappedSourceGroupsComponent(parent, page);
    }

    @Override
    public ISourceGroupsComponent<T> addAllUngrouped(SourceGroup group) {
        addAllUngroupedButton(group).execute(jsClick());
        waitForSpinnerToDisappear();
        return CaseIntakePageFactory.getWrappedSourceGroupsComponent(parent, page);
    }

    @Override
    public ISourceGroupsComponent<T> verifyDocumentNotDraggable(SourceGroup group, String document) {
        getDocument(group, document).closest("tr").shouldHave(Condition.attribute("draggable", "false"));
        return CaseIntakePageFactory.getWrappedSourceGroupsComponent(parent, page);
    }

    @Override
    public ISourceGroupsComponent<T> ungroupSD(SourceGroup group, String document) {
        ungroupButton(group, document).shouldBe(enabled).execute(jsClick());
        waitForSpinnerToDisappear();
        return CaseIntakePageFactory.getWrappedSourceGroupsComponent(parent, page);
    }

    @Override
    public ISourceGroupsComponent<T> verifyInvalidReason(String document, String invalidReason) {
        getInvalidReason(document).shouldHave(exactText(invalidReason));
        return CaseIntakePageFactory.getWrappedSourceGroupsComponent(parent, page);
    }

    @Override
    public int getSourceGroupNumber() {
        return groupList.size();
    }

    @Override
    public ISourceGroupsComponent<T> selectDocumentFromDropdown(SourceGroup group, String document) {
        waitUntil(getMultiSelectDropdown(group), exist);
        getMultiSelectDropdown(group).shouldBe(enabled).execute(jsClick());
        sourceGroupsParent.$x("..//c-multi-picklist-item/li/div//span[2]/span[text()='" + document + "']").shouldBe(enabled, Duration.ofSeconds(30)).execute(jsClick());
        getMultiSelectDropdown(group).shouldBe(enabled).execute(jsClick());
        save();
        return CaseIntakePageFactory.getWrappedSourceGroupsComponent(parent, page);
    }

    @Override
    public ISourceGroupsComponent<T> selectMultipleDocumentsFromDropdown(SourceGroup group, int noOfItems) {
        waitUntil(getMultiSelectDropdown(group), exist);
        getMultiSelectDropdown(group).shouldBe(enabled).execute(jsClick());
        for (int i = 1; i <= noOfItems; i++) {
            sourceGroupsParent.$x(".//c-multi-picklist-item[" + i + "]").shouldBe(enabled, Duration.ofSeconds(30)).click();
        }
        getMultiSelectDropdown(group).shouldBe(enabled).execute(jsClick());
        save();
        return CaseIntakePageFactory.getWrappedSourceGroupsComponent(parent, page);
    }

    @Override
    public ISourceGroupsComponent<T> verifyFileExists(SourceGroup group, String document, boolean isExisted) {
        waitForSpinnerToDisappear(30000);
        verifyElementExist(getSourceGroupFileName(group, document), isExisted);
        return CaseIntakePageFactory.getWrappedSourceGroupsComponent(parent, page);
    }

    @Override
    public ISourceGroupsComponent<T> selectDocumentFromMultiSelectDropdown(SourceGroup group, String documentName) {
        waitUntil(getMultiSelectDropdown(group), exist);
        getMultiSelectDropdown(group).shouldBe(enabled).execute(jsClick());
        sourceGroupsParent.$x(".//c-multi-picklist-item//span[text()='" + documentName + "']").shouldBe(enabled, Duration.ofSeconds(30)).execute(jsClick());
        getMultiSelectDropdown(group).shouldBe(enabled).execute(jsClick());
        return CaseIntakePageFactory.getWrappedSourceGroupsComponent(parent, page);
    }

    @Override
    public ISourceGroupsComponent<T> selectFirstDocumentFromDropdown(SourceGroup group) {
        waitUntil(getMultiSelectDropdown(group), exist);
        getMultiSelectDropdown(group).shouldBe(enabled).execute(jsClick());
        sourceGroupsParent.$x(".//c-multi-picklist-item[1]").shouldBe(enabled, Duration.ofSeconds(30)).click();
        getMultiSelectDropdown(group).shouldBe(enabled).execute(jsClick());
        save();
        return CaseIntakePageFactory.getWrappedSourceGroupsComponent(parent, page);
    }

    @Override
    public IDeleteSourceGroupOverlay deleteGroup(SourceGroup group) {
        expandSourceGroup(group);
        if (getDeleteGroupButton(group).is(disabled)) {
            Selenide.refresh();
        }
        getDeleteGroupButton(group).shouldBe(enabled).execute(jsClick());
        return CaseIntakePageFactory.getDeleteSourceGroupOverlay();
    }

    @Override
    public IDeleteSourceGroupOverlay verifyGroupExist(SourceGroup group, boolean isExisted) {
        verifyElementExist(getSourceGroupParent(group), isExisted);
        return CaseIntakePageFactory.getDeleteSourceGroupOverlay();
    }


    @Override
    public ISourceGroupCommentOverlay clickAddCommentsToGroupButton(SourceGroup group) {
        getAddCommentsToGroupButton(group).shouldBe(enabled).execute(jsClick());
        waitForHTML();
        return CaseIntakePageFactory.getWrappedSourceGroupCommentOverlay();
    }

    @Override
    public ISourceGroupCommentOverlay clickEditCommentButton(SourceGroup group) {
        getEditCommentButton(group).shouldBe(enabled).execute(jsClick());
        waitForHTML();
        return CaseIntakePageFactory.getWrappedSourceGroupCommentOverlay();
    }

    @Override
    public ISourceGroupsComponent<T> verifyComment(SourceGroup group, String comment) {
        getCommentContent(group).shouldHave(exactText(comment));
        waitForHTML();
        return CaseIntakePageFactory.getWrappedSourceGroupsComponent(parent, page);
    }

    @Override
    public boolean isCommentAdded(SourceGroup group) {
        return getCommentContent(group).exists();
    }

    @Override
    public ISourceGroupCommentOverlay clickViewCommentButton(SourceGroup group) {
        getViewCommentButton(group).shouldBe(enabled).execute(jsClick());
        waitForHTML();
        return CaseIntakePageFactory.getWrappedSourceGroupCommentOverlay();
    }

    @Override
    public ISourceGroupsComponent<T> verifyAcceptAllBtnEnabled(boolean isEnabled) {
        verifyElementEnabled(acceptAllButton, isEnabled);
        return CaseIntakePageFactory.getWrappedSourceGroupsComponent(parent, page);
    }

    @Override
    public ISourceGroupsComponent<T> verifyMarkAsInvalidIconsEnabled(boolean isEnabled) {
        getMarkAsInvalidIcons().forEach(icon -> verifyElementEnabled(icon, isEnabled));
        return CaseIntakePageFactory.getWrappedSourceGroupsComponent(parent, page);
    }

    @Override
    public ISourceGroupsComponent<T> verifySourceGroupColumnDisplayed(SourceGroup sourceGroup, String column, boolean isDisplayed) {
        verifyElementDisplayed(getSourceGroupColumn(sourceGroup, column), isDisplayed);
        return CaseIntakePageFactory.getWrappedSourceGroupsComponent(parent, page);
    }

    @Override
    public IMarkAsInvalidSDOverlay markDocumentAsInvalid(String document) {
        getMarkAsInvalidIcon(document).shouldBe(enabled).execute(jsClick());
        return CaseIntakePageFactory.getWrappedMarkAsInvalidSDOverlay();
    }

    public ISourceGroupsComponent<T> verifyErrorMessage(String message) {
        errorMessage.shouldBe(visible, Duration.ofSeconds(30)).shouldHave(exactText(message));
        return CaseIntakePageFactory.getWrappedSourceGroupsComponent(parent, page);
    }

    @Override
    public void markAllDocumentsAsInvalid(String invalidReason) {
        long timeout = 90000L;
        long startTime = System.currentTimeMillis();
        long endTime = startTime + timeout;

        while (System.currentTimeMillis() < endTime && markAsInvalidButton.isDisplayed()) {
            markAsInvalidButton.execute(jsClick());
            CaseIntakePageFactory.getWrappedMarkAsInvalidSDOverlay()
                    .verifyPopupOpen()
                    .populateComment(invalidReason)
                    .save();
            waitForHTML();
            WaitUtils.waitForSpinnerToDisappear();
        }
    }

    @Override
    public Point getComponentPosition() {
        return sourceGroupsParent.getLocation();
    }

    @Override
    public void verifyComponentIsBelowPoint(Point point) {
        Assert.assertTrue(getComponentPosition().getY() > point.getY());
    }

    private SelenideElement getSourceGroupParent(SourceGroup group) {
        return sourceGroupsParent.$$x(".//span")
                .findBy(Condition.attribute("title", group.getName()))
                .closest("c-expand-section")
                .parent();
    }

    private SelenideElement getDocument(SourceGroup group, String document) {
        return getSourceGroupParent(group)
                .$$x(".//tr//div[@class='slds-truncate']")
                .findBy(Condition.exactText(document));
    }

    private SelenideElement addFileButton(SourceGroup group) {
        return getSourceGroupParent(group)
                .$$x(".//button")
                .find(Condition.exactText("Add File"));
    }

    private SelenideElement getDropdown(SourceGroup group) {
        return getSourceGroupParent(group).
                $x(".//div[@class='slds-form-element']//select");
    }

    private ElementsCollection getDropdownOptions(SourceGroup group) {
        return getDropdown(group)
                .$$x(".//option");
    }

    private SelenideElement addAllUngroupedButton(SourceGroup group) {
        return getSourceGroupParent(group)
                .$$x(".//button")
                .find(Condition.exactText("Add All Ungrouped"));
    }

    private boolean isGroupExpanded(SourceGroup group) {
        return getSourceGroupParent(group)
                .$x(".//div[contains(@class, 'slds-is-open')]")
                .exists();
    }

    private SelenideElement ungroupButton(SourceGroup group, String document) {
        return getDocument(group, document)
                .closest("tr")
                .$x(".//button");
    }

    private SelenideElement getInvalidReason(String document) {
        return getDocument(INVALID_DOCUMENTS, document)
                .closest("tr")
                .$x(".//lightning-formatted-text[@class='invalid-reason']");
    }

    private SelenideElement getExpandButton(SourceGroup group) {
        return getSourceGroupParent(group)
                .$x(".//button[@aria-expanded='true']");
    }

    private SelenideElement getAddCommentsToGroupButton(SourceGroup group) {
        return getSourceGroupParent(group)
                .$$x(".//button")
                .findBy(attribute("title", "Add Comments to Group"));
    }

    private SelenideElement getEditCommentButton(SourceGroup group) {
        return getSourceGroupParent(group)
                .$$x(".//button")
                .findBy(attribute("title", "Edit"));
    }

    private SelenideElement getCommentContent(SourceGroup group) {
        return getSourceGroupParent(group)
                .$x(".//div[contains(@class,'c-comment__content')]");
    }

    private SelenideElement getViewCommentButton(SourceGroup group) {
        return getSourceGroupParent(group)
                .$$x(".//button")
                .findBy(attribute("title", "View Comment"));
    }

    private SelenideElement getMarkAsInvalidIcon(String document) {
        return getDocument(UNGROUPED_DOCUMENTS, document)
                .closest("tr")
                .$x(".//button");
    }

    private SelenideElement getSourceGroupColumn(SourceGroup sourceGroup, String column) {
        return getSourceGroupParent(sourceGroup)
                .$$x(".//div")
                .findBy(exactText(column));
    }

    private SelenideElement getAcceptButton(SourceGroup sourceGroup) {
        return getSourceGroupParent(sourceGroup)
                .$$x(".//button")
                .findBy(text(ACCEPT.getName()));
    }

    private SelenideElement getDeleteGroupButton(SourceGroup sourceGroup) {
        return getSourceGroupParent(sourceGroup)
                .$$x(".//button")
                .findBy(text(DELETE_GROUP.getName()));
    }

    private ElementsCollection getMarkAsInvalidIcons() {
        return getSourceGroupParent(UNGROUPED_DOCUMENTS)
                .$$x(".//button");
    }

    private SelenideElement getMultiSelectDropdown(SourceGroup group) {
        return getSourceGroupParent(group).
                $x(".//div[@class='slds-form-element']//input[@role='textbox']");
    }

    private SelenideElement getSourceGroupFileName(SourceGroup group, String documentName) {
        return getSourceGroupParent(group).
                $x(".//c-document-type-icon/..//span[text()='" + documentName + "']");
    }

    @Override
    public IInboxItemsPage clickOnAcceptAllGroupButton() {
        TimeUtils.tryWaitUntil(()->acceptAllSourceGroupButton.isEnabled(), TimeUtils.TIMEOUT_4XL);
        acceptAllSourceGroupButton.shouldBe(visible).shouldBe(enabled).click();
        return CaseIntakePageFactory.getWrappedInboxItems();
    }

    @Override
    public ISourceGroupsComponent<T> verifySourceGroupsComponentPresent(boolean isPresent) {
        verifyElementDisplayed(sourceGroupsParent, isPresent);
        return CaseIntakePageFactory.getWrappedSourceGroupsComponent(parent, page);
    }

    @Override
    public ISourceGroupsComponent<T> verifyIntakeCount(int count) {
        intakeItem.scrollIntoView(true);
        intakeItems.shouldHave(CollectionCondition.size(count), TimeUtils.TIMEOUT_XL);
        return CaseIntakePageFactory.getWrappedSourceGroupsComponent(parent, page);
    }
}
