package domain.web.featuresimpl.caseintake.intakeitems;

import data.enums.caseintake.ItemsCategory;
import domain.web.featuresimpl.Feature;
import domain.web.page_objects_unified.overlays.ICreateNewCaseOverlay;
import domain.web.pageobjects.pages.caseintake.intakeitemrecordpage.IIntakeItemRecordPage;
import data.models.caseintake.InboxComponentModel;

public class VerifyModalWindowErrorFromIntakeFeature extends IntakeRecordBaseFeature implements Feature {

    private final InboxComponentModel model;
    private final String errorText;
    private IIntakeItemRecordPage page;

    public VerifyModalWindowErrorFromIntakeFeature(InboxComponentModel model, String errorText) {
        this.model = model;
        this.errorText = errorText;
    }

    @Override
    public void init() {
        page = openIntakeItemRecordPage(ItemsCategory.GENERAL, model);
    }

    @Override
    public void execute() {
        ICreateNewCaseOverlay createNewCaseOverlay = page.recordPageHeader().createNewCase();
        createNewCaseOverlay.verifyErrorDisplayed(errorText);
    }
}