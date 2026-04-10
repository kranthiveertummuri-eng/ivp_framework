package domain.web.featuresimpl.caseintake.intakeitems;

import data.enums.caseintake.ItemsCategory;
import domain.web.featuresimpl.Feature;
import domain.web.page_objects_unified.pages.IProductIndicatorFullViewEdit;
import domain.web.pageobjects.pages.caseintake.intakeitemrecordpage.IIntakeItemRecordPage;
import data.models.caseintake.InboxComponentModel;

public class VerifyProductIndicationCountFeature extends IntakeRecordBaseFeature implements Feature {

    private final InboxComponentModel model;
    private IIntakeItemRecordPage page;
    private IProductIndicatorFullViewEdit productIndicatorOverlay;
    private int recordCount;


    public VerifyProductIndicationCountFeature(InboxComponentModel model, int recordCount) {
        this.model = model;
        this.recordCount = recordCount;
    }

    @Override
    public void init() {
        page = openIntakeItemRecordPage(ItemsCategory.GENERAL, model);
    }

    @Override
    public void execute() {
        productIndicatorOverlay = page.getProductIndicationComponent().verifyProductIndicationRecords(recordCount);
    }
}