package domain.web.featuresimpl.caseintake.intakeitems;

import data.enums.caseintake.ItemsCategory;
import domain.web.featuresimpl.Feature;
import domain.web.page_objects_unified.pages.UnifiedPageFactory;
import domain.web.page_objects_unified.overlays.NoticeOverlay;
import domain.web.pageobjects.pages.caseintake.intakeitemrecordpage.IIntakeItemRecordPage;
import data.models.caseintake.InboxComponentModel;

import java.util.Objects;

public class DeleteEventFeature extends IntakeRecordBaseFeature implements Feature {

    private InboxComponentModel model;
    private IIntakeItemRecordPage page;
    private boolean isDelete;
    private String eventNameToDelete;

    public DeleteEventFeature(InboxComponentModel model, boolean isDelete) {
        this.model = model;
        this.isDelete = isDelete;
    }

    public DeleteEventFeature(String eventNameToDelete) {
        this.eventNameToDelete = eventNameToDelete;
    }

    @Override
    public void init() {
        if(Objects.nonNull(model)) {
            page = openIntakeItemRecordPage(ItemsCategory.GENERAL, model);
        }
    }

    @Override
    public void execute() {
        if(Objects.nonNull(eventNameToDelete)){
            UnifiedPageFactory.getCaseDetailsPage()
                    .clickEventDeleteIcon(eventNameToDelete)
                    .clickContinue();
        }else {
            page.getCaseEventComponent()
                    .deleteRow()
                    .clickContinue();
            if (!isDelete) {
                new NoticeOverlay().verifyProductRecordError().close();
            }
        }
    }
}