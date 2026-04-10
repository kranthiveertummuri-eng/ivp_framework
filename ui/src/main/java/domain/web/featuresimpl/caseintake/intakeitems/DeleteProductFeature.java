package domain.web.featuresimpl.caseintake.intakeitems;

import data.enums.caseintake.ItemsCategory;
import domain.web.featuresimpl.Feature;
import domain.web.page_objects_unified.overlays.NoticeOverlay;
import domain.web.pageobjects.pages.caseintake.intakeitemrecordpage.IIntakeItemRecordPage;
import data.models.caseintake.InboxComponentModel;

public class DeleteProductFeature extends IntakeRecordBaseFeature implements Feature {

    private final InboxComponentModel model;
    private IIntakeItemRecordPage page;
    private boolean isDelete;

    public DeleteProductFeature(InboxComponentModel model, boolean isDelete) {
        this.model = model;
        this.isDelete = isDelete;
    }

    @Override
    public void init() {
        page = openIntakeItemRecordPage(ItemsCategory.GENERAL, model);
    }

    @Override
    public void execute() {
        page.getProductComponent()
                .deleteRow()
                .clickContinue();
        if (!isDelete) {
            new NoticeOverlay().verifyProductRecordError().close();
        }
    }
}