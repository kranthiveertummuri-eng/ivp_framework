package domain.web.featuresimpl.caseintake.intakeitems;

import data.enums.caseintake.ItemsCategory;
import domain.web.featuresimpl.Feature;
import domain.web.page_objects_unified.overlays.NoticeOverlay;
import domain.web.pageobjects.pages.caseintake.intakeitemrecordpage.IIntakeItemRecordPage;
import data.models.caseintake.InboxComponentModel;

public class DeleteReporterFeature extends IntakeRecordBaseFeature implements Feature {

    private final InboxComponentModel model;
    private IIntakeItemRecordPage page;
    private boolean isDelete;

    public DeleteReporterFeature(InboxComponentModel model, boolean isDelete) {
        this.model = model;
        this.isDelete = isDelete;
    }

    @Override
    public void init() {
        page = openIntakeItemRecordPage(ItemsCategory.GENERAL, model);
    }

    @Override
    public void execute() {
        page.getReporterComponent()
                .deleteRow()
                .clickContinue();
        if (!isDelete) {
            new NoticeOverlay().verifyReporterDeleteError().close();
        }
    }
}