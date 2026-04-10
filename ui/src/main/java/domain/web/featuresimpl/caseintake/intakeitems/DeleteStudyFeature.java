package domain.web.featuresimpl.caseintake.intakeitems;

import data.enums.caseintake.ItemsCategory;
import domain.web.featuresimpl.Feature;
import domain.web.pageobjects.pages.CaseIntakePageFactory;
import domain.web.pageobjects.pages.caseintake.intakeitemrecordpage.IIntakeItemRecordPage;
import data.models.caseintake.InboxComponentModel;

public class DeleteStudyFeature extends IntakeRecordBaseFeature implements Feature {

    private final InboxComponentModel model;
    private IIntakeItemRecordPage page;
    private boolean isStudyDelete;

    public DeleteStudyFeature(InboxComponentModel model, boolean isStudyDelete) {
        this.model = model;
        this.isStudyDelete = isStudyDelete;
    }

    @Override
    public void init() {
        page = openIntakeItemRecordPage(ItemsCategory.GENERAL, model);
    }

    @Override
    public void execute() {
        page.getStudyComponent()
                .deleteRow()
                .clickContinue();
        if (isStudyDelete) {
            page.closeToaster();
        } else {
            CaseIntakePageFactory.getWrappedNoticeOverlay()
                    .verifyStudyRecordError()
                    .close();
        }
    }
}