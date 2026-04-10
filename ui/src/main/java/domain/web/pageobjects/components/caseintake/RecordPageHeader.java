package domain.web.pageobjects.components.caseintake;

import com.codeborne.selenide.ClickOptions;
import com.codeborne.selenide.Condition;
import com.codeborne.selenide.ElementsCollection;
import com.codeborne.selenide.SelenideElement;
import com.codeborne.selenide.ex.ElementShould;
import data.constans.UIStrings;
import data.dto.RecordPageHeaderDto;
import data.enums.caseintake.ItemStatus;
import data.picklists.ACKStatus;
import data.picklists.DocumentExtractionStatusCIIB;
import domain.web.page_objects_unified.overlays.*;
import domain.web.page_objects_unified.pages.UnifiedPageFactory;
import domain.web.pageobjects.components.salesforce.GlobalHeader;
import domain.web.pageobjects.components.salesforce.IGlobalHeader;
import domain.web.pageobjects.overlays.caseintake.IChangeOwnerOverlay;
import domain.web.pageobjects.overlays.caseintake.IMarkAsInvalidOverlay;
import domain.web.pageobjects.overlays.caseintake.itemoverlay.IHoldJustificationIntakeOverlay;
import domain.web.pageobjects.overlays.caseintake.itemoverlay.IIntakeCommentsOverlay;
import domain.web.pageobjects.overlays.caseintake.itemoverlay.IPrintOverlay;
import domain.web.pageobjects.overlays.caseintake.itemoverlay.ITaskOverlay;
import domain.web.pageobjects.overlays.caseprocessing.IArchiveCPUIOverlay;
import domain.web.pageobjects.overlays.caseprocessing.ICasePrintOverlay;
import domain.web.pageobjects.pages.CaseIntakePageFactory;
import domain.web.pageobjects.pages.caseintake.inboxitemrecordpage.IInboxItemRecordPage;
import domain.web.pageobjects.pages.caseintake.intakeitemrecordpage.IIntakeItemRecordPage;
import org.apache.commons.lang.StringUtils;
import org.assertj.core.api.Assertions;
import org.openqa.selenium.Keys;
import utils.*;

import java.text.DateFormat;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.time.Duration;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Date;
import java.util.List;
import java.util.Objects;

import static com.codeborne.selenide.CollectionCondition.sizeGreaterThan;
import static com.codeborne.selenide.Condition.*;
import static com.codeborne.selenide.Selenide.*;
import static data.enums.caseintake.Button.*;
import static data.enums.caseintake.ItemStatus.*;
import static org.testng.Assert.*;
import static utils.JavaScriptFunction.jsClick;
import static utils.JavaScriptFunction.waitForHTML;
import static utils.LocalizationUtils.translate;
import static utils.SeleniumUtils.INLINE_CENTER;
import static utils.SeleniumUtils.verifyElementDisplayed;

public class RecordPageHeader<T> implements IRecordPageHeader<T> {
    private final T page;
    IGlobalHeader globalHeader;

    private final SelenideElement parent, changeOwnerIconBtn, inboxRecordStatus, documentProcessingStatus, actionButton,
            commentButton, intakeStatusField, onHoldButton, releaseHoldButton, owner, markAsInvalidButton, markAsValidButton,
            inboxStatusField, ackStatus, intakeAckStatus, inboxName, archiveButton, archivedLabel, archivedIcon, archivedDate,
            createNewCaseButton, caseNumberField, unarchiveBtn, inboxSummary, newTaskBtn, commentField, multifunctionalCPBtn,
            archiveMltfBtn, printButton, casePrintButton, intakeStatusImage, mdnStatus, mdnDate, ackNegativeImage,
            ackPositiveImage, closeSection, changeBUButton, dateReceivedField, assignToSelf, sendQueryLetter, closeButton, businessUnitField, inboxField;

    private final ElementsCollection dropdownActions;

