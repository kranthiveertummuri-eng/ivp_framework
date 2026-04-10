package domain.web.pageobjects.overlays.submissions.reportsubmission;

import com.codeborne.selenide.*;
import domain.web.pageobjects.pages.SubmissionsPageFactory;
import helpers.EnvironmentHelper;
import org.assertj.core.api.Assertions;
import utils.WaitUtils;

import java.util.List;

import static com.codeborne.selenide.Selenide.$x;
import static java.lang.String.format;

public class EmailSubmissionOverlay implements IEmailSubmissionOverlay {

    private final SelenideElement parent = $x("//"+ EnvironmentHelper.ENV.getCSNameSpace() +"-report-email-submission-modal");
    private final SelenideElement icsrAttachmentSection = parent.$x(".//c-i-c-s-r-attachment-data-table");
    private final SelenideElement emailBody = parent.$x(".//lightning-formatted-rich-text[contains(@class, 'slds-rich-text-editor__output')]");
    private final SelenideElement sendBtn = parent.$x(".//button[contains(text(), 'Send')]");
    private final SelenideElement subject = parent.$x(".//lightning-input[@title='subject']//input");
    private final SelenideElement toSection = parent.$x(".//lightning-input[@title='to']//input");
    private final SelenideElement finalReport = parent.$x(".//label[contains(text(), 'Final Report :')]").closest("div").$("ul li");

    private final ElementsCollection fileNames = icsrAttachmentSection.$$x(".//th[@data-label='File Name']");


    @Override
    public IEmailSubmissionOverlay verifyDocumentsNames(List<String> documentsName) {
        fileNames.shouldHave(CollectionCondition.exactTexts(documentsName));
        return SubmissionsPageFactory.getEmailSubmissionOverlay();
    }

    @Override
    public IEmailSubmissionOverlay verifyDocumentsTableIsEmpty() {
        fileNames.shouldHave(CollectionCondition.size(0));
        return SubmissionsPageFactory.getEmailSubmissionOverlay();
    }

    @Override
    public IEmailSubmissionOverlay verifyFinalReportExist() {
        finalReport.shouldHave(Condition.exist).text().startsWith("FINAL");
        return SubmissionsPageFactory.getEmailSubmissionOverlay();
    }

    @Override
    public IEmailSubmissionOverlay verifyFinalPreviewReportExist() {
        finalReport.$x(".//lightning-primitive-icon").shouldHave(Condition.visible);
        return SubmissionsPageFactory.getEmailSubmissionOverlay();
    }

    @Override
    public IEmailSubmissionOverlay verifyToSectionExist() {
        toSection.shouldHave(Condition.visible);
        return SubmissionsPageFactory.getEmailSubmissionOverlay();
    }

    @Override
    public IEmailSubmissionOverlay verifySubjectSectionExist() {
        subject.shouldHave(Condition.visible);
        return SubmissionsPageFactory.getEmailSubmissionOverlay();
    }

    @Override
    public IEmailSubmissionOverlay verifyEmailSubmissionSubject(String caseNumber, String reportName) {
        subject.shouldHave(Condition.value(format("IVP Case %s  Report - %s Attached for Submission", caseNumber, reportName)));
        return SubmissionsPageFactory.getEmailSubmissionOverlay();
    }

    @Override
    public IEmailSubmissionOverlay verifyEmailSubmissionSubjectEditable() {
        subject.shouldHave(Condition.editable);
        return SubmissionsPageFactory.getEmailSubmissionOverlay();
    }

    @Override
    public IEmailSubmissionOverlay verifyEmailSubmissionToSectionValue(String email) {
        toSection.shouldHave(Condition.value(email));
        return SubmissionsPageFactory.getEmailSubmissionOverlay();
    }

    @Override
    public IEmailSubmissionOverlay verifyEmailSubmissionToSectionDisabled() {
        toSection.shouldNotHave(Condition.editable);
        return SubmissionsPageFactory.getEmailSubmissionOverlay();
    }

    @Override
    public IEmailSubmissionOverlay verifyReportPreviewButtonDisplayedForDocuments(List<String> documentsName) {
        documentsName.forEach(documentName -> fileNames.find(Condition.text(documentName))
                .parent()
                .$x(".//td[@data-label='Preview']")
                .shouldBe(Condition.exist));
        return SubmissionsPageFactory.getEmailSubmissionOverlay();
    }

    @Override
    public IEmailSubmissionOverlay verifySelectCheckboxDisplayedForDocuments(List<String> documentsName) {
        documentsName.forEach(documentName -> fileNames.find(Condition.text(documentName))
                .parent()
                .$x(".//td[contains(@data-col-key-value, 'SELECTABLE_CHECKBOX')]")
                .shouldBe(Condition.exist));
        return SubmissionsPageFactory.getEmailSubmissionOverlay();
    }

    @Override
    public IEmailSubmissionOverlay selectCheckboxDisplayedForDocuments(List<String> documentsName) {
        documentsName.forEach(documentName -> fileNames.find(Condition.text(documentName))
                .parent()
                .$x(".//td[contains(@data-col-key-value, 'SELECTABLE_CHECKBOX')]//input")
                .shouldBe(Condition.exist)
                .click(ClickOptions.usingJavaScript()));
        return SubmissionsPageFactory.getEmailSubmissionOverlay();
    }

    @Override
    public IEmailSubmissionOverlay verifyEmailSubmissionBodyContainsTexts(List<String> emailBodyTexts){
        WaitUtils.waitForSpinnerToDisappear();
        emailBodyTexts.forEach(this::verifyEmailSubmissionBodyContainsText);
        return SubmissionsPageFactory.getEmailSubmissionOverlay();
    }

    @Override
    public IEmailSubmissionOverlay verifyEmailSubmissionBodyContainsText(String emailBodyText){
       Assertions.assertThat(emailBody.getText().replaceAll("\n", " ")).as("Email Submission body is not containing text: " + emailBodyText)
               .contains(emailBodyText);
       return SubmissionsPageFactory.getEmailSubmissionOverlay();
    }

    @Override
    public void clickSendButton() {
        WaitUtils.waitForSpinnerToDisappear();
        sendBtn.shouldBe(Condition.interactable).click();
        Selenide.sleep(10000);
    }
}