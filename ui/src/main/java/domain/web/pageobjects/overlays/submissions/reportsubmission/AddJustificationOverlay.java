package domain.web.pageobjects.overlays.submissions.reportsubmission;

import com.codeborne.selenide.Condition;
import com.codeborne.selenide.SelenideElement;
import domain.web.pageobjects.components.caseintake.ILightingCombobox;
import domain.web.pageobjects.overlays.AbstractOverlay;
import domain.web.pageobjects.pages.SubmissionsPageFactory;
import domain.web.pageobjects.pages.submissions.report.IReportPage;

import static com.codeborne.selenide.Condition.*;
import static com.codeborne.selenide.Selenide.$$x;
import static domain.web.pageobjects.pages.CaseIntakePageFactory.getLightingCombobox;

public class AddJustificationOverlay extends AbstractOverlay implements IAddJustificationOverlay {

    private final static String PAGE_TITLE = "Add Justification", SAVE = "Save", CANCEL = "Cancel";

    private final SelenideElement parent = $$x(".//h2").find(Condition.text(PAGE_TITLE)).closest(".slds-modal__container"),
            saveButton = parent.$$x(".//button").find(exactText(SAVE)),
            okButton = parent.$$x(".//button").find(exactText("ok")),
            cancelButton = parent.$$x(".//button").find(exactText(CANCEL)),
            notesTextArea =  parent.$x(".//textarea"),
            deleteReason = parent.$x(".//lightning-base-combobox");

    @Override
    public IAddJustificationOverlay setDeleteJustification(String reason) {
        reasonCombobox().selectItem(reason);
        return SubmissionsPageFactory.getAddJustificationOverlay();
    }

    @Override
    public IAddJustificationOverlay setDeleteJustificationText() {
        notesTextArea.setValue("Delete Justification Text");
        return SubmissionsPageFactory.getAddJustificationOverlay();
    }

    @Override
    public IAddJustificationOverlay verifyDeleteJustificationEnabled() {
        deleteReason.shouldHave(enabled);
        return SubmissionsPageFactory.getAddJustificationOverlay();
    }

    @Override
    public IAddJustificationOverlay addJustification(String justification) {
        getLightingCombobox(parent, "Justification", this).selectItem(justification);
        return SubmissionsPageFactory.getAddJustificationOverlay();
    }

    private ILightingCombobox<AddJustificationOverlay> reasonCombobox() {
        return getLightingCombobox(parent.$x(".//lightning-combobox"), "Delete Justification", this);
    }


    @Override
    public IReportPage cancel() {
        cancelButton.click();
        return SubmissionsPageFactory.getReportPage();
    }

    @Override
    public IReportPage save() {
        saveButton.shouldHave(enabled).click();
        return SubmissionsPageFactory.getReportPage();
    }

    @Override
    public IAddJustificationOverlay verifySaveButtonDisablet() {
        saveButton.shouldHave(disabled);
        return SubmissionsPageFactory.getAddJustificationOverlay();
    }
}