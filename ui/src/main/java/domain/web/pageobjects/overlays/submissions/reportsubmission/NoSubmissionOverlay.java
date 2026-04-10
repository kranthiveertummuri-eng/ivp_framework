package domain.web.pageobjects.overlays.submissions.reportsubmission;

import com.codeborne.selenide.Selenide;
import com.codeborne.selenide.SelenideElement;
import domain.web.pageobjects.components.caseintake.ILightingCombobox;
import domain.web.pageobjects.overlays.AbstractOverlay;
import domain.web.pageobjects.pages.SubmissionsPageFactory;

import static com.codeborne.selenide.Condition.*;
import static com.codeborne.selenide.Selenide.$$x;
import static domain.web.pageobjects.pages.CaseIntakePageFactory.getLightingCombobox;


public class NoSubmissionOverlay<T> extends AbstractOverlay implements INoSubmissionOverlay<T> {

    private final static String NON_SUBMISSION = "Non Submission Reason", SAVE = "Save", CANCEL = "Cancel";
    private final SelenideElement parent = $$x(".//h2").find(exactText("No Submit Justification")).closest(".slds-modal__container"),
            nonSubmissionContainer = parent.$x(".//*[@class='slds-combobox_container']"),
            nonSubmissionReason = nonSubmissionContainer.$x(".//button//span"),
            saveButton = parent.$$x(".//button").find(exactText(SAVE)),
            cancelButton = parent.$$x(".//button").find(exactText(CANCEL)), notesTextArea = parent.$x(".//textarea");
    private T page;

    @Override
    public INoSubmissionOverlay setNonSubmissionReason(String reason) {
        reasonCombobox().selectItem(reason);
        return SubmissionsPageFactory.getNoSubmissionOverlay();
    }

    @Override
    public INoSubmissionOverlay verifyErrorMessage() {
        reasonCombobox().verifyComboboxRedBorder();
        return SubmissionsPageFactory.getNoSubmissionOverlay();
    }

    @Override
    public INoSubmissionOverlay verifyIsReasonEmpty() {
        reasonCombobox().verifySelectedItem("Select an Option");
        return SubmissionsPageFactory.getNoSubmissionOverlay();
    }

    @Override
    public T cancel() {
        cancelButton.click();
        return page;
    }

    @Override
    public T save() {
        saveButton.shouldHave(enabled).click();
        Selenide.sleep(10000);
        return page;
    }

    @Override
    public INoSubmissionOverlay verifySaveButtonDisabled() {
        saveButton.shouldHave(disabled);
        return SubmissionsPageFactory.getNoSubmissionOverlay();
    }

    @Override
    public INoSubmissionOverlay setNotes(String notes) {
        notesTextArea.setValue(notes);
        return SubmissionsPageFactory.getNoSubmissionOverlay();
    }

    private ILightingCombobox<NoSubmissionOverlay> reasonCombobox() {
        return getLightingCombobox(parent.$x(".//lightning-combobox"), "", this);
    }
}