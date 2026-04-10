package domain.web.featuresimpl.caseintake.intakeitems;

import data.enums.caseintake.ItemsCategory;
import domain.web.featuresimpl.Feature;
import domain.web.pageobjects.overlays.caseintake.itemoverlay.CaseEventOverlay;
import domain.web.pageobjects.overlays.caseintake.itemoverlay.ICaseEventOverlay;
import domain.web.pageobjects.pages.caseintake.intakeitemrecordpage.IIntakeItemRecordPage;
import data.models.caseintake.InboxComponentModel;

import java.util.List;

import static domain.web.pageobjects.overlays.caseintake.itemoverlay.CaseEventOverlay.CaseEventOverlayFields.NOT_SERIOUS;
import static domain.web.pageobjects.overlays.caseintake.itemoverlay.CaseEventOverlay.CaseEventOverlayFields.SERIOUS;

public class FillEventWithCheckboxesFeature extends IntakeRecordBaseFeature implements Feature {

    private final InboxComponentModel model;
    private final List<CaseEventOverlay.CaseEventOverlayFields> checkboxList;
    private IIntakeItemRecordPage page;
    private ICaseEventOverlay caseEventOverlay;

    public FillEventWithCheckboxesFeature(InboxComponentModel model, List<CaseEventOverlay.CaseEventOverlayFields> checkboxList) {
        this.model = model;
        this.checkboxList = checkboxList;
    }

    @Override
    public void init() {
        page = openIntakeItemRecordPage(ItemsCategory.GENERAL, model);
    }

    @Override
    public void execute() {
        caseEventOverlay = page.getCaseEventComponent().openCaseEventOverlay();
        caseEventOverlay.isCheckboxExist(NOT_SERIOUS, false);
        caseEventOverlay.verifyCheckboxSelected(SERIOUS, false);
        caseEventOverlay.isCheckboxEnabled(SERIOUS, false);
        checkboxList.forEach(checkbox -> caseEventOverlay.clickCheckbox(checkbox));
        caseEventOverlay.save();
    }
}
