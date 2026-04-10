package domain.web.pageobjects.pages.caseintake.inboxitemrecordpage;

import com.codeborne.selenide.ElementsCollection;
import com.codeborne.selenide.Selenide;
import com.codeborne.selenide.SelenideElement;
import data.constans.UIStrings;
import data.enums.AppUser;
import domain.web.page_objects_unified.pages.UnifiedPageFactory;
import domain.web.pageobjects.components.caseintake.*;
import domain.web.pageobjects.overlays.caseintake.itemoverlay.IIntakeCommentsOverlay;
import domain.web.pageobjects.overlays.caseintake.itemoverlay.ITranslationOverlay;
import domain.web.pageobjects.pages.APIPageFactory;
import domain.web.pageobjects.pages.AbstractPage;
import domain.web.pageobjects.pages.CaseIntakePageFactory;
import org.testng.Assert;
import utils.LocalizationUtils;
import utils.SeleniumUtils;
import utils.TestContext;
import utils.TimeUtils;
import utils.wsc.api_query.IntakeQuery;

import java.time.Duration;
import java.util.List;
import java.util.stream.Collectors;

import static com.codeborne.selenide.Condition.*;
import static com.codeborne.selenide.Selenide.*;
import static java.time.Duration.ofMinutes;
import static java.time.Duration.ofSeconds;
import static utils.JavaScriptFunction.waitForHTML;

public class InboxItemRecordPage extends AbstractPage implements IInboxItemRecordPage {

    private final SelenideElement parent = $(".active div.active.oneWorkspace"),
            popup = parent.$("section[role=dialog]"),
            recognizeFormBtn = parent.$x(".//a[text()='" + LocalizationUtils.translate("Recognize Form") + "']"),
            classifyFormBtn = parent.$x(".//a[text()='Classify Form']"),
            updateNotificator = parent.$x(".//div[contains(@class,'SObjectUpdateNotificator') and not(contains(@class,'Request'))]"),
            documentPreviewButton = parent.$$x(".//button").findBy(exactText(LocalizationUtils.translate("Open In New Window"))),
            onHoldToasterMessage = $x("//div[@class='forceVisualMessageQueue']").$x(".//span[@class='toastMessage forceActionsText']"),
            sourceGroupComponent = parent.$("div.page-section.page-right"),
            documentProcessingButton = parent.$$("button").findBy(text(LocalizationUtils.translate(UIStrings.SEND_FOR_PROCESSING)));

    @Override
    public IRecordPageHeader<InboxItemRecordPage> recordPageHeader() {
        return CaseIntakePageFactory.getWrappedRecordPageHeader(parent, this);
    }

    @Override
    public ISourceDocumentsComponent<InboxItemRecordPage> getSourceDocumentsComponent() {
        return CaseIntakePageFactory.getWrappedSourceDocumentsComponent(parent, this);
    }

    @Override
    public ITranslationOverlay getTranslationOverlay() {
        return CaseIntakePageFactory.getTranslationOverlay();
    }

    @Override
    public IIntakeCommentsOverlay getCommentsOverlay() {
        return CaseIntakePageFactory.getWrappedIntakeCommentsOverlay();
    }

    @Override
    public ISourceGroupsComponent<InboxItemRecordPage> getSourceGroupsComponent() {
        return CaseIntakePageFactory.getWrappedSourceGroupsComponent(parent, this);
    }

    @Override
    public IInboxItemRecordPage verifyPopupNotDisplayed() {
        waitForHTML();
        Selenide.refresh();
        try {
            // Check if alert appears on the screen.
            // It appears on every page refresh and navigation after user uploaded attachments manually.
            Selenide.switchTo().alert().accept();
        } catch (Throwable e) {
            // Ignore this, because alert is not present
        }
        waitForHTML();
        popup.shouldNot(exist, ofSeconds(30));
        return this;
    }

    @Override
    public IInboxItemRecordPage verifyRecognizeFormDisappear() {
        TimeUtils.tryWaitUntil(recognizeFormBtn::isDisplayed, TimeUtils.TIMEOUT_XL);
        recognizeFormBtn.shouldHave(disappear, TimeUtils.TIMEOUT_XXXL);
        return CaseIntakePageFactory.getWrappedInboxItemRecord();
    }

    @Override
    public IInboxItemRecordPage verifyClassifyFormDisappear() {
        TimeUtils.tryWaitUntil(classifyFormBtn::isDisplayed, TimeUtils.TIMEOUT_XL);
        classifyFormBtn.shouldHave(disappear, TimeUtils.TIMEOUT_XXXL);
        return CaseIntakePageFactory.getWrappedInboxItemRecord();
    }
    @Override
    public IUpdateNotificatorComponent getUpdateNotificator() {
        updateNotificator.should(appear, ofMinutes(7));
        return CaseIntakePageFactory.getWrappedUpdateNotificatorComponent();
    }

    @Override
    public IUpdateNotificatorComponent getUpdateNotificator(Duration time) {
        updateNotificator.should(appear, time);
        return CaseIntakePageFactory.getWrappedUpdateNotificatorComponent();
    }

