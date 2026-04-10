package domain.web.page_objects_unified.overlays;

import com.codeborne.selenide.Condition;
import com.codeborne.selenide.ElementsCollection;
import com.codeborne.selenide.Selenide;
import com.codeborne.selenide.SelenideElement;
import db.labels.UiSheetLabelsFromSnowflake_A_C;
import db.labels.UiSheetLabelsFromSnowflake_D_L;
import db.labels.UiSheetLabelsFromSnowflake_M_Z;
import data.constans.UIStrings;
import domain.web.page_objects_unified.pages.UnifiedPageFactory;
import domain.web.pageobjects.components.salesforce.GlobalHeader;
import org.testng.Assert;
import data.sobjectfields.QueryLetterFields;
import utils.JavaScriptFunction;
import utils.SeleniumUtils;
import utils.TimeUtils;

import java.util.List;

import static com.codeborne.selenide.WebDriverRunner.getWebDriver;

public class QueryLetterFullView implements IQueryLetterFullView {

    private final SelenideElement parent = GlobalHeader.ACTIVE_WINDOW_PARENT;
    private final ElementsCollection attachedFileNamesElements = parent.$$x(".//table[@aria-describedby='attachments']//td[./text()]");

    private String getFieldText(String fieldLabel) {
        return parent.$x(".//record_flexipage-record-field[.//text()='" + fieldLabel + "']//div[contains(@class, 'slds-form-element__control')]").shouldBe(Condition.visible, TimeUtils.TIMEOUT_XL).scrollIntoView(SeleniumUtils.INLINE_CENTER).getText();
    }

    private SelenideElement attachmentPreview(String attachmentFileName) {
        return parent.$x(".//table[@aria-describedby='attachments']//tr[.//text()='" + attachmentFileName + "']//button");
    }

    private int getTableColumnSizeInEmailDetails(String tableName) {
        return parent.$x(".//table//td[text()='"+tableName+"']").parent().parent().shouldBe(Condition.visible, TimeUtils.TIMEOUT_XL)
                .scrollIntoView(SeleniumUtils.INLINE_CENTER).$$x(".//tr[2]//td").size();
    }

    private ElementsCollection getTableColumnNameInEmailDetails(String tableName) {
        return parent.$x(".//table//td[text()='"+tableName+"']").parent().parent().shouldBe(Condition.visible, TimeUtils.TIMEOUT_XL)
                .scrollIntoView(SeleniumUtils.INLINE_CENTER).$$x(".//td[1]");
    }

    private ElementsCollection getTableColumnValueInEmailDetails(String tableName,String productName) {
        return parent.$x(".//table//td[text()='"+tableName+"']").parent().parent().shouldBe(Condition.visible, TimeUtils.TIMEOUT_XL)
                .scrollIntoView(SeleniumUtils.INLINE_CENTER).$x(".//*[text()='"+productName+"']").parent().$$x(".//td");
    }

    private ElementsCollection getTableLabelNameInEmailDetails(String tableName) {
        return parent.$x(".//table//td[text()='"+tableName+"']").parent().parent().shouldBe(Condition.visible, TimeUtils.TIMEOUT_XL)
                .scrollIntoView(SeleniumUtils.INLINE_CENTER).$$x(".//tr[2]//td");
    }


    @Override
    public IQueryLetterFullView verifyTableColumnNameInEmailBody(String tableName, List<String> expectedColumnName) {
        Assert.assertTrue(getTableColumnNameInEmailDetails(tableName).texts().equals(expectedColumnName),  "table column does not match");
        return UnifiedPageFactory.getQueryLetterFullView();
    }

    @Override
    public IQueryLetterFullView verifyTableRowValueInEmailBody(String tableName, String ProductName, String expectedvalue) {
        Assert.assertTrue(getTableColumnValueInEmailDetails(tableName,ProductName).texts().contains(expectedvalue),  "table row value does not match");
        return UnifiedPageFactory.getQueryLetterFullView();
    }

    @Override
    public IQueryLetterFullView verifyTableLabelNameInEmailBody(String tableName, List<String> expectedLabelName) {
        Assert.assertTrue(getTableLabelNameInEmailDetails(tableName).texts().equals(expectedLabelName),  "table label does not match");
        return UnifiedPageFactory.getQueryLetterFullView();
    }

    @Override
    public IQueryLetterFullView verifyTableColumnSizeInEmailBody(String tableName, int expectedcount) {
        Assert.assertEquals(getTableColumnSizeInEmailDetails(tableName), expectedcount, "table count does not match");
        return UnifiedPageFactory.getQueryLetterFullView();
    }

    @Override
    public IQueryLetterFullView verifyStatus(String expectedStatus) {
        if (!getFieldText(QueryLetterFields.STATUS.getLabel()).equals(expectedStatus)) {
            TimeUtils.tryWaitUntil(() -> {
                Selenide.refresh();
                return getFieldText(QueryLetterFields.STATUS.getLabel()).equals(expectedStatus);
            }, TimeUtils.TIMEOUT_XXL);
        }
        Assert.assertEquals(getFieldText(QueryLetterFields.STATUS.getLabel()), expectedStatus, "Status does not match");
        return UnifiedPageFactory.getQueryLetterFullView();
    }