    public RecordPageHeader() {
        this(GlobalHeader.ACTIVE_WINDOW_PARENT, null);
    }
    public RecordPageHeader(SelenideElement parent, T page) {
        JavaScriptFunction.waitForHTML();
        SelenideElement headerParent = parent.shouldHave(visible, Duration.ofMinutes(2)).$x(".//div[@class='slds-card__body'  and ./div[contains(@class, 'slds-page-header')]]"),
                archivedFieldParent = headerParent.$x(".//div[text()='Status']").parent();
        this.parent = parent;
        this.page = page;
        this.inboxRecordStatus = parent.$$("div").find(exactText(translate("Inbox Status"))).parent().$x(".//lightning-formatted-rich-text");
        this.dropdownActions = $x(".//div[contains(@class,'slds-is-open')]").$$x(".//a/span");
        this.changeOwnerIconBtn = headerParent.$$x(".//button").findBy((attribute("title", "Edit")));
        this.documentProcessingStatus = parent.$x(".//div[./div/text()='" + LocalizationUtils.translate("Document Processing Status") + "']//span");
        this.owner = $$(".custom_default-field-text-label-style").find(exactText(LocalizationUtils.translate("Owner"))).parent().$(".slds-combobox_container");
        this.actionButton = $x(".//button[contains(@class, 'slds-button slds-button_icon slds-button_icon-more ')]");
        this.markAsInvalidButton = dropdownActions.find(exactText(MARK_AS_INVALID.getName()));
        this.markAsValidButton = dropdownActions.find(exactText(translate(MARK_AS_VALID.getName())));
        this.commentButton = dropdownActions.find(exactText(COMMENT.getName()));
        this.createNewCaseButton = dropdownActions.find(exactText(CREATE_NEW_CASE.getName()));
        this.onHoldButton = dropdownActions.find(exactText(LocalizationUtils.translate(ON_HOLD.getName())));
        this.releaseHoldButton = dropdownActions.find(exactText(LocalizationUtils.translate(RELEASE_HOLD.getName())));
        this.archiveButton = dropdownActions.find(exactText(ARCHIVE.getName()));
        this.printButton = dropdownActions.find(exactText(PRINT.getName()));
        this.inboxStatusField = headerParent.$$(".custom_default-field-text-label-style").find(ownText(LocalizationUtils.translate("Status"))).parent().$("lightning-formatted-rich-text");
        this.intakeStatusField = headerParent.$$("div").find(exactText(LocalizationUtils.translate("Status"))).parent().$x(".//span");
        this.intakeStatusImage = headerParent.$$(".custom_default-field-text-label-style").find(exactText("Status")).parent().$("img");
        this.caseNumberField = headerParent.$$(".custom_default-field-text-label-style").find(exactText("Case Number")).parent().$("lightning-formatted-text");
        this.ackStatus = headerParent.$x(".//div[./div[text()='" + LocalizationUtils.translate("ACK Status") + "']]//img[contains(@src, 'E2B_ACK_Statuses')]");
        this.intakeAckStatus = headerParent.$x(".//div[./div[text()='" + LocalizationUtils.translate("ACK Status") + "']]//lightning-formatted-rich-text[.//img[contains(@src, 'E2B_ACK_Statuses')]]");
        this.inboxName = headerParent.$x(".//h1//span[contains(@class, 'title')]");
        this.archivedLabel = archivedFieldParent.$$x(".//div").findBy(ownText("Archived"));
        this.archivedIcon = archivedFieldParent.$x(".//img[contains(@src, 'ArchivedIcon')]");
        this.archivedDate = archivedFieldParent.$x(".//lightning-formatted-text");
        this.unarchiveBtn = dropdownActions.find(ownText(UNARCHIVE.getName()));
        this.newTaskBtn = dropdownActions.find(ownText(NEW_TASK.getName()));
        this.inboxSummary = headerParent.$$("div.custom_default-field-text-label-style").findBy(exactText("Summary")).parent().$x(".//span");
        this.commentField = headerParent.$$("div.custom_default-field-text-label-style").find(exactText("Comment")).parent().$("lightning-formatted-rich-text");
        this.multifunctionalCPBtn = $x(".//div[@class = 'slds-grow-none']//button");
        this.archiveMltfBtn = $x(".//*[@role = 'menuitem']//span[text() = 'Archive']");
        this.casePrintButton = $x(".//*[@role = 'menuitem']//span[text() = 'Case Print']");
        this.mdnStatus = $x(".//img[contains(@src, 'E2B_ACK_Statuses/mdn')][contains(@title, 'MDN')]");
        this.mdnDate = $x(".//*[text()='MDN Received Date (GMT)']/following-sibling::div");
        this.ackNegativeImage = $x(".//*[contains(@src, 'e2b-ack-negative.png')]");
        this.ackPositiveImage = $x(".//*[contains(@src, 'e2b-ack-positive.png')]");
        this.closeSection = $x("//span[@title='detail']/../..//button[@type='button']");
        this.globalHeader = new GlobalHeader();
        this.assignToSelf = dropdownActions.find(exactText(ASSIGN_TO_SELF.getName()));
        this.dateReceivedField = headerParent.$$(".custom_default-field-text-label-style").find(exactText("Date Received (GMT)")).parent().$(".slds-rich-text-editor__output");
        this.sendQueryLetter =  dropdownActions.find(exactText(SEND_QUERY_LETTER.getName()));
        this.changeBUButton = dropdownActions.find(exactText(UIStrings.CHANGE_BU));
        this.closeButton = parent.$x(".//button[@title='"+ CLOSE.getName() +"']");
        this.businessUnitField = parent.$x(".//div[contains(@class,'CustomLayoutField')][.//text()='" + UIStrings.BUSINESS_UNIT + "']//lightning-formatted-rich-text");
        this.inboxField = parent.$x(".//div[contains(@class,'CustomLayoutField')][.//text()='" + UIStrings.INBOX + "']//a");
    }

