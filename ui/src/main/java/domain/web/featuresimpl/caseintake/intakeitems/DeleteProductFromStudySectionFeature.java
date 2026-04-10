package domain.web.featuresimpl.caseintake.intakeitems;

import data.enums.caseintake.ItemsCategory;
import domain.web.featuresimpl.Feature;
import domain.web.pageobjects.pages.CaseIntakePageFactory;
import domain.web.pageobjects.pages.caseintake.intakeitemrecordpage.IIntakeItemRecordPage;
import data.models.caseintake.InboxComponentModel;

public class DeleteProductFromStudySectionFeature extends IntakeRecordBaseFeature implements Feature {

    private final InboxComponentModel model;
    private IIntakeItemRecordPage page;
    private boolean isProductDelete;

    public DeleteProductFromStudySectionFeature(InboxComponentModel model, boolean isProductDelete) {
        this.model = model;
        this.isProductDelete = isProductDelete;
    }

    @Override
    public void init() {
        page = openIntakeItemRecordPage(ItemsCategory.GENERAL, model);
    }

    @Override
    public void execute() {
        page.getStudyComponent().openStudyOverlay()
                .deleteProduct();

        if (!isProductDelete) {
            CaseIntakePageFactory.getWrappedNoticeOverlay()
                    .verifyProductRecordError()
                    .close();
        }
    }
}