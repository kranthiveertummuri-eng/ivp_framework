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

public class VerifyEventOverlayFeature extends IntakeRecordBaseFeature implements Feature {

    private final InboxComponentModel model;
    private final List<CaseEventOverlay.CaseEventOverlayFields> checkboxList;
    private final boolean isSeriousSelected;
    private final boolean isCheckboxesSelected;
    private IIntakeItemRecordPage page;
    private ICaseEventOverlay caseEventOverlay;

    public VerifyEventOverlayFeature(InboxComponentModel model, boolean isSeriousSelected, List<CaseEventOverlay.CaseEventOverlayFields> checkboxList,
                                     boolean isCheckboxSelected) {
        this.model = model;
        this.checkboxList = checkboxList;
        this.isSeriousSelected = isSeriousSelected;
        this.isCheckboxesSelected = isCheckboxSelected;
    }

    @Override
    public void init() {
        page = openIntakeItemRecordPage(ItemsCategory.GENERAL, model);
    }

    @Override
    public void execute() {
        caseEventOverlay = page.getCaseEventComponent().openNewOrExistingCaseEventOverlay();
        caseEventOverlay.isCheckboxExist(NOT_SERIOUS, false);
        caseEventOverlay.isCheckboxEnabled(SERIOUS, false);
        caseEventOverlay.verifyCheckboxSelected(SERIOUS, isSeriousSelected);
        checkboxList.forEach(checkbox -> caseEventOverlay.verifyCheckboxSelected(checkbox, isCheckboxesSelected));
        caseEventOverlay.cancel();
    }
}