    @Override
    public IChangeOwnerOverlay changeOwner() {
        changeOwnerIconBtn.should(enabled).execute(JavaScriptFunction.jsClick());
        return CaseIntakePageFactory.getWrappedChangeOwnerOverlay();
    }

    @Override
    public IRecordPageHeader<T> verifyDocumentProcessingStatus(DocumentExtractionStatusCIIB status) {
        documentProcessingStatus.shouldHave(exactText(status.getName()));
        return this;
    }

    @Override
    public IRecordPageHeader<T> verifyOwnerChanged(String expectedOwner) {
        owner.shouldHave(exactText(expectedOwner), Duration.ofSeconds(5));
        return CaseIntakePageFactory.getWrappedRecordPageHeader(parent, page);
    }

    @Override
    public IInboxItemRecordPage inboxItemRecordPage() {
        return CaseIntakePageFactory.getWrappedInboxItemRecord();
    }

    @Override
    public IJustificationWarningOverlay markRecordAsInvalid() {
        expandActionButton();
        markAsInvalidButton.shouldHave(enabled).execute(jsClick());
        try {
           WaitUtils.waitForSpinnerToDisappear(10000);
        }
        catch (ElementShould e){
            UnifiedPageFactory.getJustificationWarningOverlay(LocalizationUtils.translate(UIStrings.MARK_AS_INVALID)).closeDialog();
            expandActionButton();
            markAsInvalidButton.shouldHave(enabled).execute(jsClick());
        }
        return UnifiedPageFactory.getJustificationWarningOverlay(LocalizationUtils.translate(UIStrings.MARK_AS_INVALID));
    }

    @Override
    public IJustificationWarningOverlay markRecordAsValid() {
        expandActionButton();
        markAsValidButton.execute(jsClick());
        return UnifiedPageFactory.getJustificationWarningOverlay(LocalizationUtils.translate(UIStrings.MARK_AS_VALID_LOWER_CASE));
    }

    @Override
    public IIntakeCommentsOverlay addComment() {
        expandActionButton();
        commentButton.execute(JavaScriptFunction.jsClick());
        return CaseIntakePageFactory.getWrappedIntakeCommentsOverlay();
    }

