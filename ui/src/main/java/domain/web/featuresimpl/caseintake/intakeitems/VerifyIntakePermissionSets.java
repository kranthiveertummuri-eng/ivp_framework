package domain.web.featuresimpl.caseintake.intakeitems;

import data.enums.caseintake.ItemsCategory;
import domain.web.featuresimpl.Feature;
import domain.web.pageobjects.pages.caseintake.intakeitemrecordpage.IIntakeItemRecordPage;
import data.models.caseintake.InboxComponentModel;

import static data.enums.caseintake.SDTableColumns.IS_REDACTED;

public class VerifyIntakePermissionSets extends IntakeRecordBaseFeature implements Feature {
    private final InboxComponentModel model;
    private IIntakeItemRecordPage page;
    private Boolean state;

    public VerifyIntakePermissionSets(InboxComponentModel model, Boolean state) {
        this.model = model;
        this.state = state;
    }

    @Override
    public void init() {
        page = openIntakeItemRecordPage(ItemsCategory.GENERAL, model);
    }

    @Override
    public void execute() {
        page.getSourceDocumentsComponent()
                .verifyIsUploadButtonExist(state);
        page.recordPageHeader()
                .verifyIsMarkAsInvalidButtonDisplayed(state);
        page.getSourceDocumentsComponent()
                .verifyIsColumnExist(IS_REDACTED.getColumn(), state);
    }
}
