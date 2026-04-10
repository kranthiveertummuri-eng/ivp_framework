package domain.web.featuresimpl.caseintake.intakeitems;

import data.enums.caseintake.ItemsCategory;
import domain.web.featuresimpl.Feature;
import domain.web.page_objects_unified.overlays.ICreateNewCaseOverlay;
import domain.web.pageobjects.pages.caseintake.intakeitemrecordpage.IIntakeItemRecordPage;
import data.models.caseintake.InboxComponentModel;

public class VerifyModalWindowWarningFromIntakeFeature extends IntakeRecordBaseFeature implements Feature {

    private final InboxComponentModel model;
    private final String warningText;
    private IIntakeItemRecordPage page;

    public VerifyModalWindowWarningFromIntakeFeature(InboxComponentModel model, String warningText) {
        this.model = model;
        this.warningText = warningText;
    }

    @Override
    public void init() {
        page = openIntakeItemRecordPage(ItemsCategory.GENERAL, model);
    }

    @Override
    public void execute() {
        ICreateNewCaseOverlay createNewCaseOverlay = page.recordPageHeader().createNewCase();

        createNewCaseOverlay.isPopupOpen()
                .clickYes();

        createNewCaseOverlay.verifyMessageDisplayed(warningText)
                .goBack()
                .verifyIntakePageDisplayed(true);
    }
}