    @Override
    public ICreateNewCaseOverlay createNewCase() {
        waitForHTML();
        expandActionButton();
        createNewCaseButton.shouldHave(visible, Duration.ofMinutes(2)).shouldBe(enabled).execute(jsClick());
        return CaseIntakePageFactory.getWrappedIntakeCreateNewCaseOverlay();
    }

    @Override
    public IJustificationWarningOverlay archive() {
        expandActionButton();
        archiveButton.shouldBe(visible).execute(JavaScriptFunction.jsClick());
        waitForHTML();
        return UnifiedPageFactory.getJustificationWarningOverlay(UIStrings.ARCHIVE_JUSTIFICATION);
    }

    @Override
    public IPrintOverlay print() {
        expandActionButton();
        printButton.shouldBe(visible).execute(JavaScriptFunction.jsClick());
        waitForHTML();
        return CaseIntakePageFactory.getWrappedPrintOverlay();
    }

    @Override
    public IJustificationWarningOverlay onHold() {
        expandActionButton();
        onHoldButton.execute(JavaScriptFunction.jsClick());
        return UnifiedPageFactory.getJustificationWarningOverlay(LocalizationUtils.translate(UIStrings.HOLD_JUSTIFICATION));
    }

    @Override
    public IHoldJustificationIntakeOverlay releaseHold() {
        expandActionButton();
        releaseHoldButton.execute(JavaScriptFunction.jsClick());
        return CaseIntakePageFactory.getWrappedHoldJustificationOverlay();
    }

    @Override
    public IRecordPageHeader<T> verifyReleaseHoldBtnDisplayed(boolean isDisplayed) {
        expandActionButton();
        verifyElementDisplayed(releaseHoldButton, isDisplayed);
        return this;
    }

    @Override
    public IRecordPageHeader<T> verifyOnHoldBtnDisplayed(boolean isDisplayed) {
        expandActionButton();
        verifyElementDisplayed(onHoldButton, isDisplayed);
        return this;
    }

    @Override
    public IRecordPageHeader<T> verifyCommentButtonDisplayed(boolean isDisplayed) {
        expandActionButton();
        verifyElementDisplayed(commentButton, isDisplayed);
        return this;
    }

    @Override
    public void verifyIsActionButtonExist(boolean state) {
        actionButton.shouldBe(state ? visible : not(visible));
    }

    @Override
    public IRecordPageHeader<T> verifyIsMarkAsInvalidButtonDisplayed(boolean isDisplayed) {
        expandActionButton();
        verifyElementDisplayed(markAsInvalidButton, isDisplayed);
        return this;
    }
    @Override
    public IRecordPageHeader<T> verifyIsAssignToSelfButtonDisplayed(boolean isDisplayed) {
        expandActionButton();
        verifyElementDisplayed(assignToSelf, isDisplayed);
        return this;
    }
    @Override
    public IRecordPageHeader<T> verifyIsQueryLettersButtonDisplayed(boolean isDisplayed) {
        expandActionButton();
        verifyElementDisplayed(sendQueryLetter, isDisplayed);
        return this;
    }
    @Override
    public IRecordPageHeader<T> verifyInboxSummaryDisplayed(boolean isDisplayed) {
        verifyElementDisplayed(inboxSummary, isDisplayed);
        return this;
    }
    @Override
    public IRecordPageHeader<T> verifyIsChangeOwnerDisplayed(boolean isDisplayed) {
        verifyElementDisplayed(owner, isDisplayed);
        return this;
    }

    @Override
    public IMarkAsInvalidOverlay waitForStatusChanged(String status) {
        inboxStatusField.shouldHave(Condition.text(status), Duration.ofSeconds(60));
        return CaseIntakePageFactory.getWrappedMarkAsInvalidOverlay();
    }

    @Override
    public IMarkAsInvalidOverlay waitForStatusChanged(String status, Duration time) {
        inboxStatusField.shouldHave(Condition.text(status), time);
        waitForHTML();
        return CaseIntakePageFactory.getWrappedMarkAsInvalidOverlay();
    }

    @Override
    public IRecordPageHeader<T> verifyInboxName(String name) {
        inboxName.shouldHave(exactText(name), TimeUtils.TIMEOUT_XXL);
        return this;
    }