    @Override
    public IInboxItemRecordPage verifyIsOpenInNewWindowButtonExist(Boolean state) {
        documentPreviewButton.shouldHave(state ? exist : not(exist));
        return CaseIntakePageFactory.getWrappedInboxItemRecord();
    }

    @Override
    public IBoxPreviewerComponent getBoxPreviewerComponent() {
        return CaseIntakePageFactory.getWrappedBoxPreviewerComponent(parent);
    }

    @Override
    public IInboxItemRecordPage verifyOnHoldToasterMessage(String message) {
        onHoldToasterMessage.shouldHave(exactText(message));
        return CaseIntakePageFactory.getWrappedInboxItemRecord();
    }
    @Override
    public IInboxItemRecordPage verifyThatTextIsPresentInThePageHeader(String expectedText) {
        parent.$x(".//div[contains(@class, 'slds-page-header')]//*[text()='" + expectedText + "']").shouldBe(visible, TimeUtils.TIMEOUT_XL);
        return CaseIntakePageFactory.getWrappedInboxItemRecord();
    }

    @Override
    public boolean isSourceGroupComponentDisplayed() {
        return sourceGroupComponent.isDisplayed();
    }

    @Override
    public IIntakeItemsComponent<InboxItemRecordPage> getIntakeItemsComponent() {
        return CaseIntakePageFactory.getWrappedIntakeItemsComponent(parent, this);
    }
    private List<String> fetchCreatedIntakeNumbers() {
        Selenide.refresh();
        ElementsCollection elements = parent.$$x(".//c-intake-items//a[contains(text(),'IT')]");
        elements.get(0).shouldBe(appear, Duration.ofMinutes(5));
        return elements.stream().map((el -> el.shouldBe(visible, TimeUtils.TIMEOUT_XL).getText())).collect(Collectors.toList());
    }

    @Override
    public IInboxItemRecordPage waitUntilInboxItemNumberIsDisplayed() {
        TimeUtils.tryWaitUntil(()->!fetchCreatedIntakeNumbers().isEmpty(), TimeUtils.TIMEOUT_XXXL);
        return CaseIntakePageFactory.getWrappedInboxItemRecord();
    }

    @Override
    public IInboxItemRecordPage refreshUntilDocumentProcessingStatusIsCompleted() {
        RecordPageHeader recordPageHeader = new RecordPageHeader(parent, this);
        for (int i = 0; i <= 50; i++) {
            Selenide.refresh();
            TimeUtils.waitABit(TimeUtils.TIMEOUT_L);
            TimeUtils.tryWaitUntil(()-> recordPageHeader.getDocumentProcessingStatusAsString().equalsIgnoreCase(LocalizationUtils.translate("Complete")), TimeUtils.TIMEOUT_XL);
            if (recordPageHeader.getDocumentProcessingStatusAsString().equalsIgnoreCase(LocalizationUtils.translate("Complete"))){
                break;
            }
            if (!(recordPageHeader.getDocumentProcessingStatusAsString().equalsIgnoreCase(LocalizationUtils.translate("In Progress")) || recordPageHeader().getDocumentProcessingStatusAsString().equalsIgnoreCase(LocalizationUtils.translate("Complete")))){
                throw new IllegalStateException("Document processing status is different from 'In Progress' and 'Complete'");
            }
        }
        return CaseIntakePageFactory.getWrappedInboxItemRecord();
    }
    @Override
    public List<String> waitUntilSourceGroupCreationAndAcceptAllGroups() {
        refreshUntilDocumentProcessingStatusIsCompleted();
        waitUntilInboxItemNumberIsDisplayed();
        List<String> intakeIds = fetchCreatedIntakeNumbers().stream()
                .map(IntakeQuery::getIntakeIdByIntakeNameD)
                .collect(Collectors.toList());
        TestContext.setIntakeId(intakeIds.get(0));
        TestContext.setIntakeNumber(APIPageFactory.getIntakeQuery().getIntakeNameById(AppUser.SYSTEM_ADMIN_USER, TestContext.getIntakeId()));
        return intakeIds;
    }
    @Override
    public List<String> waitUntilSourceGroupCreationAndAcceptAllGroups(AppUser intakeBuUser) {
        refreshUntilDocumentProcessingStatusIsCompleted();
        waitUntilInboxItemNumberIsDisplayed();
        List<String> intakeIds = fetchCreatedIntakeNumbers().stream()
                .map(e -> IntakeQuery.getIntakeIdByIntakeNameD(e, intakeBuUser))
                .collect(Collectors.toList());
        TestContext.setIntakeId(intakeIds.get(0));
        TestContext.setIntakeNumber(APIPageFactory.getIntakeQuery().getIntakeNameById(intakeBuUser, TestContext.getIntakeId()));
        return intakeIds;
    }
    @Override
    public List<String> processE2BInboxToGetIntake(String inboxId) {
        // Change inbox owner
        APIPageFactory.getAPIUpdate()
                .changeInboxOwner(inboxId, TestContext.getAppUser());
        // Open inbox
        UnifiedPageFactory.getWrappedGlobalHeader()
                .navigateToInboxById(inboxId);
        return waitUntilSourceGroupCreationAndAcceptAllGroups();
    }
    @Override
    public List<String> processE2BInboxToGetIntake(String inboxId, AppUser intakeBuUser) {
        // Change inbox owner
        APIPageFactory.getAPIUpdate()
                .changeInboxOwner(inboxId, TestContext.getAppUser());
        // Open inbox
        UnifiedPageFactory.getWrappedGlobalHeader()
                .navigateToInboxById(inboxId);
        return waitUntilSourceGroupCreationAndAcceptAllGroups(intakeBuUser);
    }