    @Override
    public IQueryLetterFullView verifyFileNamesArePresentInListOfAttachedFiles(List<String> expectedFileNames) {
        TimeUtils.tryWaitUntil(() -> attachedFileNamesElements.size() > 0);
        List<String> actualFileNames = attachedFileNamesElements.texts();
        Assert.assertEquals(actualFileNames.size(), expectedFileNames.size(), "List of File Name does not match");
        Assert.assertTrue(actualFileNames.containsAll(expectedFileNames), "List of File Name does not match");
        Assert.assertTrue(expectedFileNames.containsAll(actualFileNames), "List of File Name does not match");
        return UnifiedPageFactory.getQueryLetterFullView();
    }

    @Override
    public IQueryLetterAttachmentDocumentPreview clickOnAttachmentPreview(String attachmentFileName) {
        int windowsCountBeforeClickingAttachmentPreview = getWebDriver().getWindowHandles().size();
        attachmentPreview(attachmentFileName).shouldBe(Condition.visible, TimeUtils.TIMEOUT_XL).execute(JavaScriptFunction.jsClick());
        TimeUtils.tryWaitUntil(() -> getWebDriver().getWindowHandles().size() > windowsCountBeforeClickingAttachmentPreview);
        UnifiedPageFactory.getWrappedGlobalHeader().switchToNewTab();
        return UnifiedPageFactory.getQueryLetterAttachmentDocumentPreview();
    }

    @Override
    public IQueryLetterFullView verifySender(String sender) {
        TimeUtils.tryWaitUntil(() -> getFieldText(UiSheetLabelsFromSnowflake_M_Z.SENDER__QUERY_LETTER__QUERY_LETTER_DETAILS.getLocalizedLabel()).equals(sender), TimeUtils.TIMEOUT_XL);
        Assert.assertEquals(getFieldText(UiSheetLabelsFromSnowflake_M_Z.SENDER__QUERY_LETTER__QUERY_LETTER_DETAILS.getLocalizedLabel()), sender);
        return UnifiedPageFactory.getQueryLetterFullView();
    }

    @Override
    public IQueryLetterFullView verifyRecipients(String recipients) {
        TimeUtils.tryWaitUntil(() -> getFieldText(UiSheetLabelsFromSnowflake_M_Z.RECIPIENTS__QUERY_LETTER__QUERY_LETTER_DETAILS.getLocalizedLabel()).equals(recipients), TimeUtils.TIMEOUT_XL);
        Assert.assertEquals(getFieldText(UiSheetLabelsFromSnowflake_M_Z.RECIPIENTS__QUERY_LETTER__QUERY_LETTER_DETAILS.getLocalizedLabel()), recipients);
        return UnifiedPageFactory.getQueryLetterFullView();
    }

    @Override
    public IQueryLetterFullView verifyCc(String cc) {
        TimeUtils.tryWaitUntil(() -> getFieldText(UiSheetLabelsFromSnowflake_A_C.CC__QUERY_LETTER__QUERY_LETTER_DETAILS.getLocalizedLabel()).equals(cc), TimeUtils.TIMEOUT_XL);
        Assert.assertEquals(getFieldText(UiSheetLabelsFromSnowflake_A_C.CC__QUERY_LETTER__QUERY_LETTER_DETAILS.getLocalizedLabel()), cc);
        return UnifiedPageFactory.getQueryLetterFullView();
    }

    @Override
    public IQueryLetterFullView verifyBcc(String bcc) {
        TimeUtils.tryWaitUntil(() -> getFieldText(UiSheetLabelsFromSnowflake_A_C.BCC__QUERY_LETTER__QUERY_LETTER_DETAILS.getLocalizedLabel()).equals(bcc), TimeUtils.TIMEOUT_XL);
        Assert.assertEquals(getFieldText(UiSheetLabelsFromSnowflake_A_C.BCC__QUERY_LETTER__QUERY_LETTER_DETAILS.getLocalizedLabel()), bcc);
        return UnifiedPageFactory.getQueryLetterFullView();
    }

    @Override
    public IQueryLetterFullView verifySubject(String subject) {
        TimeUtils.tryWaitUntil(() -> getFieldText(UiSheetLabelsFromSnowflake_M_Z.SUBJECT__QUERY_LETTER__QUERY_LETTER_DETAILS.getLocalizedLabel()).equals(subject), TimeUtils.TIMEOUT_XL);
        Assert.assertEquals(getFieldText(UiSheetLabelsFromSnowflake_M_Z.SUBJECT__QUERY_LETTER__QUERY_LETTER_DETAILS.getLocalizedLabel()), subject);
        return UnifiedPageFactory.getQueryLetterFullView();
    }

    @Override
    public IQueryLetterFullView verifyEmailBody(String emailBody) {
        TimeUtils.tryWaitUntil(() -> getFieldText(UiSheetLabelsFromSnowflake_D_L.EMAIL_BODY__QUERY_LETTER__QUERY_LETTER_DETAILS.getLocalizedLabel()).equals(emailBody), TimeUtils.TIMEOUT_XL);
        Assert.assertEquals(getFieldText(UiSheetLabelsFromSnowflake_D_L.EMAIL_BODY__QUERY_LETTER__QUERY_LETTER_DETAILS.getLocalizedLabel()), emailBody);
        return UnifiedPageFactory.getQueryLetterFullView();
    }
    @Override
    public IQueryLetterFullView verifyTimestamp(String timestamp) {
        TimeUtils.tryWaitUntil(() -> getFieldText(UIStrings.TIMESTAMP).equals(timestamp), TimeUtils.TIMEOUT_XL);
        Assert.assertEquals(getFieldText(UIStrings.TIMESTAMP), timestamp);
        return UnifiedPageFactory.getQueryLetterFullView();
    }
}