    @Override
    public String getInboxName() {
        inboxName.shouldBe(visible, Duration.ofSeconds(60));
        return inboxName.text();
    }

    @Override
    public IRecordPageHeader<T> verifyInboxStatus(ItemStatus status) {
        inboxStatusField.shouldHave(exactText(LocalizationUtils.translate(status.getLabel())), Duration.ofMinutes(2));
        return this;
    }

    @Override
    public IRecordPageHeader<T> verifyIntakeStatus(ItemStatus status) {
        TimeUtils.waitABit();
        actions().keyDown(Keys.HOME).keyUp(Keys.HOME).build().perform();
        intakeStatusField.shouldBe(visible, TimeUtils.TIMEOUT_XXXL).scrollIntoView(INLINE_CENTER).shouldHave(exactText(LocalizationUtils.translate(status.getLabel())), Duration.ofSeconds(120));
        return this;
    }

    @Override
    public IRecordPageHeader<T> verifyIntakeStatusNotChange(ItemStatus status) {
        TimeUtils.waitABit();
        actions().keyDown(Keys.HOME).keyUp(Keys.HOME).build().perform();
        for (int i = 0; i < 15; i++){
            TimeUtils.waitABit();
            intakeStatusField.shouldBe(visible, TimeUtils.TIMEOUT_XXXL).shouldHave(exactText(LocalizationUtils.translate(status.getLabel())), Duration.ofSeconds(120));
        }
        return this;
    }

    @Override
    public IRecordPageHeader<T> verifyCaseCreationStatus() {
        String statusValue = intakeStatusField.shouldBe(visible).getText();
        assertTrue(List.of(NEW_CASE_CREATED.getLabel(), MARKED_AS_INITIAL.getLabel(), PENDING_AS_INITIAL.getLabel()).contains(statusValue), "Case was not created!");
        return this;
    }

    @Override
    public IRecordPageHeader<T> verifyCaseNumberFilled() {
        caseNumberField.shouldBe(visible).shouldNot(empty);
        TestContext.setCaseNumber(caseNumberField.getText());
        return CaseIntakePageFactory.getWrappedRecordPageHeader(parent, page);
    }

    @Override
    public IRecordPageHeader<T> verifyACKStatus(String status) {
        ackStatus.shouldHave(attribute("title", LocalizationUtils.translate(status)), Duration.ofSeconds(300));
        return this;
    }

    @Override
    public IRecordPageHeader<T> verifyIntakeACKStatus(String status) {
        intakeAckStatus.shouldHave(attribute("title", status), TimeUtils.TIMEOUT_XXXL);
        return this;
    }

    @Override
    public IRecordPageHeader<T> verifyOwner(String name) {
        owner.shouldHave(exactText(name),  TimeUtils.TIMEOUT_XXXL);
        return this;
    }

    @Override
    public String getOwner() {
        return owner.shouldBe(visible, Duration.ofSeconds(120)).text();
    }

    @Override
    public IRecordPageHeader<T> verifyActionButtonExist(boolean isExist) {
        if (isExist) {
            actionButton.should(exist);
        } else {
            actionButton.shouldNot(exist);
        }
        return this;
    }

    @Override
    public DocumentExtractionStatusCIIB getDocumentProcessingStatus() {
        return EnumUtil.searchEnum(DocumentExtractionStatusCIIB.class, s -> s.getName().equalsIgnoreCase(documentProcessingStatus.getText()), documentProcessingStatus.getText());
    }

    @Override
    public String getDocumentProcessingStatusAsString() {
        return documentProcessingStatus.getText();
    }

    @Override
    public ItemStatus getIntakeStatus() {
        return EnumUtil.searchEnum(ItemStatus.class, s -> s.getLabel().equalsIgnoreCase(intakeStatusField.getText()), intakeStatusField.getText());
    }

    @Override
    public ItemStatus getInboxStatus() {
        return EnumUtil.searchEnum(ItemStatus.class, s -> s.getLabel().equalsIgnoreCase(inboxStatusField.getText()), inboxStatusField.getText());
    }

