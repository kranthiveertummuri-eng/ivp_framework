package domain.web.page_objects_unified.overlays;

import com.codeborne.selenide.Condition;
import com.codeborne.selenide.Selenide;
import com.codeborne.selenide.SelenideElement;
import data.constans.UIStrings;
import data.enums.caseintake.Button;
import domain.web.page_objects_unified.pages.ICaseDetails;
import domain.web.page_objects_unified.pages.UnifiedPageFactory;
import domain.web.pageobjects.pages.CaseIntakePageFactory;
import domain.web.pageobjects.pages.caseintake.intakemanualcreation.IIntakeManualCreationPage;
import utils.JavaScriptFunction;
import utils.LocalizationUtils;
import utils.TimeUtils;

import static com.codeborne.selenide.Condition.*;
import static com.codeborne.selenide.Selenide.$$;
import static com.codeborne.selenide.Selenide.$x;
import static utils.JavaScriptFunction.waitForHTML;
import static utils.SeleniumUtils.verifyElementDisplayed;

public class NoticeOverlay implements INoticeOverlay {
    private final SelenideElement parent = $x("//div[contains(@class, 'slds-modal__container')][.//header//text()='" + LocalizationUtils.translate(UIStrings.NOTICE) + "']");
    private SelenideElement closeButton = parent.$$("button").find(Condition.exactText(LocalizationUtils.translate("Close"))),
            okButton = parent.$x(".//button[text() = '" + Button.OK.getName() + "']"),
            localBlankErrorMessage = $$("li").findBy(text(LocalizationUtils.translate(UIStrings.LOCAL_RECEIPT_DATE_IS_MANDATORY_ERROR))),
            centralBlankErrorMessage = $$("li").findBy(text(LocalizationUtils.translate(UIStrings.CENTRAL_RECEIPT_DATE_IS_MANDATORY_ERROR))),
            centralFutureErrorMessage = $$("li").findBy(exactText(LocalizationUtils.translate(UIStrings.CENTRAL_RECEIPT_DATE_CANNOT_BE_A_FUTURE_DATE_ERROR))),
            localFutureErrorMessage = $$("li").findBy(exactText(LocalizationUtils.translate(UIStrings.LOCAL_RECEIPT_DATE_CANNOT_BE_A_FUTURE_DATE_ERROR))),
            centralEarlierErrorMessage = $$("li").findBy(exactText("The Central receipt date should not be less than Local Receipt Date.")),
            studyRecordErrorMessage = $$("li").findBy(exactText("Study: Record could not be deleted as at least one record should be present.")),
            productFromStudyRecordErrorMessage = $$("li").findBy(exactText("Study Products: Record could not be deleted as at least one record should be present.")),
            reporterDeleteErrorMessage = $$("li").findBy(exactText("Reporters: Record could not be deleted as at least one record should be present.")),
            noResultsFoundError = $$("li").findBy(exactText("No Results Found")),
            noRecordsFound = parent.$x(".//lightning-formatted-text[text() = 'No records found']"),
            selectSeriosnessCriteria = parent.$x(".//li[text() = 'Please select seriousness criteria']"),
            noticePopupMessage = $x("//section[@role='alertdialog'][.//h2[text()='" + UIStrings.NOTICE + "']]//li");


    @Override
    public INoticeOverlay verifyBlankLocalANDCentralErrors() {
        waitForHTML();
        Selenide.sleep(4000);
        verifyElementDisplayed(localBlankErrorMessage, true);
        verifyElementDisplayed(centralBlankErrorMessage, true);
        return CaseIntakePageFactory.getWrappedNoticeOverlay();
    }

    @Override
    public INoticeOverlay verifyBlankCentralErrors() {
        verifyElementDisplayed(centralBlankErrorMessage, true);
        return CaseIntakePageFactory.getWrappedNoticeOverlay();
    }

    @Override
    public INoticeOverlay verifyBlankLocalErrors() {
        verifyElementDisplayed(localBlankErrorMessage, true);
        return CaseIntakePageFactory.getWrappedNoticeOverlay();
    }

    @Override
    public INoticeOverlay verifyCRDEarlierError() {
        Selenide.sleep(4000);
        verifyElementDisplayed(centralEarlierErrorMessage, true);
        return CaseIntakePageFactory.getWrappedNoticeOverlay();
    }

    @Override
    public INoticeOverlay verifyCRDFutureError() {
        Selenide.sleep(4000);
        verifyElementDisplayed(centralFutureErrorMessage, true);
        return CaseIntakePageFactory.getWrappedNoticeOverlay();
    }

    @Override
    public INoticeOverlay verifyLRDFutureError() {
        Selenide.sleep(4000);
        verifyElementDisplayed(localFutureErrorMessage, true);
        return CaseIntakePageFactory.getWrappedNoticeOverlay();
    }

    @Override
    public INoticeOverlay verifyStudyRecordError() {
        verifyElementDisplayed(studyRecordErrorMessage, true);
        return CaseIntakePageFactory.getWrappedNoticeOverlay();
    }

    @Override
    public INoticeOverlay verifyProductRecordError() {
        verifyElementDisplayed(productFromStudyRecordErrorMessage, true);
        return CaseIntakePageFactory.getWrappedNoticeOverlay();
    }

    @Override
    public INoticeOverlay verifyReporterDeleteError() {
        verifyElementDisplayed(reporterDeleteErrorMessage, true);
        return CaseIntakePageFactory.getWrappedNoticeOverlay();
    }

    @Override
    public INoticeOverlay verifyNoResultsFoundError() {
        verifyElementDisplayed(noResultsFoundError, true);
        return CaseIntakePageFactory.getWrappedNoticeOverlay();
    }

    @Override
    public IIntakeManualCreationPage close() {
        closeButton.execute(JavaScriptFunction.jsClick());
        return CaseIntakePageFactory.getWrappedIntakeManualCreationPage();
    }

    @Override
    public ICaseDetails ok() {
        okButton.execute(JavaScriptFunction.jsClick());
        return UnifiedPageFactory.getCaseDetailsPage();
    }

    @Override
    public INoticeOverlay verifyNoRecordsFoundError() {
        verifyElementDisplayed(noRecordsFound, true);
        return CaseIntakePageFactory.getWrappedNoticeOverlay();
    }


    @Override
    public INoticeOverlay verifySeriosnessCriteriaWarning() {
        verifyElementDisplayed(selectSeriosnessCriteria, true);
        return CaseIntakePageFactory.getWrappedNoticeOverlay();
    }

    @Override
    public INoticeOverlay verifyNoticePopupDisplayed() {
        SelenideElement noticePopup = $x("//h2[text()='" + LocalizationUtils.translate("Notice") + "']");
        noticePopup.shouldBe(visible, TimeUtils.TIMEOUT_XXL);
        return UnifiedPageFactory.getNoticeOverlay();
    }

    @Override
    public INoticeOverlay verifyNoticePopupMessage(String message) {
        noticePopupMessage.shouldBe(visible, TimeUtils.TIMEOUT_XXL).shouldHave(text(message));
        return UnifiedPageFactory.getNoticeOverlay();
    }

}
