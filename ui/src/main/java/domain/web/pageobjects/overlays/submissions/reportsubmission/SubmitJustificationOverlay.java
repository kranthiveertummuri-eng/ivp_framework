package domain.web.pageobjects.overlays.submissions.reportsubmission;

import com.codeborne.selenide.SelenideElement;
import domain.web.pageobjects.components.caseintake.ILightingCombobox;
import domain.web.pageobjects.overlays.AbstractOverlay;
import domain.web.pageobjects.pages.SubmissionsPageFactory;
import domain.web.pageobjects.pages.submissions.reportsubmission.IReportSubmissionPage;

import static com.codeborne.selenide.Condition.exactText;
import static com.codeborne.selenide.Selenide.$$x;
import static domain.web.pageobjects.pages.CaseIntakePageFactory.getLightingCombobox;


public class SubmitJustificationOverlay extends AbstractOverlay implements ISubmitJustificationOverlay {

    private final static String PAGE_TITLE = "Submit Justification", SAVE = "Save", CANCEL = "Cancel";

    private final SelenideElement parent = $$x(".//h2").find(exactText("Electronic Submission Justification")).closest(".slds-modal__container"),
            saveButton = parent.$$x(".//button").find(exactText(SAVE)),
            picklist = parent.$x(".//lightning-combobox//button"),
            cancelButton = parent.$$x(".//button").find(exactText(CANCEL));

    @Override
    public ISubmitJustificationOverlay selectSubmitReason(String submitReason) {
        reasonCombobox().selectItem(submitReason);
        return SubmissionsPageFactory.getSubmitJustificationOverlay();
    }

    private ILightingCombobox<SubmitJustificationOverlay> reasonCombobox() {
        return getLightingCombobox(parent.$x(".//lightning-combobox"), "", this);
    }

    @Override
    public IReportSubmissionPage cancel() {
        cancelButton.click();
        return SubmissionsPageFactory.getReportSubmissionPage();
    }

    @Override
    public IReportSubmissionPage save() {
        saveButton.click();
        return SubmissionsPageFactory.getReportSubmissionPage();
    }

    @Override
    public ISubmitJustificationOverlay verifySubmitNotesIsEmpty() {
        reasonCombobox().verifySelectedItem("Select an Option");
        return SubmissionsPageFactory.getSubmitJustificationOverlay();
    }

    @Override
    public ISubmitJustificationOverlay verifyInputSubmitNotesErrorMessage() {
        verifyError(picklist);
        return SubmissionsPageFactory.getSubmitJustificationOverlay();
    }
}