    @Override
    public IRecordPageHeader<T> verifyArchivedFormulaFieldDisplayed(boolean isDisplayed) {
        verifyElementDisplayed(archivedIcon, isDisplayed);
        return CaseIntakePageFactory.getWrappedRecordPageHeader(parent, page);
    }

    @Override
    public IRecordPageHeader<T> verifyArchivedDateDisplayed(boolean isDisplayed) {
        verifyElementDisplayed(archivedDate, isDisplayed);
        if (isDisplayed) {
            String dateTime = archivedDate.getText();
            DateFormat formatter = new SimpleDateFormat("dd-MMM-yyyy hh:mm a");
            formatter.setLenient(false);
            try {
                Date date = formatter.parse(dateTime);
            } catch (ParseException e) {
                //If input date is in different format or invalid.
            }
        }
        return CaseIntakePageFactory.getWrappedRecordPageHeader(parent, page);
    }

    @Override
    public IIntakeItemRecordPage intakeItemRecordPage() {
        return CaseIntakePageFactory.getWrappedIntakeItemRecord();
    }

    @Override
    public IRecordPageHeader<T> verifyCreateNewCaseBtnDisplayed(boolean isDisplayed) {
        expandActionButton();
        verifyElementDisplayed(createNewCaseButton, isDisplayed);
        return this;
    }

    @Override
    public IJustificationWarningOverlay unarchive() {
        expandActionButton();
        unarchiveBtn.shouldBe(visible).execute(JavaScriptFunction.jsClick());
        waitForHTML();
        return UnifiedPageFactory.getJustificationWarningOverlay(UIStrings.UNARCHIVE_JUSTIFICATION);
    }

    @Override
    public IRecordPageHeader<T> verifyArchiveBtnDisplayed(boolean isDisplayed) {
        expandActionButton();
        verifyElementDisplayed(archiveButton, isDisplayed);
        return this;
    }

    @Override
    public IRecordPageHeader<T> verifyUnarchiveBtnDisplayed(boolean isDisplayed) {
        expandActionButton();
        verifyElementDisplayed(unarchiveBtn, isDisplayed);
        return this;
    }

    @Override
    public IRecordPageHeader<T> verifyNewTaskBtnDisplayed(boolean isDisplayed) {
        expandActionButton();
        verifyElementDisplayed(newTaskBtn, isDisplayed);
        return this;
    }

    @Override
    public ITaskOverlay task() {
        expandActionButton();
        newTaskBtn.execute(jsClick());
        return CaseIntakePageFactory.getWrappedTaskOverlay();
    }

    @Override
    public IRecordPageHeader<T> verifyPrintBtnDisplayed(boolean isDisplayed) {
        expandActionButton();
        verifyElementDisplayed(printButton, isDisplayed);
        return this;
    }

    @Override
    public IRecordPageHeader<T> verifyEmailSubject(String subject) {
        Assertions.assertThat(StringUtils.substringAfter(inboxSummary.getText(), "Subject: ")).isEqualTo(subject);
        return this;
    }

    @Override
    public IRecordPageHeader<T> verifyComment(String text) {
        commentField.shouldHave(exactText(text));
        return CaseIntakePageFactory.getWrappedRecordPageHeader(parent, page);
    }

    public IRecordPageHeader<T> expandActionButton() {
        actionButton.shouldHave(enabled, TimeUtils.TIMEOUT_L).scrollIntoView(true);
        if (!Boolean.parseBoolean(actionButton.getAttribute("aria-expanded"))) {
            actionButton.shouldBe(enabled).execute(jsClick());
            dropdownActions.shouldHave(sizeGreaterThan(0));
        }

        return CaseIntakePageFactory.getWrappedRecordPageHeader(parent, page);
    }

    @Override
    public IRecordPageHeader verifyArchiveMultifunctionalCPBtn() {
        multifunctionalCPBtn.execute(jsClick());
        archiveMltfBtn.shouldBe(visible).shouldBe(disabled);
        return CaseIntakePageFactory.getWrappedRecordPageHeader(parent, this);
    }