    @Override
    public IInboxItemRecordPage refreshUntilDocumentProcessingStatusIsCompletedOrInProgress() {
        RecordPageHeader recordPageHeader = new RecordPageHeader(parent, this);
        for (int i = 0; i <= 50; i++) {
            Selenide.refresh();
            TimeUtils.waitABit(TimeUtils.TIMEOUT_L);
            TimeUtils.tryWaitUntil(()-> recordPageHeader.getDocumentProcessingStatusAsString().equalsIgnoreCase(LocalizationUtils.translate("Complete")), TimeUtils.TIMEOUT_XL);
            if (recordPageHeader.getDocumentProcessingStatusAsString().equalsIgnoreCase(LocalizationUtils.translate("In Progress")) || recordPageHeader().getDocumentProcessingStatusAsString().equalsIgnoreCase(LocalizationUtils.translate("Complete"))){
                break;
            }
        }
        return CaseIntakePageFactory.getWrappedInboxItemRecord();
    }
    @Override
    public IInboxItemRecordPage refreshUntilDocumentProcessingStatusIsCompletedAndRecognizeFormIfAppears() {
        RecordPageHeader recordPageHeader = new RecordPageHeader(parent, this);
        for (int i = 0; i <= 100; i++) {
            Selenide.refresh();
            TimeUtils.waitABit(TimeUtils.TIMEOUT_L);
            TimeUtils.tryWaitUntil(()-> recordPageHeader.getDocumentProcessingStatusAsString().equalsIgnoreCase(LocalizationUtils.translate("Complete")), TimeUtils.TIMEOUT_XL);
            if (recordPageHeader.getDocumentProcessingStatusAsString().equalsIgnoreCase(LocalizationUtils.translate("Complete"))){
                break;
            }
            if (recognizeFormBtn.exists()){
                getSourceGroupsComponent().openRecognizeForm().openRecognizeFormFrame()
                        .validateAllFields()
                        .ok()
                        .closeRecognizeForm()
                        .refreshUntilDocumentProcessingStatusIsCompletedOrInProgress()
                        .refreshUntilDocumentProcessingStatusIsCompleted();
                break;
            }
            if (classifyFormBtn.exists()){
                getSourceGroupsComponent().openRecognizeForm().openRecognizeFormFrame()
                        .clickReview()
                        .ok()
                        .closeRecognizeForm()
                        .refreshUntilDocumentProcessingStatusIsCompletedOrInProgress()
                        .refreshUntilDocumentProcessingStatusIsCompleted();
                break;
            }
        }
        return CaseIntakePageFactory.getWrappedInboxItemRecord();
    }

    @Override
    public List<String> processDocumentsAndAcceptAllGroups(String documentName, boolean isFilterIntakeWithCaseTypeNonEmpty) {
        getSourceDocumentsComponent()
                .sendDocumentsOnProcessing()
                .selectFile(documentName)
                .clickSendForProcessing()
                .refreshUntilDocumentProcessingStatusIsCompletedAndRecognizeFormIfAppears();
        getSourceGroupsComponent().clickOnAcceptAllGroupButton();
        waitUntilInboxItemNumberIsDisplayed();
        List<String> intakeNumbers = fetchCreatedIntakeNumbers();
        Assert.assertFalse(intakeNumbers.isEmpty(), "Intake Numbers are empty");
        String intakeNumber = isFilterIntakeWithCaseTypeNonEmpty
                ? intakeNumbers.stream().filter(el -> APIPageFactory.getIntakeQuery().checkIfIntakeIsAccessibleAndHasCaseTypeNonEmpty(el)).findAny().get()
                : intakeNumbers.get(0);
        TestContext.setIntakeNumber(intakeNumber);
        TestContext.setIntakeId(IntakeQuery.getIntakeIdByIntakeNameD(intakeNumber));
        return intakeNumbers;
    }

    @Override
    public IInboxItemRecordPage waitUntilLoaded() {
        TimeUtils.tryWaitUntil(
                () ->
            parent.$x(".//*[contains(@class, 'InboxStatus')]").exists(), TimeUtils.TIMEOUT_XXXL);
        Selenide.refresh();
        return UnifiedPageFactory.getWrappedInboxItemRecord();
    }
}