    @Override
    public IRecordPageHeader verifyCPArchiveBtnVisible(boolean isVisible) {
        multifunctionalCPBtn.execute(jsClick());
        assertEquals(archiveMltfBtn.isDisplayed(), isVisible, "Wrong status of Archive btn");
        return CaseIntakePageFactory.getWrappedRecordPageHeader(parent, this);
    }

    @Override
    public IArchiveCPUIOverlay clickCPArchiveMultifunctionalBtn() {
        multifunctionalCPBtn.shouldBe(enabled).execute(jsClick());
        archiveMltfBtn.shouldBe(visible).execute(jsClick());
        return CaseIntakePageFactory.getWrappedArchiveCPUIOverlay();
    }

    @Override
    public ICasePrintOverlay clickCasePrintMultifunctionalBtn() {
        multifunctionalCPBtn.shouldBe(enabled, Duration.ofSeconds(80)).execute(jsClick());
        casePrintButton.shouldBe(visible).execute(jsClick());
        return CaseIntakePageFactory.getWrappedCasePrintOverlay();
    }

    @Override
    public IRecordPageHeader verifyIconStatus(String icon) {
        SeleniumUtils.verifyElementContainsAttribute(intakeStatusImage, "src", icon);
        return CaseIntakePageFactory.getWrappedRecordPageHeader(parent, this);
    }

    @Override
    public IRecordPageHeader<T> clickACKStatus() {
        ackStatus.shouldHave(visible, Duration.ofMinutes(2)).execute(jsClick());
        waitForHTML();
        return this;
    }

    @Override
    public void verifyACKStatusDisplayed(String status) {
        int count = 30;
        while (!Objects.requireNonNull(ackStatus.shouldBe(visible, Duration.ofSeconds(30)).getAttribute("title")).equalsIgnoreCase(LocalizationUtils.translate(status)) && count > 0) {
            sleep(10000);
            globalHeader.refreshActiveTab();
            count--;
        }
        ackStatus.shouldHave(attribute("title", LocalizationUtils.translate(status)));
    }

    @Override
    public RecordPageHeader<T> verifyMDNStatus(String status) {
        mdnStatus.shouldHave(visible).shouldHave(attribute("title", status));
        return this;
    }

    @Override
    public boolean verifyMDNStatusDisplayed(String status) {
        if (mdnStatus.shouldHave(visible, Duration.ofMinutes(2)).getAttribute("title").equalsIgnoreCase(status)) {
            return true;
        } else {
            return false;
        }
    }

    @Override
    public IRecordPageHeader<T> verifyMDNDate(String date) {
        mdnDate.shouldHave(visible, Duration.ofSeconds(60));
        assertTrue(mdnDate.exists(), "MDN Date Validation");
        return this;
    }
    @Override
    public IRecordPageHeader<T> verifyDateReceivedGMTLabelAndDateTimeFormat(DateTimeFormatter expectedDateTimeFormat) {
        dateReceivedField.shouldHave(visible, TimeUtils.TIMEOUT_XL);
        LocalDateTime dateTime = LocalDateTime.parse(dateReceivedField.getText(), expectedDateTimeFormat);
        assertNotNull(dateTime);
        return this;
    }

    @Override
    public IRecordPageHeader<T> verifyMdnReceivedDateGMTLabelAndDateTimeFormat(DateTimeFormatter expectedDateTimeFormat) {
        mdnDate.shouldHave(visible, TimeUtils.TIMEOUT_XL);
        LocalDateTime dateTime = LocalDateTime.parse(dateReceivedField.getText(), expectedDateTimeFormat);
        assertNotNull(dateTime);
        return this;
    }

    @Override
    public IRecordPageHeader<T> verifyACKImage(final String ackStatus) {
        if (ackStatus.equals(ACKStatus.POSITIVE_ACK.getName())) {
            verifyElementDisplayed(ackPositiveImage, true);
        } else {
            verifyElementDisplayed(ackNegativeImage, true);
        }
        return this;
    }

    @Override
    public IRecordPageHeader<T> closeSection() {
        closeSection.shouldBe(enabled).execute(JavaScriptFunction.jsClick());
        return this;
    }

    @Override
    public IJustificationOverlay clickOnInboxStatus() {
        inboxStatusField.shouldBe(enabled, Duration.ofSeconds(15)).execute(jsClick());
        return UnifiedPageFactory.getJustificationOverlay();
    }

    @Override
    public IRecordPageHeader<T> verifyMarkAsValidBtnDisplayed(boolean isDisplayed) {
        expandActionButton();
        verifyElementDisplayed(markAsValidButton, isDisplayed);
        actionButton.shouldBe(visible);
        return this;
    }
    @Override
    public IRecordPageHeader<T> verifyDateReceivedFieldDisplayed(boolean isDisplayed) {
        verifyElementDisplayed(dateReceivedField, isDisplayed);
        return this;
    }
    @Override
    public IRecordPageHeader<T> verifyDocumentProcessingFielsDisplayed(boolean isDisplayed) {
        verifyElementDisplayed(documentProcessingStatus, isDisplayed);
        return this;
    }
    @Override
    public IRecordPageHeader<T> verifyInboxStatusFieldDisplayed(boolean isDisplayed) {
        verifyElementDisplayed(dateReceivedField, isDisplayed);
        return this;
    }

    @Override
    public IRecordPageHeader verifyInboxRecordStatus(String status) {
        inboxRecordStatus.shouldBe(visible, TimeUtils.TIMEOUT_XXL).shouldHave(text(status), TimeUtils.TIMEOUT_XXL);
        return CaseIntakePageFactory.getWrappedInboxItemRecord().recordPageHeader();
    }

    @Override
    public IChangeBUOverlay changeBU() {
        UnifiedPageFactory.getWrappedGlobalHeader()
                .openMultifunctionalMenuAndClickMenuItem(UIStrings.CHANGE_BU);
        waitForHTML();
        return UnifiedPageFactory.getChangeBUOverlay();
    }

    @Override
    public IRecordPageHeader clickCloseButton() {
        closeButton.shouldBe(visible, TimeUtils.TIMEOUT_XL).click();
        return CaseIntakePageFactory.getWrappedInboxItemRecord().recordPageHeader();
    }
    @Override
    public IRecordPageHeader verifyBusinessUnit(String expectedBusinessUnit) {
        businessUnitField.shouldBe(visible, TimeUtils.TIMEOUT_XXL).shouldHave(text(expectedBusinessUnit), TimeUtils.TIMEOUT_XXL);
        return UnifiedPageFactory.getRecordPageHeader();
    }
    @Override
    public IRecordPageHeader verifyInbox(String expectedInbox) {
        inboxField.shouldBe(visible, TimeUtils.TIMEOUT_XXL).shouldHave(text(expectedInbox), TimeUtils.TIMEOUT_XXL);
        return UnifiedPageFactory.getRecordPageHeader();
    }
    @Override
    public IRecordPageHeader verifyRecordPageHeaderFields(RecordPageHeaderDto recordPageHeaderDto) {
        if(Objects.nonNull(recordPageHeaderDto.getInbox())) {
            verifyInbox(recordPageHeaderDto.getInbox());
        }
        if(Objects.nonNull(recordPageHeaderDto.getBusinessUnit())) {
            verifyBusinessUnit(recordPageHeaderDto.getBusinessUnit());
        }
        if(Objects.nonNull(recordPageHeaderDto.getAckStatus())) {
            verifyIntakeACKStatus(recordPageHeaderDto.getAckStatus());
        }
        if(Objects.nonNull(recordPageHeaderDto.getMdnStatus())) {
            verifyMDNStatus(recordPageHeaderDto.getMdnStatus());
        }
        return UnifiedPageFactory.getRecordPageHeader();
    }

    @Override
    public IChangeBUOverlayCP changeBUCP() {
        expandActionButton();
        changeBUButton.shouldBe(visible).click(ClickOptions.usingJavaScript());
        waitForHTML();
        return UnifiedPageFactory.getChangeBUOverlayCP();
    }
}